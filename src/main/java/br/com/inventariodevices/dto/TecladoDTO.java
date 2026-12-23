package br.com.inventariodevices.dto;

import jakarta.validation.constraints.*;

public record TecladoDTO(
        Long id,
        @NotNull @Positive Long inventarioId,
        @Size(max = 255) String nome,
        @Size(max = 255) String fabricante,
        @Size(max = 255) String modelo,
        @Size(max = 255) String numeroSerie,
        @Size(max = 255) String layout,
        @Size(max = 255) String tipoConexao) {
}
