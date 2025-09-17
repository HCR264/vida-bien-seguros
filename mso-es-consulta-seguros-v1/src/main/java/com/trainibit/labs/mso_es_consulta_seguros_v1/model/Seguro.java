package com.trainibit.labs.mso_es_consulta_seguros_v1.model;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Setter
@Getter
public class Seguro {
    private String id;
    private String nombre;
    private String descripcion;
    private String primaTotal;
    private List<String> beneficios;
    private Requisitos requisitos;

    public Seguro(String id, String nombre, String descripcion, String primaTotal,  List<String> beneficios, Requisitos requisitos) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.primaTotal = primaTotal;
        this.beneficios = beneficios;
        this.requisitos = requisitos;
    }
}
