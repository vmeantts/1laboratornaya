#!/usr/bin/env bash
set -e

echo "Очистка предыдущей сборки..."
rm -rf out app.jar
mkdir -p out

echo "Компиляция исходных файлов..."
javac -d out $(find src -name "*.java")

echo "Сборка исполняемого JAR..."
jar cfm app.jar manifest.mf -C out .

echo "Сборка завершена успешно! Запуск: java -jar app.jar"
