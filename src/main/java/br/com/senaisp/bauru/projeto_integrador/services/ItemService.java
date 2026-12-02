package br.com.senaisp.bauru.projeto_integrador.services;

import org.springframework.stereotype.Service;

import br.com.senaisp.bauru.projeto_integrador.repositories.ItemRepository;

@Service
public class ItemService {

	private final ItemRepository dao;
	public ItemService(ItemRepository dao) {
		this.dao = dao;
	}
}
