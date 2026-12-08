package br.com.senaisp.bauru.projeto_integrador.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.senaisp.bauru.projeto_integrador.dtos.UnidadeEscolarResposta;
import br.com.senaisp.bauru.projeto_integrador.exceptions.RecursoNaoEncontradoException;
import br.com.senaisp.bauru.projeto_integrador.models.UnidadeEscolar;
import br.com.senaisp.bauru.projeto_integrador.repositories.UnidadeEscolarRepository;

@Service
public class UnidadeEscolarService {

    private final UnidadeEscolarRepository unidades;

    public UnidadeEscolarService(UnidadeEscolarRepository unidades) {
        this.unidades = unidades;
    }

    @Transactional(readOnly = true)
    public List<UnidadeEscolarResposta> listar() {
        return unidades.findAllByAtivaTrueOrderByNomeUnidadeAsc().stream()
            .map(unidade -> new UnidadeEscolarResposta(unidade.getId(), unidade.getNomeUnidade(), unidade.getCidade()))
            .toList();
    }

    public UnidadeEscolar buscarAtiva(Long id) {
        return unidades.findByIdAndAtivaTrue(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Unidade escolar não encontrada"));
    }
}
