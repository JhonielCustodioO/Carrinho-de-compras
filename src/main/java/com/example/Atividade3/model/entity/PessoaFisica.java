package com.example.Atividade3.model.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@DiscriminatorValue("PessoaFisica")
public class PessoaFisica extends Pessoa {

    @NotBlank
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres")
    private String nome;

    @NotBlank
    @Pattern(regexp = "^(\\d{11}|\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2})$", message = "CPF inválido — digite 11 números")
    private String cpf;

    public PessoaFisica() {}

    public PessoaFisica(String nome, String email, String telefone, String cpf) {
        super(email, telefone);
        this.nome = nome;
        setCpf(cpf);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) {
        if (cpf != null) {
            cpf = cpf.replaceAll("\\D", "");
            if (cpf.length() == 11) {
                this.cpf = cpf.replaceFirst("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
            } else {
                this.cpf = cpf;
            }
        }
    }
}
