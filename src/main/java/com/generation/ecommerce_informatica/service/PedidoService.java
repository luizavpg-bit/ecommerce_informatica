package com.generation.ecommerce_informatica.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.generation.ecommerce_informatica.model.Pedido;
import com.generation.ecommerce_informatica.repository.ClienteRepository;
import com.generation.ecommerce_informatica.repository.PedidoRepository;

@Service
public class PedidoService {

	@Autowired
	private PedidoRepository pedidoRepository;

	@Autowired
	private ClienteRepository clienteRepository;

	public List<Pedido> getAll() {
		return pedidoRepository.findAll();
	}

	public Optional<Pedido> getById(Long id) {
		return pedidoRepository.findById(id);
	}

	public List<Pedido> getByNomeCliente(String nomeCliente) {
		return pedidoRepository.findByClienteNomeContainingIgnoreCase(nomeCliente);
	}

	public Optional<Pedido> cadastrarPedido(Pedido pedido) {

		if (pedido.getCliente() == null || pedido.getCliente().getId() == null
				|| !clienteRepository.existsById(pedido.getCliente().getId())) {
			return Optional.empty();
		}

		pedido.setId(null);
		return Optional.of(pedidoRepository.save(pedido));
	}

	public Optional<Pedido> atualizarPedido(Pedido pedido) {

		if (pedido.getId() == null || !pedidoRepository.existsById(pedido.getId())) {
			return Optional.empty();
		}

		if (pedido.getCliente() == null || pedido.getCliente().getId() == null
				|| !clienteRepository.existsById(pedido.getCliente().getId())) {
			return Optional.empty();
		}

		return Optional.of(pedidoRepository.save(pedido));
	}

	public boolean deletarPedido(Long id) {

		if (!pedidoRepository.existsById(id)) {
			return false;
		}

		pedidoRepository.deleteById(id);
		return true;
	}

}
