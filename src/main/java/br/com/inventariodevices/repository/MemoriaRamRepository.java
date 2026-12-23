package br.com.inventariodevices.repository;

import br.com.inventariodevices.model.MemoriaRam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MemoriaRamRepository extends JpaRepository<MemoriaRam, Long>,
        JpaSpecificationExecutor<MemoriaRam> {
}
