package com.rentadmin.repository;

import com.rentadmin.entity.Pago;
import com.rentadmin.enums.EstadoPago;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface PagoRepository extends JpaRepository<Pago, Long> {

    List<Pago> findByContrato_Id(Long contratoId);

    List<Pago> findByEstado(EstadoPago estado);

    boolean existsByContrato_Id(Long contratoId);

    boolean existsByContrato_IdAndFechaVencimiento(
            Long contratoId, LocalDate fechaVencimiento);

    boolean existsByContrato_IdAndFechaVencimientoAndIdNot(
            Long contratoId, LocalDate fechaVencimiento, Long id);
}