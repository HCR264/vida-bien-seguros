package com.trainibit.labs.mso_ts_validaciones_v1.controller;

import com.trainibit.labs.mso_ts_validaciones_v1.dto.request.ValidacionRequest;
import com.trainibit.labs.mso_ts_validaciones_v1.dto.response.ValidacionResponse;
import com.trainibit.labs.mso_ts_validaciones_v1.service.ValidacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vidabien/v1")
public class ValidacionController {

    @Autowired
    private ValidacionService validacionService;

    @PostMapping("/validaciones")
    public ResponseEntity<ValidacionResponse> validacion(@RequestBody ValidacionRequest validacionRequest) {
        return ResponseEntity.ok(validacionService.validacionSeguro(validacionRequest));
    }
}
