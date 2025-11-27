package com.example.validacionsri.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.validacionsri.model.ResultadoResponse;
import com.example.validacionsri.model.UsuarioRequest;
import com.example.validacionsri.service.ValidationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/validacion")
public class ValidationController {

    private final ValidationService validationService;

    public ValidationController(ValidationService validationService) {
        this.validationService = validationService;
    }

    @PostMapping
    public ResponseEntity<ResultadoResponse> validar(@Valid @RequestBody UsuarioRequest request) {
        ResultadoResponse resultado = validationService.validar(request.getCorreo(), request.getRuc(), request.getPlaca());
        return ResponseEntity.ok(resultado);
    }
}