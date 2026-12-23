package br.com.inventariodevices.dto;

import java.time.LocalDateTime;
import java.math.BigDecimal;
import jakarta.validation.constraints.*;

public record InventarioDTO(
        Long id,
        @NotNull @Positive Long computadorId,
        @Positive Long usuarioId,
        @Positive Long setorId,
        @Positive Long sistemaOperacionalId,
        @NotNull LocalDateTime dataColeta,
        LocalDateTime dataImportacao,
        @Size(max = 255) String nomeComputador,
        @PositiveOrZero @Digits(integer = 10, fraction = 2) BigDecimal memoriaTotalGb,
        @Size(max = 255) String enderecoIp,
        @Size(max = 255) String enderecoMac,
        @PositiveOrZero Integer totalProgramasInformado,
        String registroOriginal) {
}
