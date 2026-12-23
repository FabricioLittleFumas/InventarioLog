package br.com.inventariodevices.dto;

import jakarta.validation.constraints.*;

public record SistemaOperacionalDTO(
        Long id,
        @NotBlank @Size(max = 255) String nome,
        @Size(max = 255) String versao,
        @Size(max = 255) String arquitetura,
        @Size(max = 255) String build,
        @Size(max = 255) String fabricante) {
}
