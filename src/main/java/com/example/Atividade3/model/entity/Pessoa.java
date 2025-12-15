package com.example.Atividade3.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "pessoa")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "dtype")
public abstract class Pessoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O email é obrigatório")
    private String email;

    @NotBlank
    @Pattern(regexp = "^[0-9]{10,13}$",
            message = "Telefone inválido — deve conter entre 10 e 13 números")
    private String telefone;

    @Column(name = "dtype", insertable = false, updatable = false)
    private String dtype;

    public Pessoa() {}

    public Pessoa(String email, String telefone) {
        this.email = email;
        this.telefone = telefone;
    }

    public Long getId() { return id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getDtype() { return dtype; }

    @Transient
    public String getTipoPessoa() {
        if ("PessoaFisica".equals(this.dtype)) return "FISICA";
        if ("PessoaJuridica".equals(this.dtype)) return "JURIDICA";
        return null;
    }
}
