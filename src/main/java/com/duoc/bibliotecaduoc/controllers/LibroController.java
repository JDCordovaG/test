package com.duoc.bibliotecaduoc.controllers;


import com.duoc.bibliotecaduoc.models.Libro;
import com.duoc.bibliotecaduoc.models.LibroDTO;
import com.duoc.bibliotecaduoc.services.LibroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1/Libros")
@Validated
public class LibroController {


    @Autowired
    private LibroService libroService;

    @GetMapping
    public ResponseEntity<List<Libro>> GetAll(){
        return ResponseEntity.status(HttpStatus.OK).body(
                this.libroService.getAll()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> getById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(
                this.libroService.getLibroById(id)
        );
    }

    @PostMapping
    public ResponseEntity<Libro> save(@Valid @RequestBody Libro libro){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                this.libroService.save(libro)
        );
    }

    @GetMapping("/total")
    public ResponseEntity<Integer> getTotal(){
        return ResponseEntity.status(HttpStatus.OK).body(this.libroService.count());
    }

    @GetMapping("/author/{author}")
    public ResponseEntity<List<Map<String, String>>> getByAuthor(@PathVariable String author) {
        return ResponseEntity.status(HttpStatus.OK).body(this.libroService.getBookByAuthor(author));
    }

    @GetMapping("/author/dto/{author}")
    public ResponseEntity<List<LibroDTO>> getByAuthorDTO(@PathVariable String author) {
        return ResponseEntity.status(HttpStatus.OK).body(this.libroService.getBookByAuthorDTO(author));
    }

    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<List<Map<String, String>>> getByIsbn(@PathVariable String isbn) {
        return ResponseEntity.status(HttpStatus.OK).body(this.libroService.getLibroByIsbn(isbn));
    }

}