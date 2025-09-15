package com.consejo.evaluacion.controller;

import com.consejo.evaluacion.model.Cuenta;
import com.consejo.evaluacion.servicices.CuentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuenta")
public class CuentaController {

    @Autowired
    private CuentaService cuentaService;

    @GetMapping
    public List<Cuenta> listarCuentas() {
        return cuentaService.listarTodas();
    }

    @GetMapping("/{id}")
    public Cuenta obtenerCuenta(@PathVariable Long id) {
        return cuentaService.obtenerPorId(id).orElse(null);
    }

    @PostMapping
    public Cuenta crearCuenta(@RequestBody Cuenta cuenta) {
        return cuentaService.guardar(cuenta);
    }

    @PutMapping("/{id}")
    public Cuenta actualizarCuenta(@PathVariable Long id, @RequestBody Cuenta cuentaActualizada) {
        return cuentaService.obtenerPorId(id).map(cuenta -> {
            cuenta.setNumeroCuenta(cuentaActualizada.getNumeroCuenta());
            cuenta.setTipoCuenta(cuentaActualizada.getTipoCuenta());
            cuenta.setSaldoInicial(cuentaActualizada.getSaldoInicial());
            cuenta.setEstado(cuentaActualizada.getEstado());
            cuenta.setCliente(cuentaActualizada.getCliente());
            return cuentaService.guardar(cuenta);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminarCuenta(@PathVariable Long id) {
        cuentaService.eliminar(id);
    }
}
