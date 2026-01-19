package com.example.catalogo.controller;

import com.example.catalogo.model.Producto;
import com.example.catalogo.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // ===== LISTAR PRODUCTOS =====

    @GetMapping
    public ResponseEntity<List<Producto>> listarTodos() {
        return ResponseEntity.ok(productoService.listarTodos());
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Producto>> listarPorCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(productoService.obtenerPorCategoria(categoria));
    }

    @GetMapping("/stock-disponible")
    public ResponseEntity<List<Producto>> listarConStockDisponible(
            @RequestParam(defaultValue = "0") Integer minStock) {
        return ResponseEntity.ok(productoService.obtenerConStockDisponible(minStock));
    }

    @GetMapping("/precio")
    public ResponseEntity<List<Producto>> listarPorRangoPrecio(
            @RequestParam Double minPrecio,
            @RequestParam Double maxPrecio) {
        return ResponseEntity.ok(productoService.obtenerPorRangoPrecio(minPrecio, maxPrecio));
    }

    // ===== OBTENER DETALLE DE PRODUCTO =====

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        Optional<Producto> producto = productoService.obtenerPorId(id);
        return producto.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<Producto> obtenerPorNombre(@PathVariable String nombre) {
        Optional<Producto> producto = productoService.obtenerPorNombre(nombre);
        return producto.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ===== CREAR PRODUCTO =====

    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody Producto producto) {
        Producto nuevoProducto = productoService.crear(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }

    // ===== ACTUALIZAR PRODUCTO =====

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Producto productoDetails) {
        Optional<Producto> productoActualizado = productoService.actualizar(id, productoDetails);
        return productoActualizado.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ===== GESTIONAR STOCK =====

    @PutMapping("/{id}/stock")
    public ResponseEntity<Producto> actualizarStock(
            @PathVariable Long id,
            @RequestParam Integer cantidad) {
        Optional<Producto> producto = productoService.actualizarStock(id, cantidad);
        return producto.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/reducir-stock")
    public ResponseEntity<Producto> reducirStock(
            @PathVariable Long id,
            @RequestParam Integer cantidad) {
        Optional<Producto> producto = productoService.reducirStock(id, cantidad);
        if (producto.isPresent()) {
            return ResponseEntity.ok(producto.get());
        }
        return ResponseEntity.badRequest().build();
    }

    @PutMapping("/{id}/incrementar-stock")
    public ResponseEntity<Producto> incrementarStock(
            @PathVariable Long id,
            @RequestParam Integer cantidad) {
        Optional<Producto> producto = productoService.incrementarStock(id, cantidad);
        return producto.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ===== ELIMINAR PRODUCTO =====

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (productoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // ===== HEALTH CHECK =====

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("{\"status\": \"healthy\", \"service\": \"ms-catalogo\"}");
    }
}
