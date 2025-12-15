package com.example.Atividade3.model.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "venda")
public class Venda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate data;

    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemVenda> itens = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Pessoa cliente;

    public Venda() {}

    public Venda(LocalDate data, Pessoa cliente) {
        this.data = data;
        this.cliente = cliente;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public List<ItemVenda> getItens() {
        return itens;
    }

    public void addItem(ItemVenda item) {
        itens.add(item);
        item.setVenda(this);
    }

    public Pessoa getCliente() {
        return cliente;
    }

    public void setCliente(Pessoa cliente) {
        this.cliente = cliente;
    }
    public void setItens(List<ItemVenda> itens) {
        this.itens = itens;
    }


    public double getTotal() {
        return itens.stream()
                .mapToDouble(item -> {
                    Double v = item.getValorUnitario();
                    if (v == null) v = 0.0; // evita erro
                    return v * item.getQuantidade();
                })
                .sum();
    }


}
