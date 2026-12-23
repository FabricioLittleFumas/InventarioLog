package br.com.inventariodevices.dto;

import br.com.inventariodevices.enums.TipoDisco;
import java.math.BigDecimal;
import jakarta.validation.constraints.*;

public record DiscoDTO(
        Long id,
        @NotNull @Positive Long inventarioId,
        @Size(max = 255) String modelo,
        @Size(max = 255) String fabricante,
        @Size(max = 255) String numeroSerie,
        TipoDisco tipoDisco,
        @PositiveOrZero @Digits(integer = 10, fraction = 2) BigDecimal capacidadeGb,
        @PositiveOrZero @Digits(integer = 10, fraction = 2) BigDecimal espacoLivreGb,
        @Size(max = 255) String interfaceConexao,
        @Size(max = 255) String status) {
}
