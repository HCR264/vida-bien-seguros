package com.trainibit.labs.mso_ts_validaciones_v1.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class ErrorValidationError {
    private int errorCode;
    private String errorMessage;

}
