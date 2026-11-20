#!/bin/sh
# Déploie une app Flowable, démarre un process et termine 2 user tasks avec des formulaires pré-remplis.
# Prérequis : curl, jq
# Usage : ./flowable-run.sh mon-app.zip [processDefinitionKey]
#
# Conteneur de test :
#   docker run -p 8080:8080 flowable/flowable-rest:8.0.0
# (utilisateur par défaut : rest-admin / test)

set -eu

APP_FILE=target/flowableModel.zip
PROCESS_KEY="TCW-TEST"

BASE_URL="${FLOWABLE_URL:-http://localhost:8080/flowable-rest/service}"
AUTH="${FLOWABLE_AUTH:-rest-admin:test}"

TRACE_ID=$(date -Iseconds)

# ---- Valeurs pré-remplies (à adapter aux ids des champs de vos formulaires) ----
# Variables initiales du process
START_VARS='[
  { "name": "traceId", "value":"'$TRACE_ID'" }
]'

# Task form 1
TASK1_VARS='[
  {
    "name": "testStep",
    "type": "json",
    "value":
    {
      "actor": "customer",
      "param0": {
        "factory": "method-ch.scaille.tcwriter.examples.simple.selectors.BuyingLocationSelector.inLocalShop"
      },
      "param1": {
        "factory": "method-ch.scaille.tcwriter.examples.simple.dto.TestItem.coffeeMachine"
      }
    }
  }
]'


# Task form 2
TASK2_VARS='[
]'
# ---------------------------------------------------------------------------------

api() { # api METHOD PATH [curl args...]
  method="$1"; path="$2"; shift 2
  curl -sS -f -u "$AUTH" -X "$method" "$BASE_URL$path" "$@"
}

# Attend qu'une tâche soit disponible pour l'instance et retourne son id
wait_task() {
  pid="$1"
  body=$(jq -n --arg ts "$TRACE_ID" '{ processInstanceVariables: [ { name: "traceId", value:$ts, operation: "equals", type:"string" } ] }')
  echo $body 1>&2
  SECONDS=0
  while [ "$SECONDS" -lt 5 ]; do
    tid=$(api POST "/query/tasks" -d "$body" -H "Content-Type: application/json" | jq -r '.data[0].id // empty')
    if [ -n "$tid" ]; then echo "$tid"; return 0; fi
  done
  echo "Aucune tâche trouvée pour le traceId $TRACE_ID" >&2
  return 1
}

complete_task() { # complete_task TASK_ID VARS_JSON
  body=$(jq -n  --arg tid "$1"  --argjson v "$2" '{ action: "complete", variables:$v}')
  echo $body 1>&2
  api POST "/runtime/tasks/$1" -H "Content-Type: application/json" -d "$body" >/dev/null
}

echo "==> Clean Flowable"
pids=$(api GET "/runtime/process-instances?size=100" | jq -r '[.data[].id] | join("\n")')
for pid in $pids; do
  api DELETE "/runtime/process-instances/$pid" || echo ""
done
tids=$(api GET "/runtime/tasks?size=100" | jq -r '[.data[].id] | join("\n")')
for tid in $tids; do
  api DELETE "/runtime/tasks/$tid" || echo ""
done
hids=$(api GET "/history/historic-process-instances?size=1000" | jq -r '[.data[].id] | join("\n")')
for hid in $hids; do
  api DELETE "/history/historic-process-instances/$hid" || echo ""
done
hids=$(api GET "/history/historic-task-instances?size=1000" | jq -r '[.data[].id] | join("\n")')
for hid in $hids; do
  api DELETE "/history/historic-task-instances/$hid" || echo ""
done


echo "==> Upload de l'application : $APP_FILE"
DEPLOY_ID=$(api POST "/repository/deployments" -F "file=@$APP_FILE" | jq -r '.id')
echo "    deployment id = $DEPLOY_ID"

echo "==> Upload du test : TEST"
TEST_DEPLOY_ID=$(api POST "/repository/deployments" -F "file=@target/test-classes/templates/flowable-test/TCW-TEST.bpmn" | jq -r '.id')
echo "    deployment id = $DEPLOY_ID"

echo "==> Démarrage du process '$PROCESS_KEY'"
BODY=$(jq -n --arg k "$PROCESS_KEY" --argjson v "$START_VARS" \
  '{processDefinitionKey:$k, variables:$v}')
PI_ID=$(api POST "/runtime/process-instances" -H "Content-Type: application/json" -d "$BODY" | jq -r '.id')
echo "    process instance id = $PI_ID"
echo "==> Task form Buy"
T1=$(wait_task "$PI_ID")
echo "    task id = $T1"
complete_task "$T1" "$TASK1_VARS"

echo "==> Task form Publish"
T2=$(wait_task "$PI_ID")
echo "    task id = $T2"
complete_task "$T2" "$TASK2_VARS"

echo "==> Terminé. Instance $PI_ID :"
api GET "/history/historic-process-instances/$PI_ID" | jq '{id, endTime, processDefinitionKey}'
