package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.Software;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SoftwareRepository extends JpaRepository<Software, Long>,
        JpaSpecificationExecutor<Software> {
}
