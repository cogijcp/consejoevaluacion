package com.consejo.evaluacion.services;

import com.consejo.evaluacion.model.Cliente;
import com.consejo.evaluacion.model.Cuenta;
import com.consejo.evaluacion.model.Movimiento;
import com.consejo.evaluacion.repository.ClienteRepository;
import com.consejo.evaluacion.repository.CuentaRepository;
import com.consejo.evaluacion.repository.MovimientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class ReporteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private CuentaRepository cuentaRepository;

    @Autowired
    private MovimientoRepository movimientoRepository;

    public Map<String, Object> generarEstadoDeCuenta(Long clienteId, LocalDateTime desde, LocalDateTime hasta) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

        List<Cuenta> cuentas = cuentaRepository.findByCliente(cliente);
        Map<String, Object> reporte = new LinkedHashMap<>();

        List<Map<String, Object>> cuentasDetalle = new ArrayList<>();

        for (Cuenta cuenta : cuentas) {
            Map<String, Object> cuentaInfo = new LinkedHashMap<>();
            cuentaInfo.put("numeroCuenta", cuenta.getNumeroCuenta());
            cuentaInfo.put("tipoCuenta", cuenta.getTipoCuenta());
            cuentaInfo.put("saldoActual", cuenta.getSaldoInicial());

            List<Movimiento> movimientos = movimientoRepository
                    .findByCuentaAndFechaBetween(cuenta, desde, hasta);

            List<Map<String, Object>> detalleMovimientos = new ArrayList<>();
            for (Movimiento mov : movimientos) {
                Map<String, Object> movInfo = new LinkedHashMap<>();
                movInfo.put("fecha", mov.getFecha());
                movInfo.put("tipo", mov.getTipoMovimiento());
                movInfo.put("valor", mov.getValor());
                movInfo.put("saldo", mov.getSaldo());
                detalleMovimientos.add(movInfo);
            }

            cuentaInfo.put("movimientos", detalleMovimientos);
            cuentasDetalle.add(cuentaInfo);
        }

        reporte.put("cliente", cliente.getClienteId());
        reporte.put("rangoFechas", Map.of("desde", desde, "hasta", hasta));
        reporte.put("cuentas", cuentasDetalle);

        return reporte;
    }
}
