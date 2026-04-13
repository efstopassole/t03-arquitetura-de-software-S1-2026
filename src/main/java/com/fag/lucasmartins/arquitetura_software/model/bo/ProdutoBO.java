package com.fag.lucasmartins.arquitetura_software.model.bo;

import java.time.LocalDate;
import java.time.Period;

public class ProdutoBO {
    private String nome;
    private Double preco;
    private Integer estoque;
    private Double precoFinal;
    private LocalDate dataNascimento;
    private String cpf;
    private String telefone;

    public ProdutoBO(String nome, Double preco, Integer estoque, LocalDate dataNascimento, String cpf, String telefone) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = (estoque == null) ? 0 : estoque;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        this.telefone = telefone;
        validarRegrasNegocio();
        calcularPrecoFinal();
    }

    private void validarRegrasNegocio() {
        if (nome != null && nome.toLowerCase().contains("premium") && preco < 100.0) {
            throw new RuntimeException("Produtos Premium não podem custar menos de R$ 100,00.");
        }
        if (dataNascimento != null && Period.between(dataNascimento, LocalDate.now()).getYears() < 18) {
            throw new RuntimeException("A pessoa deve ter no mínimo 18 anos.");
        }
        if (cpf != null && cpf.length() != 11) {
            throw new RuntimeException("O CPF deve conter exatamente 11 caracteres.");
        }
    }

    private void calcularPrecoFinal() {
        if (estoque >= 50) {
            this.precoFinal = preco * 0.90; // 10% de desconto
        } else {
            this.precoFinal = preco;
        }
    }

    // Getters (Omitidos para brevidade)
    public String getNome() { return nome; }
    public Double getPreco() { return preco; }
    public Integer getEstoque() { return estoque; }
    public Double getPrecoFinal() { return precoFinal; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public String getCpf() { return cpf; }
    public String getTelefone() { return telefone; }
}