#!/bin/bash

echo "==================================="
echo "Compilando ms-catalogo..."
echo "==================================="
cd ./ms-catalogo/ms-catalogo
./mvnw clean package -DskipTests
if [ $? -ne 0 ]; then
    echo "Error en la compilación de ms-catalogo"
    exit 1
fi
cd ../../

echo ""
echo "==================================="
echo "Compilando ms-ordenes..."
echo "==================================="
cd ./ms-ordenes
./mvnw clean package -DskipTests
if [ $? -ne 0 ]; then
    echo "Error en la compilación de ms-ordenes"
    exit 1
fi
cd ../

echo ""
echo "==================================="
echo "Compilación completada exitosamente"
echo "==================================="
