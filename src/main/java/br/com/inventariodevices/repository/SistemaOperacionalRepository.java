package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.SistemaOperacional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SistemaOperacionalRepository extends JpaRepository<SistemaOperacional, Long>,
        JpaSpecificationExecutor<SistemaOperacional> {
}
