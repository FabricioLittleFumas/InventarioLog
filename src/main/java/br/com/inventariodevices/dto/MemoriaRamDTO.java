package br.com.inventariodevices.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.*;

public record MemoriaRamDTO(
        Long id,
        @NotNull @Positive Long inventarioId,
        @Size(max = 255) String fabricante,
        @Size(max = 255) String modelo,
        @Size(max = 255) String numeroSerie,
        @PositiveOrZero @Digits(integer = 10, fraction = 2) BigDecimal capacidadeGb,
        @Size(max = 255) String tipo,
        @PositiveOrZero Integer velocidadeMhz,
        @Size(max = 255) String slot) {
}
