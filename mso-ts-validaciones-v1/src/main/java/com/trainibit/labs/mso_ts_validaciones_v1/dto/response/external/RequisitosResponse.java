package com.trainibit.labs.mso_ts_validaciones_v1.dto.response.external;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RequisitosResponse {
    private int edadMinima;
    private int edadMaxima;
    private List<Integer> idGeneros;
}
