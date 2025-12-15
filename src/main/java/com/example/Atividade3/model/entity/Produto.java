package com.example.Atividade3.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 3, max = 100)
    private String descricao;


    @NotBlank
    @Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9+.-]*://.*$", message = "A URL da imagem deve ser válida.")
    private String imagem;

    @NotNull
    @Positive
    private Double valor;

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL)
    private Set<ItemVenda> itensVenda = new HashSet<>();

    public Produto() {}

    public Produto(String descricao, Double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Set<ItemVenda> getItensVenda() {
        return itensVenda;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }
}
