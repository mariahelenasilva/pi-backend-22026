package br.com.senaisp.bauru.projeto_integrador.services;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.senaisp.bauru.projeto_integrador.models.Categoria;
import br.com.senaisp.bauru.projeto_integrador.repositories.CategoriaRepository;

@Service
public class CategoriaService {
    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public List<Categoria> listar() {
        return repository.findAll();
    }

    public Categoria salvar(Categoria categoria) {
        return repository.save(categoria);
    }
    
    public Categoria buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    public Categoria atualizar(Long id, Categoria categoria) {
        Categoria categoriaBanco = repository.findById(id).orElse(null);
        if (categoriaBanco == null) {
            return null;
        }
        categoriaBanco.setDescricao(categoria.getDescricao());
        categoriaBanco.setCategoria(categoria.getCategoria());
        categoriaBanco.setAtiva(categoria.getAtiva());
        return repository.save(categoriaBanco);
    }

    public boolean excluir(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}
