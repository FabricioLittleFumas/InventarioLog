package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface InventarioRepository extends JpaRepository<Inventario, Long>,
        JpaSpecificationExecutor<Inventario> {
}
