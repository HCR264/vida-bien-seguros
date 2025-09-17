package com.trainibit.labs.mso_es_consulta_seguros_v1.controller;

import com.trainibit.labs.mso_es_consulta_seguros_v1.model.Seguro;
import com.trainibit.labs.mso_es_consulta_seguros_v1.service.SeguroService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/vidabien/v1")
public class SegurosController {

    private static final Logger logger = LoggerFactory.getLogger(SegurosController.class);

    @Autowired
    private SeguroService seguroService;

    @GetMapping("/seguros")
    public ResponseEntity<List<Seguro>> getSeguros() {
        logger.info("getSeguros()");
        return ResponseEntity.ok(seguroService.getSeguros());
    }

    @GetMapping("/seguros/{id}")
    public ResponseEntity<Seguro> getSeguro(@PathVariable String id) {
        return ResponseEntity.ok(seguroService.getSeguroById(id));
    }
}
