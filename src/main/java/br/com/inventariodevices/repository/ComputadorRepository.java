package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.Computador;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import br.com.inventariodevices.dto.VinculoDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ComputadorRepository extends JpaRepository<Computador, Long>,
        JpaSpecificationExecutor<Computador> {

    @Query("select new br.com.inventariodevices.dto.VinculoDTO(v.id, concat(v.login, '@', v.dominio)) "
            + "from Computador origem join origem.usuarios v where origem.id = ?1 order by v.login, v.id")
    List<VinculoDTO> listarUsuarios(Long id);
}
