@echo off
setlocal enabledelayedexpansion

echo ===================================
echo Compilando ms-catalogo...
echo ===================================
cd ms-catalogo\ms-catalogo
call mvnw clean package -DskipTests
if errorlevel 1 (
    echo Error en la compilacion de ms-catalogo
    exit /b 1
)
cd ..\..\

echo.
echo ===================================
echo Compilando ms-ordenes...
echo ===================================
cd ms-ordenes
call mvnw clean package -DskipTests
if errorlevel 1 (
    echo Error en la compilacion de ms-ordenes
    exit /b 1
)
cd ..\

echo.
echo ===================================
echo Compilacion completada exitosamente
echo ===================================
