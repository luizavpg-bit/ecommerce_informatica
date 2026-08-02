package com.generation.ecommerce_informatica.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.generation.ecommerce_informatica.model.Cliente;
import com.generation.ecommerce_informatica.model.Pedido;
import com.generation.ecommerce_informatica.service.PedidoService;

@WebMvcTest(PedidoController.class)
@AutoConfigureMockMvc(addFilters = false)
public class PedidoControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private PedidoService pedidoService;

	@Test
	void deveRetornar200QuandoListarTodosOsPedidos() throws Exception {

		Cliente cliente = new Cliente();
		cliente.setId(1L);
		cliente.setNome("Maria Souza");
		cliente.setEmail("maria.souza@email.com.br");

		Pedido pedido = new Pedido();
		pedido.setId(1L);
		pedido.setProduto("Notebook Gamer");
		pedido.setDescricao("Notebook com placa de vídeo dedicada");
		pedido.setValor(new BigDecimal("4599.90"));
		pedido.setData(LocalDate.now());
		pedido.setCliente(cliente);

		when(pedidoService.getAll()).thenReturn(List.of(pedido));

		mockMvc.perform(get("/pedidos"))
				.andExpect(status().isOk());
	}

	@Test
	void deveRetornar200NaPesquisaPersonalizadaPorNomeDoCliente() throws Exception {

		when(pedidoService.getByNomeCliente("Maria")).thenReturn(List.of());

		mockMvc.perform(get("/pedidos/pesquisa").param("cliente", "Maria"))
				.andExpect(status().isOk());
	}

}
