package com.generation.ecommerce_informatica.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.ecommerce_informatica.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
