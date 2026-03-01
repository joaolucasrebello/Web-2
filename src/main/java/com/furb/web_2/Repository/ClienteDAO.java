package com.furb.web_2.Repository;

import com.furb.web_2.Entidades.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteDAO extends JpaRepository<Cliente, Long> {
}
