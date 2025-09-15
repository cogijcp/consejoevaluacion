package com.consejo.evaluacion.services;

import com.consejo.evaluacion.model.Movimiento;
import com.consejo.evaluacion.model.Cuenta;
import com.consejo.evaluacion.repository.MovimientoRepository;
import com.consejo.evaluacion.repository.CuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MovimientoService {

    @Autowired
    private MovimientoRepository movimientoRepository;

    @Autowired
    private CuentaRepository cuentaRepository;

    public List<Movimiento> listarTodos() {
        return movimientoRepository.findAll();
    }

    public Optional<Movimiento> obtenerPorId(Long id) {
        return movimientoRepository.findById(id);
    }

    public Movimiento registrarMovimiento(Movimiento movimiento) {
		Cuenta cuenta = cuentaRepository.findById(movimiento.getCuenta().getId())
			.orElseThrow(() -> new IllegalArgumentException("Cuenta no encontrada"));

		Double saldoActual = cuenta.getSaldoInicial();
		Double valorMovimiento = movimiento.getValor();
		Double nuevoSaldo = saldoActual + valorMovimiento;

		// Validar saldo insuficiente para retiros
		if (valorMovimiento < 0 && nuevoSaldo < 0) {
			throw new IllegalArgumentException("Saldo no disponible");
		}

		// Actualizar saldo en cuenta
		cuenta.setSaldoInicial(nuevoSaldo);
		cuentaRepository.save(cuenta);

		// Registrar movimiento
		movimiento.setFecha(LocalDateTime.now());
		movimiento.setSaldo(nuevoSaldo);
		movimiento.setCuenta(cuenta);

		return movimientoRepository.save(movimiento);
   }

    public Movimiento actualizarMovimiento(Long id, Movimiento actualizado) {
        return movimientoRepository.findById(id).map(movimiento -> {
            movimiento.setTipoMovimiento(actualizado.getTipoMovimiento());
            movimiento.setValor(actualizado.getValor());
            movimiento.setFecha(LocalDateTime.now());
            movimiento.setSaldo(movimiento.getCuenta().getSaldoInicial() + actualizado.getValor());
            return movimientoRepository.save(movimiento);
        }).orElseThrow(() -> new IllegalArgumentException("Movimiento no encontrado"));
    }

    public void eliminar(Long id) {
        movimientoRepository.deleteById(id);
    }
}



