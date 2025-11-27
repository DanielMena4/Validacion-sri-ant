package com.example.validacionsri.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

public class UsuarioRequest {

    @Getter
    @Setter
    @NotBlank(message = "Correo es obligatorio")
    @Email(message = "Correo inválido")
    private String correo;

    @Getter
    @Setter
    @NotBlank(message = "RUC es obligatorio")
    @Pattern(regexp = "\\d{13}", message = "RUC debe tener 13 dígitos")
    private String ruc;

    @Getter
    @Setter
    @NotBlank(message = "Placa es obligatoria")
    private String placa;

}