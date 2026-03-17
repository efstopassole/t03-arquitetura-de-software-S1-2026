package com.fag.lucasmartins.arquitetura_software.controller.mapper;

import com.fag.lucasmartins.arquitetura_software.model.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.view.dto.ProdutoDTO;

public class ProdutoDTOMapper {
    public static ProdutoBO toBo(ProdutoDTO dto) {
        return new ProdutoBO(dto.getNome(), dto.getPreco(), dto.getEstoque());
    }

    public static ProdutoDTO toDto(ProdutoBO bo) {
        ProdutoDTO dto = new ProdutoDTO();
        dto.setNome(bo.getNome());
        dto.setPreco(bo.getPreco());
        dto.setEstoque(bo.getEstoque());
        dto.setPrecoFinal(bo.getPrecoFinal());
        return dto;
    }
}