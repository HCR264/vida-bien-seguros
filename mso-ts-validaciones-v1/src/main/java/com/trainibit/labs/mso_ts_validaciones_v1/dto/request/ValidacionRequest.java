package com.trainibit.labs.mso_ts_validaciones_v1.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ValidacionRequest {
    private int idSeguro;
    private ClienteRequest cliente;
}
