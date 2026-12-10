package br.com.senaisp.bauru.projeto_integrador.dtos;

import java.time.LocalDate;

import br.com.senaisp.bauru.projeto_integrador.models.enums.EstadoItem;
import br.com.senaisp.bauru.projeto_integrador.models.enums.StatusItem;
import br.com.senaisp.bauru.projeto_integrador.services.ArmazenamentoImagem;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public final class ItemDtos {

    private ItemDtos() {
    }

    public record Cadastro(
        @NotBlank @Size(max = 100) String nome,
        @NotBlank @Size(max = 255) String descricao,
        @NotNull @Positive Long categoriaId,
        @NotNull EstadoItem estadoItem,
        @Size(max = 100) @Pattern(regexp = ArmazenamentoImagem.REFERENCIA) String urlImagem
    ) {
    }

    public record Resposta(
        Long id,
        String nome,
        String descricao,
        Long categoriaId,
        String categoria,
        Long alunoId,
        String alunoNome,
        EstadoItem estadoItem,
        StatusItem statusItem,
        LocalDate dataCadastro,
        String urlImagem
    ) {
    }
}
