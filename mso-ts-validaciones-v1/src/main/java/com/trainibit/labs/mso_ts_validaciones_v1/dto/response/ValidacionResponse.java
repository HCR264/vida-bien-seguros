package com.trainibit.labs.mso_ts_validaciones_v1.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ValidacionResponse {
    private int responseCode;
    private String responseMessage;
}
