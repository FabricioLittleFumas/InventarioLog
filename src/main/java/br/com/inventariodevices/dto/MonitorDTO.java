package br.com.inventariodevices.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.*;

public record MonitorDTO(
        Long id,
        @NotNull @Positive Long inventarioId,
        @Size(max = 255) String nome,
        @Size(max = 255) String fabricante,
        @Size(max = 255) String modelo,
        @Size(max = 255) String numeroSerie,
        @Size(max = 255) String resolucao,
        @PositiveOrZero @Digits(integer = 10, fraction = 2) BigDecimal polegadas,
        @Size(max = 255) String patrimonio) {
}
