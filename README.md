# TrocaJá

API Java com Spring Boot, MySQL 8.4 e Flyway. No Windows, use o JDK 21 e abra o PowerShell na pasta que contém o arquivo `mvnw.cmd`.

## Banco e API

Se o banco ainda não existir, crie-o no MySQL.

```sql
CREATE DATABASE projeto_integrador CHARACTER SET utf8mb4;
```

Use uma conta MySQL com permissão para aplicar as migrações e acessar as tabelas. O Flyway cria as nove tabelas em um banco novo e cadastra a unidade 7.91 Bauru e as categorias do protótipo. Em um banco já migrado, aplica as migrações pendentes.

```powershell
$env:DB_URL = 'jdbc:mysql://127.0.0.1:3306/projeto_integrador'
$env:DB_USER = 'seu_usuario_mysql'
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new('', (Read-Host 'Senha do MySQL' -AsSecureString)).Password
$env:JWT_SECRET = [System.Net.NetworkCredential]::new('', (Read-Host 'Segredo JWT (pelo menos 32 bytes)' -AsSecureString)).Password
.\mvnw.cmd spring-boot:run
```

A API usa `http://localhost:8080`. O emissor JWT padrão é `projeto_integrador` e pode ser alterado com `JWT_ISSUER`. A origem Angular padrão é `http://localhost:4200`. Para aceitar outras origens, defina `CORS_ALLOWED_ORIGINS` com URLs separadas por vírgula. Por exemplo, `$env:CORS_ALLOWED_ORIGINS = 'http://localhost:4200,https://frontend.exemplo.com'`.

## Rotas

| Acesso | Rota | Uso |
| --- | --- | --- |
| Público | `POST /alunos` | Cadastrar aluno com `nome`, `usuario`, `email`, `senha`, `unidadeId` e `urlFoto` opcional |
| Público | `POST /auth/login` | Entrar com `email` e `senha`. Retorna `token`, `tipo` e `expiraEmSegundos` |
| Público | `GET /unidades-escolares` | Listar unidades ativas para o cadastro |
| Público | `GET /categorias`, `GET /categorias/{id}` | Consultar categorias |
| Público | `GET /itens`, `GET /itens/{id}` | Consultar anúncios. A lista aceita `busca` e `categoriaId` |
| Aluno | `GET /alunos/me`, `PATCH /alunos/me` | Consultar o próprio perfil ou editar `nome` e `urlFoto` |
| Aluno | `GET /itens/me`, `POST /itens` | Listar os próprios itens ou anunciar com `nome`, `descricao`, `categoriaId`, `estadoItem` e `urlImagem` opcional |
| Aluno | `GET /trocas`, `POST /trocas`, `PATCH /trocas/{id}/status` | Consultar, propor e responder às próprias trocas |
| Participante da troca | `GET /chats/{chatId}/mensagens`, `POST /chats/{chatId}/mensagens` | Ler e enviar mensagens |
| Administrador | `POST /categorias`, `PUT /categorias/{id}`, `DELETE /categorias/{id}` | Gerenciar categorias |

Nas rotas protegidas, envie o cabeçalho `Authorization: Bearer <token>`. O login de alunos emite tokens com função `ALUNO`. As operações administrativas exigem um JWT com a função `ADMIN`.

## Frontend e testes

O Angular fica em um repositório separado. Na pasta do frontend, execute `npm ci` e `npm start`. Configure sua URL de API para o backend quando usar outro endereço.

Com as mesmas variáveis de ambiente do backend, use `.\mvnw.cmd test` para rodar os testes.
