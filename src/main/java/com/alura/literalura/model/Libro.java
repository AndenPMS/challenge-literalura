package com.alura.literalura.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "libros")
public class Libro {

    @Id
    private Integer id;
    private String titulo;
    private String idioma;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "autor_id")
    private Autor autor;

    public Libro() {}

    public Libro(DatosLibro datosLibro){
        this.id = datosLibro.id();
        this.titulo = datosLibro.titulo();
        if (datosLibro.idioma() != null && !datosLibro.idioma().isEmpty()) {
            this.idioma = datosLibro.idioma().get(0);
        }
        if (datosLibro.escritor() != null && !datosLibro.escritor().isEmpty()) {
            this.autor = new Autor(datosLibro.escritor().get(0));
        }
    }

    @Override
    public String toString() {
        String nombreAutor = (autor != null) ? autor.getNombre() : "Desconocido";
        return "ID=" + id +
                ", Titulo='" + titulo + '\'' +
                ", Autor='" + nombreAutor + '\'' +
                ", Idioma=" + idioma;
    }

    public Autor getAutor() { return autor; }

    public void setAutor(Autor autor) { this.autor = autor; }

    public Integer getId() { return id; }

    public void setId(Integer id) { this.id = id; }

    public String getTitulo() { return titulo; }

    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getIdioma() { return idioma; }

    public void setIdioma(String idioma) { this.idioma = idioma; }
}