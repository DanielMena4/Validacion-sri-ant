package com.example.validacionsri.service;

import org.springframework.stereotype.Service;

import com.example.validacionsri.client.ANTClient;
import com.example.validacionsri.client.SRIClient;
import com.example.validacionsri.model.ResultadoResponse;
@Service
public class ValidationService {

    private final SRIClient sriClient;
    private final ANTClient antClient;

    public ValidationService(SRIClient sriClient, ANTClient antClient) {
        this.sriClient = sriClient;
        this.antClient = antClient;
    }

    public ResultadoResponse validar(String correo, String ruc, String placa) {
        // Verificar contribuyente
        String existe = sriClient.verificarContribuyente(ruc);
        if (!"true".equalsIgnoreCase(existe)) {
            throw new RuntimeException("RUC no es contribuyente");
        }


        String datosContribuyente = sriClient.obtenerDatosContribuyente(ruc);


        String datosVehiculo = sriClient.obtenerDatosVehiculo(placa);


        String puntosLicencia = antClient.obtenerPuntosLicencia(ruc, placa);

        ResultadoResponse response = new ResultadoResponse();
        response.setNombre(datosContribuyente);
        response.setTipoContribuyente("Persona Natural"); // ajustar según respuesta real
        response.setPlaca(placa);
        response.setPuntosLicencia(puntosLicencia);

        return response;
    }
}