package com.fag.lucasmartins.arquitetura_software.model.bo;

public class ProdutoBO {
    private String nome;
    private Double preco;
    private Integer estoque;
    private Double precoFinal;

    public ProdutoBO(String nome, Double preco, Integer estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = (estoque == null) ? 0 : estoque;
        validarRegrasNegocio();
        calcularPrecoFinal();
    }

    private void validarRegrasNegocio() {
        if (nome != null && nome.toLowerCase().contains("premium") && preco < 100.0) {
            throw new RuntimeException("Produtos Premium não podem custar menos de R$ 100,00.");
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
}