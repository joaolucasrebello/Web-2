package com.furb.web_2.Repository;

import com.furb.web_2.Entidades.Cliente;
import com.furb.web_2.Entidades.Comanda;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ComandaDao extends JpaRepository<Comanda, Long> {
    Optional<Comanda> findByCliente(Cliente cliente);
}
