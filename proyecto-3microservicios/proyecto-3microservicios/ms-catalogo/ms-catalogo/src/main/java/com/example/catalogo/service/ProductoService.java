package com.example.catalogo.service;

import com.example.catalogo.model.Producto;
import com.example.catalogo.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    // Listar todos los productos
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    // Obtener producto por ID
    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    // Obtener producto por nombre
    public Optional<Producto> obtenerPorNombre(String nombre) {
        return productoRepository.findByNombre(nombre);
    }

    // Obtener productos por categoría
    public List<Producto> obtenerPorCategoria(String categoria) {
        return productoRepository.findByCategoria(categoria);
    }

    // Obtener productos con stock disponible
    public List<Producto> obtenerConStockDisponible(Integer minStock) {
        return productoRepository.findByStockGreaterThan(minStock);
    }

    // Obtener productos por rango de precio
    public List<Producto> obtenerPorRangoPrecio(Double minPrecio, Double maxPrecio) {
        return productoRepository.findByPrecioBetween(minPrecio, maxPrecio);
    }

    // Crear nuevo producto
    public Producto crear(Producto producto) {
        return productoRepository.save(producto);
    }

    // Actualizar producto
    public Optional<Producto> actualizar(Long id, Producto productoDetails) {
        return productoRepository.findById(id).map(producto -> {
            producto.setNombre(productoDetails.getNombre());
            producto.setDescripcion(productoDetails.getDescripcion());
            producto.setPrecio(productoDetails.getPrecio());
            producto.setCategoria(productoDetails.getCategoria());
            producto.setStock(productoDetails.getStock());
            return productoRepository.save(producto);
        });
    }

    // Actualizar stock de un producto
    public Optional<Producto> actualizarStock(Long id, Integer nuevoStock) {
        return productoRepository.findById(id).map(producto -> {
            producto.setStock(nuevoStock);
            return productoRepository.save(producto);
        });
    }

    // Reducir stock (cuando se vende)
    public Optional<Producto> reducirStock(Long id, Integer cantidad) {
        return productoRepository.findById(id).map(producto -> {
            if (producto.getStock() >= cantidad) {
                producto.setStock(producto.getStock() - cantidad);
                return productoRepository.save(producto);
            }
            return null;
        });
    }

    // Incrementar stock
    public Optional<Producto> incrementarStock(Long id, Integer cantidad) {
        return productoRepository.findById(id).map(producto -> {
            producto.setStock(producto.getStock() + cantidad);
            return productoRepository.save(producto);
        });
    }

    // Eliminar producto
    public boolean eliminar(Long id) {
        if (productoRepository.existsById(id)) {
            productoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
