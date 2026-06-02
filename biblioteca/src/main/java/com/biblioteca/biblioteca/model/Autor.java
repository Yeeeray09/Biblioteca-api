package com.biblioteca.biblioteca.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String nacionalidad;

    // Esta relación es la contraparte de la que tiene 'Libro'
    // 'mappedBy = "autor"' debe coincidir con el nombre del atributo en Libro.java
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL)
    @JsonIgnore 
    private List<Libro> libros;
}