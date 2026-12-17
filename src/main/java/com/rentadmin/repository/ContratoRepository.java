package com.rentadmin.repository;

import com.rentadmin.entity.Contrato;
import com.rentadmin.enums.EstadoContrato;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContratoRepository extends JpaRepository<Contrato, Long> {

    List<Contrato> findByEstado(EstadoContrato estado);

    boolean existsByLocal_IdAndEstado(
            Long localId, EstadoContrato estado
    );

    List<Contrato> findByInquilino_Id(Long inquilinoId);
}
