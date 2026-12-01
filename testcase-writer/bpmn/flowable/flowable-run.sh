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

# ---- Valeurs pré-remplies (à adapter aux ids des champs de vos formulaires) ----
# Variables initiales du process
START_VARS='[
]'

# Task form 1
TASK1_VARS='[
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
  i=0
  while [ "$i" -lt 30 ]; do
    tid=$(api GET "/runtime/tasks?processInstanceId=$pid&size=1" | jq -r '.data[0].id // empty')
    if [ -n "$tid" ]; then echo "$tid"; return 0; fi
    i=$((i+1)); sleep 1
  done
  echo "Aucune tâche trouvée pour l'instance $pid" >&2
  return 1
}

complete_task() { # complete_task TASK_ID VARS_JSON
  body=$(jq -n --argjson v "$2" '{action:"complete", variables:$v}')
  api POST "/runtime/tasks/$1" -H "Content-Type: application/json" -d "$body" >/dev/null
}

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

echo "==> Task form 1"
T1=$(wait_task "$PI_ID")
echo "    task id = $T1"
complete_task "$T1" "$TASK1_VARS"

echo "==> Task form 2"
T2=$(wait_task "$PI_ID")
echo "    task id = $T2"
complete_task "$T2" "$TASK2_VARS"

echo "==> Terminé. Instance $PI_ID :"
api GET "/history/historic-process-instances/$PI_ID" | jq '{id, endTime, processDefinitionKey}'
