package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.Monitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MonitorRepository extends JpaRepository<Monitor, Long>,
        JpaSpecificationExecutor<Monitor> {
}
