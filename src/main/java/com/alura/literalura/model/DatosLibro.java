package com.alura.literalura.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosLibro(
        @JsonAlias("id") Integer id,
        @JsonAlias("title") String titulo,
        @JsonAlias("authors") List<DatosAutor> escritor,
        @JsonAlias("languages") List<String> idioma
) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record DatosRespuesta(
            @JsonAlias("results") List<DatosLibro> resultados
    ) {}
}