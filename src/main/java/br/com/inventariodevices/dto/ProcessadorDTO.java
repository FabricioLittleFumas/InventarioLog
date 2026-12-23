package br.com.inventariodevices.dto;

import jakarta.validation.constraints.*;

public record ProcessadorDTO(
        Long id,
        @NotNull @Positive Long inventarioId,
        @NotBlank @Size(max = 255) String nome,
        @Size(max = 255) String fabricante,
        @Size(max = 255) String modelo,
        @PositiveOrZero Integer frequenciaMhz,
        @PositiveOrZero Integer quantidadeNucleos,
        @PositiveOrZero Integer processadoresLogicos,
        @Size(max = 255) String processorId) {
}
