package br.com.senaisp.bauru.projeto_integrador.services;

import java.io.IOException;
import java.net.URI;
import java.time.Duration;
import java.util.UUID;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import jakarta.annotation.PreDestroy;
import software.amazon.awssdk.core.exception.SdkException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.S3Exception;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

@Service
public class ArmazenamentoImagem {
    public static final String CAMINHO = "/api/imagens/";
    public static final String ARQUIVO = "[1-9][0-9]{0,18}-[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}\\.(jpg|png|webp)";
    public static final String REFERENCIA = "(?i)(https?://\\S+|" + CAMINHO + ARQUIVO + ")?";
    private static final Pattern FORMATO = Pattern.compile(ARQUIVO);
    private static final long LIMITE = 10L * 1024 * 1024;
    private final String bucket;
    private final S3Client s3;
    private final S3Presigner assinador;

    public ArmazenamentoImagem(@Value("${app.imagens.bucket}") String bucket,
        @Value("${app.imagens.regiao}") String regiao) {
        this.bucket = bucket;
        Region region = Region.of(regiao);
        s3 = bucket.isBlank() ? null : S3Client.builder()
            .region(region)
            .overrideConfiguration(config -> config.apiCallTimeout(Duration.ofSeconds(12)))
            .build();
        assinador = s3 == null ? null : S3Presigner.builder().region(region).build();
    }

    public String enviar(long alunoId, MultipartFile foto) throws IOException {
        verificarConfiguracao();
        if (foto.isEmpty() || foto.getSize() > LIMITE) {
            throw erro(HttpStatus.BAD_REQUEST, "Escolha uma imagem de até 10 MB.");
        }
        try (var entrada = new java.io.BufferedInputStream(foto.getInputStream())) {
            entrada.mark(12);
            byte[] cabecalho = entrada.readNBytes(12);
            entrada.reset();
            String extensao = extensao(cabecalho);
            if (extensao == null) {
                throw erro(HttpStatus.BAD_REQUEST, "Escolha uma imagem JPEG, PNG ou WebP.");
            }
            String arquivo = alunoId + "-" + UUID.randomUUID() + "." + extensao;
            String tipo = extensao.equals("jpg") ? "image/jpeg" : "image/" + extensao;
            s3.putObject(req -> req.bucket(bucket).key("uploads/" + arquivo).contentType(tipo),
                RequestBody.fromInputStream(entrada, foto.getSize()));
            return arquivo;
        } catch (SdkException ex) {
            throw indisponivel(ex);
        }
    }

    public boolean pronta(String arquivo, long alunoId) {
        validarDono(arquivo, alunoId);
        verificarConfiguracao();
        try {
            s3.headObject(req -> req.bucket(bucket).key(chave(arquivo)));
            return true;
        } catch (S3Exception ex) {
            if (ex.statusCode() == 404) return false;
            throw indisponivel(ex);
        } catch (SdkException ex) {
            throw indisponivel(ex);
        }
    }

    public void validarReferencia(String url, long alunoId) {
        if (url != null && url.startsWith("/")) {
            if (!url.startsWith(CAMINHO) || !pronta(url.substring(CAMINHO.length()), alunoId)) {
                throw erro(HttpStatus.BAD_REQUEST, "A foto ainda não está pronta.");
            }
        }
    }

    public URI endereco(String arquivo) {
        validarNome(arquivo);
        verificarConfiguracao();
        try {
            return URI.create(assinador.presignGetObject(req -> req.signatureDuration(Duration.ofMinutes(5))
                .getObjectRequest(obj -> obj.bucket(bucket).key(chave(arquivo)))).url().toString());
        } catch (SdkException ex) {
            throw indisponivel(ex);
        }
    }

    @PreDestroy
    void fechar() {
        if (s3 != null) s3.close();
        if (assinador != null) assinador.close();
    }

    private void verificarConfiguracao() {
        if (s3 == null) throw erro(HttpStatus.SERVICE_UNAVAILABLE, "O envio de fotos ainda não está disponível.");
    }

    private static void validarDono(String arquivo, long alunoId) {
        validarNome(arquivo);
        if (!arquivo.startsWith(alunoId + "-")) throw erro(HttpStatus.NOT_FOUND, "Foto não encontrada.");
    }

    private static void validarNome(String arquivo) {
        if (!FORMATO.matcher(arquivo).matches()) throw erro(HttpStatus.NOT_FOUND, "Foto não encontrada.");
    }

    private static String chave(String arquivo) {
        return "processadas/" + arquivo + ".jpg";
    }

    private static String extensao(byte[] bytes) {
        if (bytes.length < 12) return null;
        if (bytes[0] == (byte) 0xff && bytes[1] == (byte) 0xd8 && bytes[2] == (byte) 0xff) return "jpg";
        if (bytes[0] == (byte) 0x89 && bytes[1] == 'P' && bytes[2] == 'N' && bytes[3] == 'G'
            && bytes[4] == 13 && bytes[5] == 10 && bytes[6] == 26 && bytes[7] == 10) return "png";
        if (bytes[0] == 'R' && bytes[1] == 'I' && bytes[2] == 'F' && bytes[3] == 'F'
            && bytes[8] == 'W' && bytes[9] == 'E' && bytes[10] == 'B' && bytes[11] == 'P') return "webp";
        return null;
    }

    private static ResponseStatusException erro(HttpStatus status, String mensagem) {
        return new ResponseStatusException(status, mensagem);
    }

    private static ResponseStatusException indisponivel(SdkException causa) {
        return new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "O armazenamento de fotos está indisponível.", causa);
    }
}
