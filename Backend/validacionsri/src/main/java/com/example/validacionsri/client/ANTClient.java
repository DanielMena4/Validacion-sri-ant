package com.example.validacionsri.client;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ANTClient {

    private final RestTemplate restTemplate = new RestTemplate();

    @Cacheable(value = "antCache", key = "#cedula + '_' + #placa")
    public String obtenerPuntosLicencia(String cedula, String placa) {
        String url = "https://consultaweb.ant.gob.ec/PortalWEB/paginas/clientes/clp_grid_citaciones.jsp?ps_tipo_identificacion=CED&ps_identificacion="
                + cedula + "&ps_placa=" + placa;
        return restTemplate.getForObject(url, String.class);
    }
}