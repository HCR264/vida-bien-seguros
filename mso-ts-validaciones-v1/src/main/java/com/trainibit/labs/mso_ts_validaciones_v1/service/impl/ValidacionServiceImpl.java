package com.trainibit.labs.mso_ts_validaciones_v1.service.impl;

import com.trainibit.labs.mso_ts_validaciones_v1.client.ConsultaSegurosFeignClient;
import com.trainibit.labs.mso_ts_validaciones_v1.dto.request.ClienteRequest;
import com.trainibit.labs.mso_ts_validaciones_v1.dto.request.ValidacionRequest;
import com.trainibit.labs.mso_ts_validaciones_v1.dto.response.ErrorValidationError;
import com.trainibit.labs.mso_ts_validaciones_v1.dto.response.ValidacionResponse;
import com.trainibit.labs.mso_ts_validaciones_v1.dto.response.external.SeguroResponse;
import com.trainibit.labs.mso_ts_validaciones_v1.exception.ErrorValidacionException;
import com.trainibit.labs.mso_ts_validaciones_v1.service.ValidacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;

@Service
public class ValidacionServiceImpl implements ValidacionService {
    @Autowired
    private ConsultaSegurosFeignClient consultaSegurosFeignClient;

    public ValidacionResponse validacionSeguro(ValidacionRequest validacionRequest) {
        SeguroResponse seguroResponse = consultaSegurosFeignClient.GetSeguroById(validacionRequest.getIdSeguro());

        System.out.println(validacionRequest.getIdSeguro());
        int edad = Period.between(validacionRequest.getCliente().getFechaNacimiento(), LocalDate.now()).getYears();
        int genero = validacionRequest.getCliente().getIdGenero();

        if (edad < seguroResponse.getRequisitos().getEdadMinima() || edad > seguroResponse.getRequisitos().getEdadMaxima()) {
            throw new ErrorValidacionException("No cumple con requisitos.");
        }

        if (!seguroResponse.getRequisitos().getIdGeneros().contains(genero)) {
            throw new ErrorValidacionException("No cumple con requisitos.");
        }

        return new ValidacionResponse(201, "Cuentas con los requisitos. Felicidades");
    }
}
