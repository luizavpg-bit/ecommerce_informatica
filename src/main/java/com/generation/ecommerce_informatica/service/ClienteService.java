package com.generation.ecommerce_informatica.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.generation.ecommerce_informatica.model.Cliente;
import com.generation.ecommerce_informatica.repository.ClienteRepository;

@Service
public class ClienteService {

	@Autowired
	private ClienteRepository clienteRepository;

	public List<Cliente> getAll() {
		return clienteRepository.findAll();
	}

	public Optional<Cliente> getById(Long id) {
		return clienteRepository.findById(id);
	}

	public Cliente cadastrarCliente(Cliente cliente) {
		cliente.setId(null);
		return clienteRepository.save(cliente);
	}

	public Optional<Cliente> atualizarCliente(Cliente cliente) {

		if (cliente.getId() == null || !clienteRepository.existsById(cliente.getId())) {
			return Optional.empty();
		}

		return Optional.of(clienteRepository.save(cliente));
	}

	public boolean deletarCliente(Long id) {

		if (!clienteRepository.existsById(id)) {
			return false;
		}

		clienteRepository.deleteById(id);
		return true;
	}

}
