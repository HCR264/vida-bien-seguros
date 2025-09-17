package com.trainibit.labs.mso_es_consulta_seguros_v1.service;

import com.trainibit.labs.mso_es_consulta_seguros_v1.model.Seguro;

import java.util.List;

public interface SeguroService {
    List<Seguro> getSeguros();
    Seguro getSeguroById(String id);
}
