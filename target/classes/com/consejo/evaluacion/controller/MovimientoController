package com.consejo.evaluacion.controller;

import com.consejo.evaluacion.model.Movimiento;
import com.consejo.evaluacion.services.MovimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movimiento")
public class MovimientoController {

    @Autowired
    private MovimientoService movimientoService;

    @GetMapping
    public List<Movimiento> listarMovimientos() {
        return movimientoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Movimiento obtenerMovimiento(@PathVariable Long id) {
        return movimientoService.obtenerPorId(id).orElse(null);
    }

    @PostMapping
    public Movimiento crearMovimiento(@RequestBody Movimiento movimiento) {
        return movimientoService.registrarMovimiento(movimiento);
    }

    @PutMapping("/{id}")
    public Movimiento actualizarMovimiento(@PathVariable Long id, @RequestBody Movimiento movimientoActualizado) {
        return movimientoService.actualizarMovimiento(id, movimientoActualizado);
    }

    @DeleteMapping("/{id}")
    public void eliminarMovimiento(@PathVariable Long id) {
        movimientoService.eliminar(id);
    }
}

