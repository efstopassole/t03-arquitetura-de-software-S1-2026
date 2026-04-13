package com.fag.lucasmartins.arquitetura_software.controller.mapper;

import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

public class ProdutoDTO {
    private UUID id;
    private String nome;
    private Double preco;
    private Double precoFinal;
    private Integer estoque;
    private String telefone;
    private String dataNascimento;
    private String cpf;

    public ProdutoDTO() {}

    public ProdutoDTO(String nome, Double preco, Integer estoque, String telefone, String dataNascimento, String cpf) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        validarMaioridade();
        validarCpf();
        validarTelefone();
    }

    // Validação de maioridade
    private void validarMaioridade() {
        if (dataNascimento != null) {
            LocalDate nascimento = LocalDate.parse(dataNascimento);
            if (Period.between(nascimento, LocalDate.now()).getYears() < 18) {
                throw new IllegalArgumentException("A pessoa deve ter no mínimo 18 anos.");
            }
        }
    }

    // Validação de CPF
    private void validarCpf() {
        if (cpf != null && cpf.length() != 11) {
            throw new IllegalArgumentException("O CPF deve conter exatamente 11 caracteres.");
        }
    }

    // Validação de telefone
    private void validarTelefone() {
        if (telefone != null && telefone.length() != 11) {
            throw new IllegalArgumentException("O telefone deve possuir 11 caracteres (somente números).");
        }
    }

    // Getters
    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Double getPreco() {
        return preco;
    }

    public Double getPrecoFinal() {
        return precoFinal;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public String getCpf() {
        return cpf;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public void setPrecoFinal(Double precoFinal) {
        this.precoFinal = precoFinal;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
        validarTelefone();
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
        validarMaioridade();
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
        validarCpf();
    }
}

   