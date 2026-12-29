@echo off
chcp 65001 > nul

echo Очистка предыдущей сборки...
if exist out rmdir /s /q out
if exist app.jar del /f /q app.jar
mkdir out

echo Компиляция исходных файлов...
dir /s /B src\*.java > sources.txt
javac -encoding UTF-8 -d out @sources.txt
del sources.txt

echo Сборка исполняемого JAR...
jar cfm app.jar manifest.mf -C out .

echo Сборка завершена успешно! Запуск: java -jar app.jar
