package com.tubanco.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tubanco.entidades.Movimiento;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    // Puedes agregar filtros por cuenta, fecha, tipo, etc.
	List<Movimiento> findByCuentaAndFechaBetween(Cuenta cuenta, LocalDateTime desde, LocalDateTime hasta);
}

