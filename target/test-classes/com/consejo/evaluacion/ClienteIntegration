package com.consejo.evaluacion.integracion;

import com.consejo.evaluacion.model.Cliente;
import com.consejo.evaluacion.model.EstadoCliente;
import com.consejo.evaluacion.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ClienteIntegrationTest {

    @Autowired
    private ClienteRepository clienteRepository;

    @Test
    void guardarYRecuperarCliente() {
        // Crear cliente
        Cliente cliente = new Cliente();
        cliente.setClienteId("juan123");
        cliente.setContrasena("securePass");
        cliente.setEstado(EstadoCliente.ACTIVO);

        // Guardar en la base de datos
        Cliente guardado = clienteRepository.save(cliente);

        // Recuperar por ID
        Cliente recuperado = clienteRepository.findById(guardado.getId()).orElse(null);

        // Validaciones
        assertNotNull(recuperado);
        assertEquals("juan123", recuperado.getClienteId());
        assertEquals("securePass", recuperado.getContrasena());
        assertEquals(EstadoCliente.ACTIVO, recuperado.getEstado());
    }
}
