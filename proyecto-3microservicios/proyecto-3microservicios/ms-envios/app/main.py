from fastapi import FastAPI, HTTPException
from pydantic import BaseModel
from typing import List
import os

# Inicializamos la aplicación
app = FastAPI(title="Microservicio de Envíos", version="1.0.0")

# --- MODELOS DE DATOS (Pydantic) ---
class ItemEnvio(BaseModel):
    producto_id: int
    cantidad: int

class SolicitudEnvio(BaseModel):
    destino: str
    productos: List[ItemEnvio]

# --- LÓGICA DE NEGOCIO ---
def calcular_costo_logica(destino: str, cantidad_total: int) -> float:
    """
    Algoritmo simple para calcular costo de envío:
    Costo base + (Costo por artículo * cantidad) + Recargo por zona
    """
    tarifa_base = 5.00
    costo_por_item = 2.00
    
    # Recargo por zona (simulado)
    recargo_zona = 0.0
    destino_norm = destino.lower().strip()
    
    if "quito" in destino_norm or "guayaquil" in destino_norm:
        recargo_zona = 0.0 # Ciudades principales
    elif "galapagos" in destino_norm:
        recargo_zona = 20.00
    else:
        recargo_zona = 5.00 # Provincias

    total = tarifa_base + (costo_por_item * cantidad_total) + recargo_zona
    return round(total, 2)

# --- ENDPOINTS ---
@app.get("/")
def home():
    return {"mensaje": "Microservicio de Envíos (Python) operando correctamente"}

@app.get("/api/envios/health")
def health_check():
    """Health check endpoint"""
    return {"status": "healthy", "service": "ms-envios"}

@app.post("/api/envios/calcular")
async def calcular_envio(solicitud: SolicitudEnvio):
    """
    Endpoint para calcular el costo de envío.
    Recibe: destino y lista de productos con cantidades
    Retorna: costo total de envío
    """
    # 1. Validar entrada
    if not solicitud.destino or not solicitud.destino.strip():
        raise HTTPException(status_code=400, detail="El destino es obligatorio")
    
    if not solicitud.productos or len(solicitud.productos) == 0:
        raise HTTPException(status_code=400, detail="Debe haber al menos un producto")
    
    # 2. Calcular cantidad total de items
    total_items = sum(item.cantidad for item in solicitud.productos)
    
    if total_items <= 0:
        raise HTTPException(status_code=400, detail="La orden debe tener al menos un producto")

    # 3. Ejecutar lógica de precio
    costo_final = calcular_costo_logica(solicitud.destino, total_items)
    
    # 4. Retornar respuesta JSON
    print(f"Calculando envío para {solicitud.destino} con {total_items} items. Total: {costo_final}")
    return {
        "destino": solicitud.destino,
        "cantidad_productos": total_items,
        "costo_envio": costo_final,
        "moneda": "USD"
    }

@app.get("/api/envios/tarifas")
def obtener_tarifas():
    """Endpoint para obtener las tarifas disponibles"""
    return {
        "tarifa_base": 5.00,
        "costo_por_item": 2.00,
        "zonas": {
            "local": 0.00,
            "regional": 5.00,
            "internacional": 20.00
        }
    }

if __name__ == "__main__":
    import uvicorn
    port = int(os.getenv("PORT", 8082))
    uvicorn.run(app, host="0.0.0.0", port=port)