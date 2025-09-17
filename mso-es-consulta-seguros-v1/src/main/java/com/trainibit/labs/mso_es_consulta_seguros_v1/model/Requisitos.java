package com.trainibit.labs.mso_es_consulta_seguros_v1.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Requisitos {
    private int edadMinima;
    private int edadMaxima;
    private List<Integer> idGeneros;

    public Requisitos(int edadMinima, int edadMaxima, List<Integer> idGeneros) {
        this.edadMinima = edadMinima;
        this.edadMaxima = edadMaxima;
        this.idGeneros = idGeneros;
    }
}

