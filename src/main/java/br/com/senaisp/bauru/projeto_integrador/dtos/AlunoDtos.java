package br.com.senaisp.bauru.projeto_integrador.dtos;

import br.com.senaisp.bauru.projeto_integrador.services.ArmazenamentoImagem;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public final class AlunoDtos {

    private AlunoDtos() {
    }

    public record Cadastro(
        @NotBlank @Size(max = 100) String nome,
        @NotBlank @Size(max = 100) String usuario,
        @NotBlank @Email @Size(max = 100) String email,
        @NotBlank @Size(min = 8, max = 72) String senha,
        @NotNull @Positive Long unidadeId,
        @Size(max = 100) @Pattern(regexp = "(?i)(https?://\\S+)?") String urlFoto
    ) {
    }

    public record Atualizacao(
        @Size(max = 100) @Pattern(regexp = "(?s).*\\S.*") String nome,
        @Size(max = 100) @Pattern(regexp = ArmazenamentoImagem.REFERENCIA) String urlFoto
    ) {
    }

    public record Resposta(
        Long id,
        String nome,
        String usuario,
        String email,
        Long unidadeId,
        String nomeUnidade,
        String urlFoto
    ) {
    }
}
