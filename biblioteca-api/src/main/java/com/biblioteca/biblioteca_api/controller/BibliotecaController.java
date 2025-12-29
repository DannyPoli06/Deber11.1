package com.biblioteca.biblioteca_api.controller;


import com.biblioteca.biblioteca_api.model.Libro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/libros")
public class BibliotecaController {

    private List<Libro> libros = new ArrayList<>();

    //GET /libros
    @GetMapping
    public ResponseEntity<List<Libro>> obtenerLibros() {
        return new ResponseEntity<>(libros, HttpStatus.OK);
    }

    //GET /libros/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerLibroPorId(@PathVariable Long id) {
        for (Libro libro : libros) {
            if (libro.getId().equals(id)) {
                return new ResponseEntity<>(libro, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //GET /libros/buscar?autor=...&anio=...
    @GetMapping("/buscar")
    public ResponseEntity<List<Libro>> buscarLibros(
            @RequestParam String autor,
            @RequestParam(required = false) String anio) {

        List<Libro> resultado = libros.stream()
                .filter(l -> l.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());

        if (anio != null) {
            resultado = resultado.stream()
                    .filter(l -> l.getAnioPublicacion().equals(anio))
                    .collect(Collectors.toList());
        }

        return new ResponseEntity<>(resultado, HttpStatus.OK);
    }

    //POST /libros
    @PostMapping
    public ResponseEntity<Libro> agregarLibro(@RequestBody Libro libro) {
        libros.add(libro);
        return new ResponseEntity<>(libro, HttpStatus.CREATED);
    }




}
