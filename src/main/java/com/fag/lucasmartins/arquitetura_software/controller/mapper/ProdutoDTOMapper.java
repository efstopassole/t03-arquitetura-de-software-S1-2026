package com.fag.lucasmartins.arquitetura_software.controller.mapper;

import java.time.LocalDate;

import com.fag.lucasmartins.arquitetura_software.model.bo.ProdutoBO;

public class ProdutoDTOMapper {
    public static ProdutoBO toBo(ProdutoDTO dto) {
        LocalDate dataNasc = dto.getDataNascimento() != null ? LocalDate.parse(dto.getDataNascimento()) : null;
        return new ProdutoBO(dto.getNome(), dto.getPreco(), dto.getEstoque(), dataNasc, dto.getCpf(), dto.getTelefone());
    }

    public static ProdutoDTO toDto(ProdutoBO bo) {
        ProdutoDTO dto = new ProdutoDTO();
        dto.setNome(bo.getNome());
        dto.setPreco(bo.getPreco());
        dto.setPrecoFinal(bo.getPrecoFinal());
        dto.setEstoque(bo.getEstoque());
        dto.setDataNascimento(bo.getDataNascimento() != null ? bo.getDataNascimento().toString() : null);
        dto.setCpf(bo.getCpf());
        dto.setTelefone(bo.getTelefone());
        return dto;
    }
}