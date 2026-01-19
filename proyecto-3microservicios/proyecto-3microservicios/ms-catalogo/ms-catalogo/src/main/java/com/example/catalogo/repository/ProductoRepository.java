package com.example.catalogo.repository;

import com.example.catalogo.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    Optional<Producto> findByNombre(String nombre);
    List<Producto> findByCategoria(String categoria);
    List<Producto> findByStockGreaterThan(Integer stock);
    List<Producto> findByPrecioBetween(Double minPrecio, Double maxPrecio);
}
