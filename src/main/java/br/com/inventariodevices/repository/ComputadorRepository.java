package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.Computador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ComputadorRepository extends JpaRepository<Computador, Long>,
        JpaSpecificationExecutor<Computador> {
}
