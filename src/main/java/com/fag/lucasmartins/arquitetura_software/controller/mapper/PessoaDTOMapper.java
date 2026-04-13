package com.fag.lucasmartins.arquitetura_software.controller.mapper;

import java.util.UUID;

import com.fag.lucasmartins.arquitetura_software.model.bo.PessoaBO;

public class PessoaDTOMapper {

    public static PessoaBO toBo(PessoaDTO dto) {
        UUID id = dto.getId();
        return new PessoaBO(id, dto.getNomeCompleto(), dto.getCpf(), dto.getDataNascimento(), dto.getEmail(), dto.getTelefone());
    }

    public static PessoaDTO toDto(PessoaBO bo) {
        PessoaDTO dto = new PessoaDTO();
        dto.setId(bo.getId());
        dto.setNomeCompleto(bo.getNomeCompleto());
        dto.setCpf(bo.getCpf());
        dto.setDataNascimento(bo.getDataNascimento());
        dto.setEmail(bo.getEmail());
        dto.setTelefone(bo.getTelefone());
        return dto;
    }
}