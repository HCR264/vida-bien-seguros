package com.trainibit.labs.mso_es_consulta_seguros_v1.dto.response;

import com.trainibit.labs.mso_es_consulta_seguros_v1.model.Requisitos;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class ErrorResponse {
    private int errorCode;
    private String errorMessage;
}
