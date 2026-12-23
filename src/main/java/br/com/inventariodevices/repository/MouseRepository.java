package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.Mouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MouseRepository extends JpaRepository<Mouse, Long>,
        JpaSpecificationExecutor<Mouse> {
}
