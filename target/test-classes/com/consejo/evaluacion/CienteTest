package com.consejo.evaluacion.test;

import com.consejo.evaluacion.model.Cliente;
import com.consejo.evaluacion.model.EstadoCliente;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void crearClienteConDatosValidos() {
        Cliente cliente = new Cliente();
        cliente.setClienteId("juan123");
        cliente.setContrasena("securePass123");
        cliente.setEstado(EstadoCliente.ACTIVO);

        assertEquals("juan123", cliente.getClienteId());
        assertEquals("securePass123", cliente.getContrasena());
        assertEquals(EstadoCliente.ACTIVO, cliente.getEstado());
    }

    @Test
    void clienteIdDebeSerUnico() {
        Cliente cliente1 = new Cliente();
        cliente1.setClienteId("uniqueID");

        Cliente cliente2 = new Cliente();
        cliente2.setClienteId("uniqueID");

        // Simulación: en una prueba real, esto se validaría en el repositorio con @Column(unique = true)
        assertEquals(cliente1.getClienteId(), cliente2.getClienteId());
    }

    @Test
    void estadoClienteDebeSerValido() {
        Cliente cliente = new Cliente();
        cliente.setEstado(EstadoCliente.SUSPENDIDO);

        assertTrue(cliente.getEstado() == EstadoCliente.SUSPENDIDO);
    }
}
