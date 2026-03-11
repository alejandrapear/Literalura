package com.aluracursos.literalura.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxlm.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknow = true)
public record DatosAutor(
        @JsonAlias("name") String nombre,
        @jsonAlias("birth_year") Integer fechaDeNacimiento,
        @jsonAlias("death_year") Integer fechaDeFallecimiento
) {}
