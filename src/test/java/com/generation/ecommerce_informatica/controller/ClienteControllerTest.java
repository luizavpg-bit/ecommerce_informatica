package com.generation.ecommerce_informatica.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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
import com.generation.ecommerce_informatica.security.JwtService;
import com.generation.ecommerce_informatica.security.UserDetailsServiceImpl;
import com.generation.ecommerce_informatica.service.ClienteService;

@WebMvcTest(ClienteController.class)
@AutoConfigureMockMvc(addFilters = false)
public class ClienteControllerTest {

	private static final String CLIENTE_JSON =
			"{\"id\":1,\"nome\":\"Maria Souza\",\"email\":\"maria.souza@email.com.br\"}";

	private static final String CLIENTE_EMAIL_INVALIDO_JSON =
			"{\"nome\":\"Maria Souza\",\"email\":\"email-invalido\"}";

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private ClienteService clienteService;

	@MockBean
	private JwtService jwtService;

	@MockBean
	private UserDetailsServiceImpl userDetailsService;

	@Test
	void deveRetornar200QuandoListarTodosOsClientes() throws Exception {

		Cliente cliente = new Cliente();
		cliente.setId(1L);
		cliente.setNome("Maria Souza");
		cliente.setEmail("maria.souza@email.com.br");

		when(clienteService.getAll()).thenReturn(List.of(cliente));

		mockMvc.perform(get("/clientes"))
				.andExpect(status().isOk());
	}

	@Test
	void deveRetornar404QuandoClienteNaoExistir() throws Exception {

		when(clienteService.getById(99L)).thenReturn(Optional.empty());

		mockMvc.perform(get("/clientes/99"))
				.andExpect(status().isNotFound());
	}

	@Test
	void deveRetornar201QuandoCadastrarClienteValido() throws Exception {

		when(clienteService.cadastrarCliente(any(Cliente.class))).thenReturn(new Cliente());

		mockMvc.perform(post("/clientes")
						.contentType(MediaType.APPLICATION_JSON)
						.content(CLIENTE_JSON))
				.andExpect(status().isCreated());
	}

	@Test
	void deveRetornar400QuandoEmailDoClienteForInvalido() throws Exception {

		mockMvc.perform(post("/clientes")
						.contentType(MediaType.APPLICATION_JSON)
						.content(CLIENTE_EMAIL_INVALIDO_JSON))
				.andExpect(status().isBadRequest());

		verify(clienteService, never()).cadastrarCliente(any(Cliente.class));
	}

	@Test
	void deveRetornar200QuandoAtualizarClienteExistente() throws Exception {

		when(clienteService.atualizarCliente(any(Cliente.class))).thenReturn(Optional.of(new Cliente()));

		mockMvc.perform(put("/clientes")
						.contentType(MediaType.APPLICATION_JSON)
						.content(CLIENTE_JSON))
				.andExpect(status().isOk());
	}

	@Test
	void deveRetornar404QuandoAtualizarClienteInexistente() throws Exception {

		when(clienteService.atualizarCliente(any(Cliente.class))).thenReturn(Optional.empty());

		mockMvc.perform(put("/clientes")
						.contentType(MediaType.APPLICATION_JSON)
						.content(CLIENTE_JSON))
				.andExpect(status().isNotFound());
	}

	@Test
	void deveRetornar204QuandoDeletarClienteExistente() throws Exception {

		when(clienteService.deletarCliente(1L)).thenReturn(true);

		mockMvc.perform(delete("/clientes/1"))
				.andExpect(status().isNoContent());
	}

	@Test
	void deveRetornar404QuandoDeletarClienteInexistente() throws Exception {

		when(clienteService.deletarCliente(99L)).thenReturn(false);

		mockMvc.perform(delete("/clientes/99"))
				.andExpect(status().isNotFound());
	}

}