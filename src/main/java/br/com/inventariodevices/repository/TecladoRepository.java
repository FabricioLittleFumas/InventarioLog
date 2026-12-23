package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.Teclado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface TecladoRepository extends JpaRepository<Teclado, Long>,
        JpaSpecificationExecutor<Teclado> {
}
