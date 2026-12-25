#!/bin/sh
set -eu
if command -v mvn >/dev/null 2>&1; then
  exec mvn "$@"
fi
echo "Maven Wrapper bootstrap: install Maven 3.9+ or run maven-wrapper-3.3.2" >&2
exit 1
