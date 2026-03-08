package com.alura.literalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "autores")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Integer fechaNacimiento;
    private Integer fechaMuerte;

    public Autor() {}

    public Autor(DatosAutor datosAutor) {
        this.nombre = datosAutor.nombre();
        this.fechaNacimiento = datosAutor.FechaNacimiento();
        this.fechaMuerte = datosAutor.FechaMuerte();
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public Integer getFechaNacimiento() { return fechaNacimiento; }
    public Integer getFechaMuerte() { return fechaMuerte; }
}