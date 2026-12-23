package br.com.inventariodevices.dto;

import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

public record InventarioSoftwareDTO(
        Long id,
        @NotNull @Positive Long inventarioId,
        @NotNull @Positive Long softwareId,
        @Size(max = 255) String versao,
        @Size(max = 255) String arquitetura,
        LocalDateTime dataInstalacao,
        String nomeOriginal,
        String diretorioInstalacao) {
}
