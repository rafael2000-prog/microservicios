# 1. Usar una imagen base ligera de Python
FROM python:3.9-slim

# 2. Establecer el directorio de trabajo dentro del contenedor
WORKDIR /app

# 3. Copiar los requerimientos e instalarlos
# Hacemos esto antes de copiar el código para aprovechar la caché de Docker
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

# 4. Copiar el resto del código fuente
COPY app/ .

# 5. Exponer el puerto 8082 (Informativo, Docker Compose es quien realmente mapea)
EXPOSE 8082

# 6. Comando para iniciar la aplicación usando Uvicorn
# --host 0.0.0.0 es obligatorio para que se vea desde fuera del contenedor
CMD ["uvicorn", "main:app", "--host", "0.0.0.0", "--port", "8082"]