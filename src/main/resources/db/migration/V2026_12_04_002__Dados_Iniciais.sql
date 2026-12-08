INSERT INTO unidade_escolar (cidade, identificador, nome_unidade, ativa)
SELECT 'Bauru', 791, '7.91 Bauru', TRUE
WHERE NOT EXISTS (SELECT 1 FROM unidade_escolar WHERE identificador = 791);

INSERT INTO categorias (categoria, descricao, ativa)
SELECT nova.categoria, NULL, TRUE
FROM (
    SELECT 'Livros' AS categoria
    UNION ALL SELECT 'Eletrônicos'
    UNION ALL SELECT 'Material Escolar'
    UNION ALL SELECT 'Roupas'
    UNION ALL SELECT 'Esportes'
    UNION ALL SELECT 'Outros'
) AS nova
WHERE NOT EXISTS (
    SELECT 1 FROM categorias existente WHERE existente.categoria = nova.categoria
);
