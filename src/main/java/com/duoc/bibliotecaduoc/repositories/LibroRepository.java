package com.duoc.bibliotecaduoc.repositories;

import com.duoc.bibliotecaduoc.models.Libro;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class LibroRepository {

    // Lista de libros
    private List<Libro> listaLibros = new ArrayList<>();

    // Obtener todos los libros
    public List<Libro> findall(){
        return this.listaLibros;
    }

    // Obtener libro por ID
    public Libro findById(Long id){
        for (Libro libro : this.listaLibros){
            if (Objects.equals(libro.getId(), id)){
                return libro;
            }
        }
        return null;
    }

    // Obtener Libro por Isbn
    public List<Libro> findByIsbn(String isbn){
        List<Libro> filterIsbn = new ArrayList<>();
        for (Libro libro : this.listaLibros){
            if (libro.getIsbn().equals(isbn)){
                filterIsbn.add(libro);
            }
        }
        return filterIsbn;
    }

    // Agregar Libro por ID
    public Libro save(Libro libro){
        Libro findById = this.findById(libro.getId());
        if(findById == null){
            List<Libro> bookFindIsbn = this.findByIsbn(libro.getIsbn());
            if (bookFindIsbn == null){
                this.listaLibros.add(libro);
                return libro;
            }else{
                throw new RuntimeException("Book with isbn"+libro.getIsbn()+" already exists");
            }
        }else{
            throw new RuntimeException("Book with id "+libro.getId()+" already exists");
        }
    }

    // actualizar Libro por ID
    public Libro update(Libro libro){
        Long id = 0l;
        int posicion = 0;

        for (int i = 0; i<this.listaLibros.size();i++){
            if (this.listaLibros.get(i).getId() == libro.getId()){
                id = this.listaLibros.get(i).getId();
                posicion = i;
            }
        }
        this.listaLibros.set(posicion,libro);
        return libro;
    }

    // eliminar Libro por Id
    public void deleteById(Long id) {
        Libro libro = this.findById(id);
        this.listaLibros.remove(libro);
    }


    public LibroRepository(){
        listaLibros.add(new Libro(
                1,
                "9789569646638",
                "Fuego y Sangre",
                "Penguin Random House Grupo Editorial",
                2018,
                "George R. R. Martin"
        ));
        listaLibros.add(new Libro(
                2,
                "9789563494150",
                "Quique Hache: El Mall Embrujado y Otras Historias",
                "Sm Ediciones",
                2014,
                "Sergio Gomez"));
        listaLibros.add(new Libro(
                3,
                "9781484256251",
                "Spring Boot Persistence Best Practices",
                "Apress",
                2020,
                "Anghel Leonard"
        ));
        listaLibros.add(new Libro(
                4,
                "9789566075752",
                "Harry Potter y la piedra filosofal",
                "Salamandra",
                2024,
                "J. K. Rowling"
        ));
        listaLibros.add(new Libro(
                5,
                "9780439139601",
                "Harry Potter y el prisionero de Azkaban",
                "Scholastic",
                1999,
                "J. K. Rowling"
        ));
        listaLibros.add(new Libro(
                6,
                "9780439136365",
                "Harry Potter y el cáliz de fuego",
                "Scholastic",
                2000,
                "J. K. Rowling"
        ));
        listaLibros.add(new Libro(
                7,
                "9780321127426",
                "Effective Java",
                "Addison- Wesley",
                2008,
                "Joshua Bloch"
        ));
        listaLibros.add(new Libro(
                8,
                "9780134685991",
                "Clean Architecture",
                "Prentice ESCUELA DE ADMINISTRACIÓN Y NEGOCIOS Hall",
                2017,
                "Robert C. Martin"
        ));
        listaLibros.add(new Libro(
                9,
                "9780201633610",
                "Design Patterns",
                "Addison- Wesley",
                1994,
                "Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides"
        ));
        listaLibros.add(new Libro(
                10,
                "9780132350884",
                "Clean Code",
                "Prentice Hall",
                2008,
                "Robert C. Martin"
        ));
    }

    public List<Libro> findByAuthor(String autor){
        List<Libro> filterAuthor = new ArrayList<>();
        for (Libro libro : this.listaLibros){
            if (libro.getAutor().equals(autor)){
                filterAuthor.add(libro);
            }
        }
        return filterAuthor;
    }
}