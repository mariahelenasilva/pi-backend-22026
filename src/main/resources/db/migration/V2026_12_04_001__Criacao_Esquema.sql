CREATE TABLE unidade_escolar (
    id BIGINT NOT NULL AUTO_INCREMENT,
    cidade VARCHAR(100) NOT NULL,
    identificador BIGINT NOT NULL,
    nome_unidade VARCHAR(160) NOT NULL,
    ativa BOOLEAN NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE aluno (
    id BIGINT NOT NULL AUTO_INCREMENT,
    idunidade_escolar BIGINT NOT NULL,
    nome VARCHAR(100) NOT NULL,
    usuario VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    senha_hash VARCHAR(255) NOT NULL,
    url_foto VARCHAR(100),
    ativo BOOLEAN NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_aluno_unidade_escolar FOREIGN KEY (idunidade_escolar) REFERENCES unidade_escolar (id)
) ENGINE=InnoDB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE categorias (
    id BIGINT NOT NULL AUTO_INCREMENT,
    categoria VARCHAR(255) NOT NULL,
    descricao VARCHAR(255),
    ativa BOOLEAN NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE item (
    id BIGINT NOT NULL AUTO_INCREMENT,
    categoria_id BIGINT NOT NULL,
    aluno_id BIGINT NOT NULL,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    status_item VARCHAR(50) NOT NULL,
    data_cadastro DATE NOT NULL,
    estado_item VARCHAR(50) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_item_categoria FOREIGN KEY (categoria_id) REFERENCES categorias (id),
    CONSTRAINT fk_item_aluno FOREIGN KEY (aluno_id) REFERENCES aluno (id)
) ENGINE=InnoDB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE matches (
    id BIGINT NOT NULL AUTO_INCREMENT,
    id_item_remetente BIGINT NOT NULL,
    id_item_destinatario BIGINT NOT NULL,
    status_match VARCHAR(50) NOT NULL,
    data_match DATE NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_matches_item_remetente FOREIGN KEY (id_item_remetente) REFERENCES item (id),
    CONSTRAINT fk_matches_item_destinatario FOREIGN KEY (id_item_destinatario) REFERENCES item (id)
) ENGINE=InnoDB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE troca (
    id BIGINT NOT NULL AUTO_INCREMENT,
    idmatch BIGINT NOT NULL,
    data_troca DATE NOT NULL,
    status_troca VARCHAR(50) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_troca_match FOREIGN KEY (idmatch) REFERENCES matches (id)
) ENGINE=InnoDB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE imagem_item (
    id BIGINT NOT NULL AUTO_INCREMENT,
    id_item BIGINT NOT NULL,
    url_imagem VARCHAR(100) NOT NULL,
    ordem BIGINT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_imagem_item_item FOREIGN KEY (id_item) REFERENCES item (id)
) ENGINE=InnoDB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE chat (
    id BIGINT NOT NULL AUTO_INCREMENT,
    idmatch BIGINT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_chat_match FOREIGN KEY (idmatch) REFERENCES matches (id)
) ENGINE=InnoDB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TABLE mensagens (
    id BIGINT NOT NULL AUTO_INCREMENT,
    idchat BIGINT NOT NULL,
    idaluno BIGINT NOT NULL,
    texto VARCHAR(255) NOT NULL,
    data_mensagem DATE NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_mensagens_chat FOREIGN KEY (idchat) REFERENCES chat (id),
    CONSTRAINT fk_mensagens_aluno FOREIGN KEY (idaluno) REFERENCES aluno (id)
) ENGINE=InnoDB DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
