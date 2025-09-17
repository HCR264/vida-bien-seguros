package com.trainibit.labs.mso_ts_validaciones_v1.service;

import com.trainibit.labs.mso_ts_validaciones_v1.dto.request.ValidacionRequest;
import com.trainibit.labs.mso_ts_validaciones_v1.dto.response.ValidacionResponse;

public interface ValidacionService {
    ValidacionResponse validacionSeguro(ValidacionRequest validacionRequest);
}
