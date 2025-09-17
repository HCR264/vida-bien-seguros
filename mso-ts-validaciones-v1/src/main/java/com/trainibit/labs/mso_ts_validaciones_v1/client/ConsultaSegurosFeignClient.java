package com.trainibit.labs.mso_ts_validaciones_v1.client;

import com.trainibit.labs.mso_ts_validaciones_v1.dto.response.external.SeguroResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "consulta-seguros", url = "${consulta-seguros.url}")
public interface ConsultaSegurosFeignClient {
    @GetMapping("/vidabien/v1/seguros/{id}")
    SeguroResponse GetSeguroById(@PathVariable("id") int id);
}
