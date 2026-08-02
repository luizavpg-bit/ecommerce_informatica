package com.generation.ecommerce_informatica.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.generation.ecommerce_informatica.model.Cliente;
import com.generation.ecommerce_informatica.model.Pedido;

@DataJpaTest
public class PedidoRepositoryTest {

	@Autowired
	private PedidoRepository pedidoRepository;

	@Autowired
	private ClienteRepository clienteRepository;

	@BeforeEach
	void configurarBanco() {

		Cliente cliente = new Cliente();
		cliente.setNome("Maria Souza");
		cliente.setEmail("maria.souza@email.com.br");
		clienteRepository.save(cliente);

		Pedido pedido = new Pedido();
		pedido.setProduto("Notebook Gamer");
		pedido.setDescricao("Notebook com placa de vídeo dedicada");
		pedido.setValor(new BigDecimal("4599.90"));
		pedido.setData(LocalDate.now());
		pedido.setCliente(cliente);
		pedidoRepository.save(pedido);
	}

	@Test
	void deveEncontrarPedidosPeloNomeDoCliente() {

		List<Pedido> resposta = pedidoRepository.findByClienteNomeContainingIgnoreCase("maria");

		assertFalse(resposta.isEmpty());
		assertEquals("Maria Souza", resposta.get(0).getCliente().getNome());
	}

	@Test
	void naoDeveEncontrarPedidosParaClienteInexistente() {

		List<Pedido> resposta = pedidoRepository.findByClienteNomeContainingIgnoreCase("Joao");

		assertTrue(resposta.isEmpty());
	}

}
