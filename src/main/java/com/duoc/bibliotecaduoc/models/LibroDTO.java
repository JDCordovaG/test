package com.duoc.bibliotecaduoc.models;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LibroDTO {

    private String autor;
    private String titulo;
    private String editorial;
}
