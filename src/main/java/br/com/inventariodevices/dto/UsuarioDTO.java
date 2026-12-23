package br.com.inventariodevices.dto;

import jakarta.validation.constraints.*;

public record UsuarioDTO(
        Long id,
        @NotBlank @Size(max = 255) String login,
        @NotBlank @Size(max = 255) String dominio,
        @Size(max = 255) String nomeCompleto,
        @Size(max = 255) String email,
        Boolean ativo) {
}
