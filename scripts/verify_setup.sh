#!/usr/bin/env bash
set -e
echo "=== Checking Core Tools ==="
git --version
java -version
mvn -version | head -n 1
gradle -version | grep "Gradle "
node -v && npm -v
python3 --version && pytest --version
docker --version && docker compose version
psql --version
rg --version | head -n 1
jq --version
claude --version

echo "=== Starting PostgreSQL 16 Container ==="
docker compose up -d
sleep 5
PGPASSWORD=devpassword psql -h localhost -U devuser -d migration_target -c "SELECT version();"
echo "=== ALL CHECKS PASSED ==="
