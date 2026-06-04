package com.biblioteca.biblioteca.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.biblioteca.biblioteca.model.Libro;
import com.biblioteca.biblioteca.service.LibroService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/libros")
@RequiredArgsConstructor
public class LibroController {

    private final LibroService libroService;

    @GetMapping
    public List<Libro> findAll() {
        return libroService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> findById(@PathVariable Long id) {
        return libroService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Libro> save(@RequestBody Libro libro) {
        return ResponseEntity.status(201).body(libroService.save(libro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        libroService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/buscar")
    public List<Libro> buscar(@RequestParam(required = false) String titulo) {
        return libroService.buscar(titulo);
    }

    @PutMapping("/{id}")
public ResponseEntity<Libro> update(@PathVariable Long id, @RequestBody Libro libro) {
    return ResponseEntity.ok(libroService.update(id, libro));
}
}