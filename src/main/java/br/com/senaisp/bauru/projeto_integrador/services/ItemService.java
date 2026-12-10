package br.com.senaisp.bauru.projeto_integrador.services;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.senaisp.bauru.projeto_integrador.dtos.ItemDtos.Cadastro;
import br.com.senaisp.bauru.projeto_integrador.dtos.ItemDtos.Resposta;
import br.com.senaisp.bauru.projeto_integrador.exceptions.RecursoNaoEncontradoException;
import br.com.senaisp.bauru.projeto_integrador.models.Aluno;
import br.com.senaisp.bauru.projeto_integrador.models.Categoria;
import br.com.senaisp.bauru.projeto_integrador.models.ImagemItem;
import br.com.senaisp.bauru.projeto_integrador.models.Item;
import br.com.senaisp.bauru.projeto_integrador.models.enums.StatusItem;
import br.com.senaisp.bauru.projeto_integrador.repositories.CategoriaRepository;
import br.com.senaisp.bauru.projeto_integrador.repositories.ImagemItemRepository;
import br.com.senaisp.bauru.projeto_integrador.repositories.ItemRepository;

@Service
public class ItemService {

    private final ItemRepository itens;
    private final CategoriaRepository categorias;
    private final ImagemItemRepository imagens;
    private final AlunoService alunos;
    private final ArmazenamentoImagem arquivoImagens;

    public ItemService(ItemRepository itens, CategoriaRepository categorias, ImagemItemRepository imagens,
        AlunoService alunos, ArmazenamentoImagem arquivoImagens) {
        this.itens = itens;
        this.categorias = categorias;
        this.imagens = imagens;
        this.alunos = alunos;
        this.arquivoImagens = arquivoImagens;
    }

    @Transactional(readOnly = true)
    public List<Resposta> catalogo(String busca, Long categoriaId) {
        String termo = busca == null ? "" : busca.strip().toLowerCase(Locale.ROOT);
        if (!termo.isEmpty()) {
            termo = "%" + termo.replace("!", "!!").replace("%", "!%").replace("_", "!_") + "%";
        }
        return respostas(itens.buscarCatalogo(termo, categoriaId, StatusItem.DISPONIVEL));
    }

    @Transactional(readOnly = true)
    public Resposta buscar(Long id) {
        Item item = itens.findById(id)
            .filter(candidato -> candidato.getStatus_item() != StatusItem.REMOVIDO)
            .filter(candidato -> Boolean.TRUE.equals(candidato.getAluno().getAtivo()))
            .orElseThrow(() -> new RecursoNaoEncontradoException("Item não encontrado"));
        return respostas(List.of(item)).getFirst();
    }

    @Transactional(readOnly = true)
    public List<Resposta> meusItens(Long alunoId) {
        alunos.alunoAtivo(alunoId);
        return respostas(itens.findByAluno_IdAndStatusItemNotOrderByDataCadastroDescIdDesc(alunoId, StatusItem.REMOVIDO));
    }

    @Transactional
    public Resposta cadastrar(Long alunoId, Cadastro dados) {
        Aluno aluno = alunos.alunoAtivo(alunoId);
        arquivoImagens.validarReferencia(dados.urlImagem(), alunoId);
        Categoria categoria = categorias.findById(dados.categoriaId())
            .filter(candidata -> Boolean.TRUE.equals(candidata.getAtiva()))
            .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));

        Item item = new Item();
        item.setAluno(aluno);
        item.setCategoria(categoria);
        item.setNome(dados.nome().strip());
        item.setDescricao(dados.descricao().strip());
        item.setEstado_item(dados.estadoItem());
        item.setStatus_item(StatusItem.DISPONIVEL);
        item.setDataCadastro(LocalDate.now());

        Item criado = itens.save(item);
        String url = dados.urlImagem();
        if (url != null && !url.isBlank()) {
            imagens.save(new ImagemItem(criado, url, 0L));
        } else {
            url = null;
        }
        return resposta(criado, url);
    }

    private List<Resposta> respostas(List<Item> selecionados) {
        if (selecionados.isEmpty()) {
            return List.of();
        }

        List<Long> ids = selecionados.stream().map(Item::getId).toList();
        Map<Long, String> primeirasImagens = new HashMap<>();
        for (ImagemItem imagem : imagens.findByItemIdInOrderByOrdemAscIdAsc(ids)) {
            primeirasImagens.putIfAbsent(imagem.getItem().getId(), imagem.getUrlImagem());
        }
        return selecionados.stream().map(item -> resposta(item, primeirasImagens.get(item.getId()))).toList();
    }

    private Resposta resposta(Item item, String urlImagem) {
        return new Resposta(item.getId(), item.getNome(), item.getDescricao(),
            item.getCategoria().getId(), item.getCategoria().getCategoria(),
            item.getAluno().getId(), item.getAluno().getNome(), item.getEstado_item(),
            item.getStatus_item(), item.getDataCadastro(), urlImagem);
    }
}
