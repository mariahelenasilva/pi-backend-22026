# Projeto Integrador

Backend Java com Spring Boot e MySQL. Para rodar no Windows, use o JDK 21, o MySQL 8.4 e o PowerShell na pasta que contém o arquivo `mvnw.cmd`.

## Banco local

Se o banco ainda não existir, use o comando abaixo no MySQL.

```sql
CREATE DATABASE projeto_integrador CHARACTER SET utf8mb4;
```

Na primeira execução, aponte para um banco vazio. O Flyway cria as nove tabelas e o Hibernate valida o esquema. Use um usuário MySQL com permissão para executar as migrações e acessar as tabelas desse banco.

## Iniciar o backend

No PowerShell, defina as credenciais e inicie a aplicação.

```powershell
$env:DB_URL = 'jdbc:mysql://127.0.0.1:3306/projeto_integrador'
$env:DB_USER = 'seu_usuario_mysql'
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new('', (Read-Host 'Senha do MySQL' -AsSecureString)).Password
$env:JWT_ISSUER = 'projeto_integrador'
$env:JWT_SECRET = [System.Net.NetworkCredential]::new('', (Read-Host 'Segredo JWT (pelo menos 32 bytes)' -AsSecureString)).Password
$env:SPRING_PROFILES_ACTIVE = 'dev'
.\mvnw.cmd spring-boot:run
```

A API roda em `http://localhost:8080`. No perfil `dev`, as operações em `/categorias` exigem um JWT existente, assinado com HS256 e com o emissor e o segredo configurados acima. A rota `/auth/login` ainda não foi implementada.

Com as mesmas variáveis no PowerShell, execute `.\mvnw.cmd test` para rodar os testes.
