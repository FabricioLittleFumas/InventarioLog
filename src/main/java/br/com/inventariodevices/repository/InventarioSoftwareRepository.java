package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.InventarioSoftware;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface InventarioSoftwareRepository extends JpaRepository<InventarioSoftware, Long>,
        JpaSpecificationExecutor<InventarioSoftware> {
}
