package br.com.inventariodevices.dto;

import jakarta.validation.constraints.*;

public record SoftwareDTO(
        Long id,
        @NotBlank @Size(max = 255) String nome,
        @Size(max = 255) String fabricante,
        @Size(max = 255) String categoria,
        Boolean requerLicenca,
        Boolean autorizado,
        String observacao) {
}
