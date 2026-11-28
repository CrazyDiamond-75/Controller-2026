#!/usr/bin/env bash
#
# Starts controller and simulator frontend and backend
#
# Requirements: Node 26 (stable nvm, pnpm), and Java 25/26 (mvn)

set -euo pipefail

# Directory this script is in
SCRIPT_DIR="$(cd -- "$(dirname -- "$0")" && pwd)"

# Directory the simulator is in
SIM_DIR="$SCRIPT_DIR/simulator/"

# Change into simulator repository
cd "$SIM_DIR"

# Install backend
mvn -f backend/pom.xml package dependency:copy-dependencies

# Install frontend
cd frontend
pnpm install --frozen-lockfile
cd ..

# Run both in one shell
npx concurrently \
    --names "FRNT,BACK,CTRL" \
    --prefix "[{name}]" \
    "cd frontend && pnpm dev" \
    "java -cp 'backend/target/classes:backend/target/dependency/*' railway.Main" \
    "sleep 1 && java -jar \"$SCRIPT_DIR/controller.jar\""

