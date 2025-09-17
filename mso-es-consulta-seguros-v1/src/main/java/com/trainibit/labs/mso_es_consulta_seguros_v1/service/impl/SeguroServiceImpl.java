package com.trainibit.labs.mso_es_consulta_seguros_v1.service.impl;

import com.trainibit.labs.mso_es_consulta_seguros_v1.exception.IdentificadorInvalidoException;
import com.trainibit.labs.mso_es_consulta_seguros_v1.exception.IdentificadorNoEncontradoException;
import com.trainibit.labs.mso_es_consulta_seguros_v1.model.Requisitos;
import com.trainibit.labs.mso_es_consulta_seguros_v1.model.Seguro;
import com.trainibit.labs.mso_es_consulta_seguros_v1.service.SeguroService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeguroServiceImpl implements SeguroService {
    private List<Seguro> seguros =  List.of(
            new Seguro(
                    "1",
                    "VIDA",
                    "Protección económica para tu familia en caso de fallecimiento natural o accidental.",
                    "700",
                    List.of("Beneficio económico para tu familia, que se incrementará en caso de fallecimiento accidental.",
                            "Servicio funerario sin costo adicional."),
                    new Requisitos(18, 75, List.of(1,2))
            ),
            new Seguro(
                    "2",
                    "INFARTO",
                    "Protección económica de $50,000 por la primera ocurrencia de infarto al miocardio.",
                    "300",
                    List.of("Envío de ambulancia.",
                            "Consultas médicas telefónicas ilimitadas.",
                            "No se requiere presentar exámenes médicos."),
                    new Requisitos(15, 64, List.of(1,2))
            ),
            new Seguro(
                    "3",
                    "MUJER",
                    " Protección económica de $50,000 por el primer diagnóstico de cáncer de mama o cervicouterino.",
                    "300",
                    List.of("20 consultas psicológicas a domicilio, que aplican siempre y cuando se haya diagnosticado el cáncer.",
                            "Consultas psicológicas por teléfono ilimitadas",
                            "No se requiere presentar exámenes médicos."),
                    new Requisitos(15, 64, List.of(2))
            )

    );

    @Override
    public List<Seguro> getSeguros() {
        return seguros;
    }

    @Override
    public Seguro getSeguroById(String id) {
        if (!id.matches("^[0-9]+$")) {
            throw new IdentificadorInvalidoException("El identificador ingresado no es valido. Por favor verifica y vuelva a intentarlo.");
        }


        return seguros.stream().filter(seguro -> seguro.getId().equals(id)).findFirst().orElseThrow(
                () -> new IdentificadorNoEncontradoException("No se encontró información relacionada con ese identificador.")
        );
    }

}
