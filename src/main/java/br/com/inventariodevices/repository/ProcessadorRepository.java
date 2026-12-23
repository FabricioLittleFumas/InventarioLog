package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.Processador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ProcessadorRepository extends JpaRepository<Processador, Long>,
        JpaSpecificationExecutor<Processador> {
}
