package com.tubanco.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tubanco.entidades.Cuenta;

public interface CuentaRepository extends JpaRepository<Cuenta, Long> {
    boolean existsByNumeroCuenta(String numeroCuenta);
	
	List<Cuenta> findByCliente(Cliente cliente);
}
