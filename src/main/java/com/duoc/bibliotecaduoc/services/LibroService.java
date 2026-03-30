package com.duoc.bibliotecaduoc.services;


import com.duoc.bibliotecaduoc.models.Libro;
import com.duoc.bibliotecaduoc.models.LibroDTO;
import com.duoc.bibliotecaduoc.repositories.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> getAll(){
        return this.libroRepository.findall();
    }

    public Libro getLibroById(Long Id){
        return this.libroRepository.findById(Id);
    }

    public List<Map<String, String>> getLibroByIsbn(String Isbn){
        List<Libro> filterIsbn = this.libroRepository.findByIsbn(Isbn);
        List<Map<String, String>> response = new ArrayList<>();
        Map<String, String> dicclibro = new HashMap<>();
        for (Libro libro : filterIsbn){
            dicclibro.put("title", libro.getTitulo());
            dicclibro.put("author", libro.getAutor());
            dicclibro.put("editorial", libro.getEditorial());
            dicclibro.put("isbn", libro.getIsbn());
            response.add(dicclibro);
        }
        return response;
    }

    public Libro save(Libro libroNew){
        return this.libroRepository.save(libroNew);
    }

    public Libro update(Libro libroUpdate){
        return this.libroRepository.update(libroUpdate);
    }

    public void deleteLibroById(Long Id){this.libroRepository.deleteById(Id);}

    public int count(){
        List<Libro> list = this.libroRepository.findall();
        Map<String, Integer> response = new HashMap<>();
        response.put("CantidadLibros", list.size());
        return list.size();
    }

    public Map<String, Integer> count2(){
        List<Libro> list = this.libroRepository.findall();
        Map<String, Integer> response = new HashMap<>();
        response.put("CantidadLibros", list.size());
        return response;
    }

    public Map<String, Integer> count3(){
        Map<String,Integer> response = new HashMap<>();
        response.put("cantidadLibros",this.getAll().size());
        return response;
    }

    public List<Map<String, String>> getBookByAuthor(String author){
        List<Libro> filterAuthor = this.libroRepository.findByAuthor(author);
        List<Map<String, String>> response = new ArrayList<>();
        for (Libro libro : filterAuthor){
            Map<String, String> dicclibro = new HashMap<>();
            dicclibro.put("author", libro.getAutor());
            dicclibro.put("title", libro.getTitulo());
            dicclibro.put("author", libro.getAutor());
            dicclibro.put("editorial", libro.getEditorial());
            response.add(dicclibro);
        }
        return response;
    }

    public List<LibroDTO> getBookByAuthorDTO(String author){
        List<Libro> filterAuthor = this.libroRepository.findByAuthor(author);
        List<LibroDTO> response = new ArrayList<>();
        for (Libro libro : filterAuthor){
            LibroDTO libroDTO = new LibroDTO(
                    libro.getAutor(), libro.getTitulo(), libro.getEditorial()
            );
            response.add(libroDTO);
        }
        return response;
    }
}