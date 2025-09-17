package com.trainibit.labs.mso_ts_validaciones_v1.dto.response.external;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SeguroResponse {
    private String id;
    private String nombre;
    private String descripcion;
    private String primaTotal;
    private List<String> beneficios;
    private RequisitosResponse requisitos;
}
