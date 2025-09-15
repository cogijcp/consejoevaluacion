package com.consejo.evaluacion.controller;

import com.consejo.evaluacion.model.Cliente;
import com.consejo.evaluacion.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente") // ← nombre del endpoint
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Cliente> listarClientes() {
        return clienteService.listarTodos();
    }

    @GetMapping("/{id}")
    public Cliente obtenerCliente(@PathVariable Long id) {
        return clienteService.obtenerPorId(id).orElse(null);
    }

    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        return clienteService.guardar(cliente);
    }

    @PutMapping("/{id}")
    public Cliente actualizarCliente(@PathVariable Long id, @RequestBody Cliente clienteActualizado) {
        return clienteService.obtenerPorId(id).map(cliente -> {
            cliente.setClienteId(clienteActualizado.getClienteId());
            cliente.setContrasena(clienteActualizado.getContrasena());
            cliente.setEstado(clienteActualizado.getEstado());
            return clienteService.guardar(cliente);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void eliminarCliente(@PathVariable Long id) {
        clienteService.eliminar(id);
    }
}
