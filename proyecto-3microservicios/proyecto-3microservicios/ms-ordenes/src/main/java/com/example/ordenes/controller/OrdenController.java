package com.example.ordenes.controller;

import com.example.ordenes.model.Orden;
import com.example.ordenes.repository.OrdenRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenController {

	@Autowired
	private OrdenRepository ordenRepository;

	@GetMapping
	public List<Orden> obtenerTodas() {
		return ordenRepository.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Orden> obtenerPorId(@PathVariable Long id) {
		Optional<Orden> orden = ordenRepository.findById(id);
		return orden.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@GetMapping("/numero/{numeroOrden}")
	public ResponseEntity<Orden> obtenerPorNumero(@PathVariable String numeroOrden) {
		Optional<Orden> orden = ordenRepository.findByNumeroOrden(numeroOrden);
		return orden.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@GetMapping("/cliente/{clienteId}")
	public List<Orden> obtenerPorCliente(@PathVariable Long clienteId) {
		return ordenRepository.findByClienteId(clienteId);
	}

	@PostMapping
	public ResponseEntity<Orden> crear(@Valid @RequestBody Orden orden) {
		Orden nuevaOrden = ordenRepository.save(orden);
		return ResponseEntity.status(HttpStatus.CREATED).body(nuevaOrden);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Orden> actualizar(@PathVariable Long id, @Valid @RequestBody Orden ordenDetails) {
		Optional<Orden> ordenOptional = ordenRepository.findById(id);
		if (ordenOptional.isPresent()) {
			Orden orden = ordenOptional.get();
			orden.setEstado(ordenDetails.getEstado());
			orden.setTotal(ordenDetails.getTotal());
			return ResponseEntity.ok(ordenRepository.save(orden));
		}
		return ResponseEntity.notFound().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Long id) {
		if (ordenRepository.existsById(id)) {
			ordenRepository.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
}
