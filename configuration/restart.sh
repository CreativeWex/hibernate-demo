#!/bin/bash

set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
COMPOSE_FILE="${SCRIPT_DIR}/docker-compose.yml"

# Загрузка переменных из .env если существует
if [[ -f "${SCRIPT_DIR}/.env" ]]; then
    set -a
    source "${SCRIPT_DIR}/.env"
    set +a
fi

echo "🔍 Checking containers status..."

# Проверка запущенных контейнеров этого compose проекта
RUNNING_CONTAINERS=$(docker compose -f "${COMPOSE_FILE}" ps --format json | jq -r '.[].Name // empty' 2>/dev/null | grep -E "(postgres|pgadmin)" || true)

if [[ -n "${RUNNING_CONTAINERS}" ]]; then
    echo "🛑 Found running containers: ${RUNNING_CONTAINERS}"
    echo "🛑 Stopping containers..."
    docker compose -f "${COMPOSE_FILE}" down
else
    echo "ℹ️  No running containers found"
fi

echo "🧹 Cleaning up volumes (press Ctrl+C to skip)..."
read -t 5 -p "Clean postgres_data volume? [y/N] " -n 1 -r
echo
if [[ ${REPLY} =~ ^[Yy]$ ]]; then
    POSTGRES_VOLUME=$(docker volume ls -q | grep "hibernate-demo-postgres" || true)
    PGADMIN_VOLUME=$(docker volume ls -q | grep "hibernate-demo-pgadmin" || true)

    if [[ -n "${POSTGRES_VOLUME}" ]]; then
        echo "🗑️  Removing postgres volume: ${POSTGRES_VOLUME}"
        docker volume rm "${POSTGRES_VOLUME}" 2>/dev/null || true
    fi
    if [[ -n "${PGADMIN_VOLUME}" ]]; then
        echo "🗑️  Removing pgadmin volume: ${PGADMIN_VOLUME}"
        docker volume rm "${PGADMIN_VOLUME}" 2>/dev/null || true
    fi
fi

echo "🚀 Starting containers..."
docker compose -f "${COMPOSE_FILE}" up -d

echo "✅ Services started!"
echo "🌐 pgAdmin: http://localhost:8080"
echo "🐘 Postgres: localhost:5432"
echo ""
echo "📊 Status:"
docker compose -f "${COMPOSE_FILE}" ps
