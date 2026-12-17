
package com.rentadmin.service;

import com.rentadmin.dto.DashboardResponse;
import com.rentadmin.dto.PagoResponse;
import com.rentadmin.enums.EstadoContrato;
import com.rentadmin.enums.EstadoLocal;
import com.rentadmin.enums.EstadoPago;
import com.rentadmin.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardService {

    private final LocalRepository localRepository;
    private final InquilinoRepository inquilinoRepository;
    private final ContratoRepository contratoRepository;
    private final PagoService pagoService;

    public DashboardResponse resumen() {

        List<PagoResponse> pagos = pagoService.listar();

        long pendientes = pagos.stream()
                .filter(p -> p.estado() == EstadoPago.PENDIENTE)
                .count();

        long vencidos = pagos.stream()
                .filter(p -> p.estado() == EstadoPago.VENCIDO)
                .count();

        long realizados = pagos.stream()
                .filter(p -> p.estado() == EstadoPago.PAGADO)
                .count();

        BigDecimal ingresos = pagos.stream()
                .filter(p -> p.fechaPago() != null)
                .filter(p -> YearMonth.from(p.fechaPago())
                        .equals(YearMonth.now()))
                .map(PagoResponse::monto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal montoPendiente = pagos.stream()
                .filter(p -> p.estado() != EstadoPago.PAGADO)
                .map(PagoResponse::monto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new DashboardResponse(
                localRepository.count(),

                localRepository.countByEstado(
                        EstadoLocal.DISPONIBLE),

                localRepository.countByEstado(
                        EstadoLocal.OCUPADO),

                localRepository.countByEstado(
                        EstadoLocal.MANTENIMIENTO),

                inquilinoRepository.count(),

                contratoRepository.findByEstado(
                        EstadoContrato.ACTIVO).size(),

                pendientes,
                vencidos,
                realizados,
                ingresos,
                montoPendiente
        );
    }
}
