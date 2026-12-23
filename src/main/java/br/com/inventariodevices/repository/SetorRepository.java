package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.Setor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SetorRepository extends JpaRepository<Setor, Long>,
        JpaSpecificationExecutor<Setor> {
}
