#!/usr/bin/env bash

set -euo pipefail

if [[ "$#" -eq 0 ]]; then
  echo "Error: At least one .sctx file is required." >&2
  echo "Usage: $0 /path/to/chart1.sctx [/path/to/chart2.sctx ...]" >&2
  exit 1
fi

# Directory this script is in
SCRIPT_DIR="$(cd -- "$(dirname -- "$0")" && pwd)"

# Copy everything to compile into a temporary directory
mkdir -p tmp
cp $@ tmp
trap "rm -rf tmp" EXIT INT TERM

NEW_MAIN_PATH="tmp/$(basename $1)"

# Rename main chart to "Interface". TODO: Remove this, when importing stuff actually imports.
sed -i '0,/scchart .* {/s//scchart Interface {/' "$NEW_MAIN_PATH"

# Compile all sccharts
bash "$SCRIPT_DIR/interface/compile_sctx.sh" ./tmp/*

# Compile generated code
mvn -f "$SCRIPT_DIR/interface/pom.xml" install

# Move and rename generated Interface jar
mv "$SCRIPT_DIR/interface/target/interface-0.1-jar-with-dependencies.jar" controller.jar
