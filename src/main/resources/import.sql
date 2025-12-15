
INSERT INTO pessoa (id, email, telefone, nome, cpf, razao_social, cnpj, dtype) VALUES (1, 'joao@email.com', '9999999977', 'João Silva', '12345678900', '', '', 'PessoaFisica');

INSERT INTO pessoa (id, email, telefone, nome, cpf, razao_social, cnpj, dtype) VALUES (2, 'maria@email.com', '9888888877', 'Maria Oliveira', '98765432100', '', '', 'PessoaFisica');

INSERT INTO pessoa (id, email, telefone, nome, cpf, razao_social, cnpj, dtype) VALUES (3, 'empresa@email.com', '3777777777', '', '', 'Empresa X LTDA', '12345678000199', 'PessoaJuridica');

INSERT INTO produto (id, descricao, valor, imagem) VALUES (1, 'leite', 5.50, 'leite.jpg'),(2, 'coxinha', 2.00, 'coxinha.jpg'),(3, 'bolo', 8.00, 'bolo.jpg');


INSERT INTO venda (id, data, cliente_id) VALUES (1, DATE '2025-10-09', 1),(2, DATE '2025-10-08', 2),(3, DATE '2025-10-07', 3);

INSERT INTO itemvenda (id, venda_id, produto_id, quantidade, valor_unitario) VALUES(1, 1, 1, 2, 5.50), (2, 1, 3, 1, 8.00),(3, 2, 2, 5, 2.00), (4, 3, 3, 2, 8.00);