package com.generation.ecommerce_informatica.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.generation.ecommerce_informatica.model.Cliente;
import com.generation.ecommerce_informatica.service.ClienteService;

@WebMvcTest(ClienteController.class)
@AutoConfigureMockMvc(addFilters = false)
public class ClienteControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private ClienteService clienteService;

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

}
