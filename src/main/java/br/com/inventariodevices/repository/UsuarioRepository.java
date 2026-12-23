package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.Usuario;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import br.com.inventariodevices.dto.VinculoDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>,
        JpaSpecificationExecutor<Usuario> {

    @Query("select new br.com.inventariodevices.dto.VinculoDTO(v.id, concat(v.nome, ' · ', coalesce(v.modelo, ''))) "
            + "from Usuario origem join origem.computadores v where origem.id = ?1 order by v.nome, v.id")
    List<VinculoDTO> listarComputadores(Long id);
}
