#!/bin/bash
# Скрипт для генерации диаграмм Structurizr и сервера OpenAPI

set -e

echo "=== 1. Генерация диаграмм Structurizr ==="
# Перейдите в папку с Java-кодом Structurizr
cd src/structurizr

# Компиляция Java-кода (если используете Gradle или javac)
# javac TaskManagerModel.java
# java TaskManagerModel

# Пример команды, если TaskManagerModel.java генерирует workspace.dsl или JSON
java TaskManagerModel

# Копируем диаграммы в c4-diagrams
cp *.png ../../c4-diagrams/ || true
cd ../../

echo "=== 2. Генерация сервера из OpenAPI спецификации ==="
docker run --rm -v ${PWD}/api-specification:/local openapitools/openapi-generator-cli generate \
-i /local/openapi.yaml -g python-flask -o /local/server

echo "=== Генерация завершена! ==="
