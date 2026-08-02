package com.generation.ecommerce_informatica.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.ecommerce_informatica.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

	List<Pedido> findByClienteNomeContainingIgnoreCase(String nomeCliente);

}
