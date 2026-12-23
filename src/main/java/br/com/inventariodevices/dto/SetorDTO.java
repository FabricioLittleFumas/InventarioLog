package br.com.inventariodevices.dto;

import jakarta.validation.constraints.*;

public record SetorDTO(
        Long id,
        @NotBlank @Size(max = 255) String nome,
        String caminhoCompleto,
        @Positive Long setorPaiId) {
}
