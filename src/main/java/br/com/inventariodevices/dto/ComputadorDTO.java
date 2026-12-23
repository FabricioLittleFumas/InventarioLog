package br.com.inventariodevices.dto;

import br.com.inventariodevices.enums.TipoEquipamento;
import br.com.inventariodevices.enums.StatusEquipamento;
import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

public record ComputadorDTO(
        Long id,
        @NotBlank @Size(max = 255) String nome,
        @Size(max = 255) String fabricante,
        @Size(max = 255) String modelo,
        @Size(max = 255) String numeroSerie,
        @Size(max = 255) String uuidBios,
        @Size(max = 255) String patrimonio,
        TipoEquipamento tipoEquipamento,
        StatusEquipamento status,
        LocalDateTime dataCadastro,
        LocalDateTime ultimaColeta,
        String observacao) {
}
