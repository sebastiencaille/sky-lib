#!/bin/sh

./mvnw versions:update-properties versions:use-latest-versions -DallowMajorUpdates=false
./mvnw install -f skylib-starter-parent
./mvnw versions:dependency-updates-aggregate-report versions:plugin-updates-aggregate-report

pushd testcase-writer/webapp/frontend > /dev/null
npm upgrade
npm outdated
popd

firefox target/reports/dependency-updates-aggregate-report.html target/reports/plugin-updates-aggregate-report.html
