#!/bin/sh
# Local gradlew — uses the gradle 8.14.3 installation already cached in GRADLE_USER_HOME.
# This avoids needing to download from services.gradle.org.
GRADLE_HOME="${GRADLE_USER_HOME:-$HOME/.gradle}/wrapper/dists/gradle-8.14.3-bin"
GRADLE_BIN=$(find "$GRADLE_HOME" -maxdepth 4 -name "gradle" -path "*/bin/gradle" 2>/dev/null | head -1)

if [ -z "$GRADLE_BIN" ]; then
  echo "ERROR: gradle 8.14.3 not found in $GRADLE_HOME"
  echo "Please install gradle 8.14.3 manually or run:"
  echo "  brew install gradle"
  exit 1
fi

exec "$GRADLE_BIN" "$@"
