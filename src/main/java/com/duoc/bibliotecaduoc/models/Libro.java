package com.duoc.bibliotecaduoc.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

// setter, getter
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Libro {

    @NotNull(message = "El Id es obligatorio")
    private long id;

    @NotBlank(message = "El Isbn es obligatorio")
    private String isbn;

    @NotBlank(message = "El titulo no puede estar vacio")
    private String titulo;

    @NotBlank(message = "El libro debe tener una editorial")
    private String editorial;

    @NotNull(message = "El librodebe tener una fecha de publicacion")
    private int fechaPublicacion;

    @NotBlank(message = "El libro debe decir quien es su autor")
    private String autor;

}