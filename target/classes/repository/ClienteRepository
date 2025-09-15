package com.tubanco.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tubanco.entidades.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByClienteId(String clienteId);
}
