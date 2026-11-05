package com.generation.ecommerce_informatica.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.generation.ecommerce_informatica.model.Cliente;
import com.generation.ecommerce_informatica.model.Pedido;
import com.generation.ecommerce_informatica.security.JwtService;
import com.generation.ecommerce_informatica.security.UserDetailsServiceImpl;
import com.generation.ecommerce_informatica.service.PedidoService;

@WebMvcTest(PedidoController.class)
@AutoConfigureMockMvc(addFilters = false)
public class PedidoControllerTest {

	private static final String PEDIDO_JSON =
			"{\"id\":1,\"produto\":\"Notebook Gamer\","
					+ "\"descricao\":\"Notebook com placa de video dedicada\","
					+ "\"valor\":4599.90,\"data\":\"2026-11-05\",\"cliente\":{\"id\":1}}";

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private PedidoService pedidoService;

	@MockBean
	private JwtService jwtService;

	@MockBean
	private UserDetailsServiceImpl userDetailsService;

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

	@Test
	void deveRetornar404QuandoPedidoNaoExistir() throws Exception {

		when(pedidoService.getById(99L)).thenReturn(Optional.empty());

		mockMvc.perform(get("/pedidos/99"))
				.andExpect(status().isNotFound());
	}

	@Test
	void deveRetornar201QuandoCadastrarPedidoValido() throws Exception {

		when(pedidoService.cadastrarPedido(any(Pedido.class))).thenReturn(Optional.of(new Pedido()));

		mockMvc.perform(post("/pedidos")
						.contentType(MediaType.APPLICATION_JSON)
						.content(PEDIDO_JSON))
				.andExpect(status().isCreated());
	}

	@Test
	void deveRetornar400QuandoNaoForPossivelCadastrarPedido() throws Exception {

		when(pedidoService.cadastrarPedido(any(Pedido.class))).thenReturn(Optional.empty());

		mockMvc.perform(post("/pedidos")
						.contentType(MediaType.APPLICATION_JSON)
						.content(PEDIDO_JSON))
				.andExpect(status().isBadRequest());
	}

	@Test
	void deveRetornar200QuandoAtualizarPedidoExistente() throws Exception {

		when(pedidoService.atualizarPedido(any(Pedido.class))).thenReturn(Optional.of(new Pedido()));

		mockMvc.perform(put("/pedidos")
						.contentType(MediaType.APPLICATION_JSON)
						.content(PEDIDO_JSON))
				.andExpect(status().isOk());
	}

	@Test
	void deveRetornar404QuandoAtualizarPedidoInexistente() throws Exception {

		when(pedidoService.atualizarPedido(any(Pedido.class))).thenReturn(Optional.empty());

		mockMvc.perform(put("/pedidos")
						.contentType(MediaType.APPLICATION_JSON)
						.content(PEDIDO_JSON))
				.andExpect(status().isNotFound());
	}

	@Test
	void deveRetornar204QuandoDeletarPedidoExistente() throws Exception {

		when(pedidoService.deletarPedido(1L)).thenReturn(true);

		mockMvc.perform(delete("/pedidos/1"))
				.andExpect(status().isNoContent());
	}

	@Test
	void deveRetornar404QuandoDeletarPedidoInexistente() throws Exception {

		when(pedidoService.deletarPedido(99L)).thenReturn(false);

		mockMvc.perform(delete("/pedidos/99"))
				.andExpect(status().isNotFound());
	}

}