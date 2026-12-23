package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.Disco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DiscoRepository extends JpaRepository<Disco, Long>,
        JpaSpecificationExecutor<Disco> {
}
