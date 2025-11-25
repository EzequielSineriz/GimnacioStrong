package com.GimnasioStrong.repository;

import com.GimnasioStrong.model.MetodoPago;
import com.GimnasioStrong.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository <Pago,Long> {
    // Buscar pagos por socio (OK)
    List<Pago> findBySocioId(Long socioId);

    // Buscar pagos por metodo de pago (ENUM)
    List<Pago> findByMetodoPago(MetodoPago metodoPago);

    // Buscar pagos en un rango de fechas
    List<Pago> findByFechaPagoBetween(LocalDate desde, LocalDate hasta);
}
