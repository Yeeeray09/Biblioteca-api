package com.biblioteca.biblioteca.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.biblioteca.biblioteca.model.Libro;
import com.biblioteca.biblioteca.repository.LibroRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LibroService {

    private final LibroRepository libroRepository;

    public List<Libro> findAll() {
        return libroRepository.findAll();
    }

    public Optional<Libro> findById(Long id) {
        return libroRepository.findById(id);
    }

    public Libro save(Libro libro) {
        return libroRepository.save(libro);
    }

    public void deleteById(Long id) {
        libroRepository.deleteById(id);
    }
    public Libro update(Long id, Libro libroActualizado) {
    return libroRepository.findById(id).map(libro -> {
        libro.setTitulo(libroActualizado.getTitulo());
        libro.setIsbn(libroActualizado.getIsbn());
        libro.setAnioPublicacion(libroActualizado.getAnioPublicacion());
        return libroRepository.save(libro);
    }).orElseThrow();
}

    public List<Libro> buscar(String titulo) {
        if (titulo != null && !titulo.isEmpty()) {
            return libroRepository.findByTituloContainingIgnoreCase(titulo);
        }
        return libroRepository.findAll();
    }

}

