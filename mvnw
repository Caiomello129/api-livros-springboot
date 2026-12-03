#!/bin/sh
set -eu
BASE=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
JAR="$BASE/.mvn/wrapper/maven-wrapper.jar"
if [ ! -f "$JAR" ]; then
    URL=$(sed -n 's/^wrapperUrl=//p' "$BASE/.mvn/wrapper/maven-wrapper.properties")
    curl -fL "$URL" -o "$JAR.tmp"
    mv "$JAR.tmp" "$JAR"
fi
JAVA=java
if [ -n "${JAVA_HOME:-}" ]; then JAVA="$JAVA_HOME/bin/java"; fi
exec "$JAVA" "-Dmaven.multiModuleProjectDirectory=$BASE" -classpath "$JAR" org.apache.maven.wrapper.MavenWrapperMain "$@"
