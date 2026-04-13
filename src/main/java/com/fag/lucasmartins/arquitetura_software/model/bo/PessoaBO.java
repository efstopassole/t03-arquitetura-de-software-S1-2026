package com.fag.lucasmartins.arquitetura_software.model.bo;

import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

public class PessoaBO {
    private UUID id;
    private String nomeCompleto;
    private String cpf;
    private LocalDate dataNascimento;
    private String email;
    private String telefone;

    public PessoaBO(UUID id, String nomeCompleto, String cpf, LocalDate dataNascimento, String email, String telefone) {
        this.id = id != null ? id : UUID.randomUUID();
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;
        validarRegrasNegocio();
    }

    private void validarRegrasNegocio() {
        validarNomeCompleto();
        validarCpf();
        validarDataNascimento();
        validarEmail();
        validarTelefone();
    }

    private void validarNomeCompleto() {
        if (nomeCompleto == null || nomeCompleto.isBlank()) {
            throw new IllegalArgumentException("O nome completo é obrigatório.");
        }
    }

    private void validarCpf() {
        if (cpf == null || cpf.length() != 11) {
            throw new IllegalArgumentException("O CPF deve conter exatamente 11 caracteres.");
        }
    }

    private void validarDataNascimento() {
        if (dataNascimento == null) {
            throw new IllegalArgumentException("A data de nascimento é obrigatória.");
        }
        if (Period.between(dataNascimento, LocalDate.now()).getYears() < 18) {
            throw new IllegalArgumentException("A pessoa deve ter no mínimo 18 anos.");
        }
    }

    private void validarEmail() {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("O e-mail é obrigatório e deve conter '@'.");
        }
    }

    private void validarTelefone() {
        if (telefone == null || telefone.length() != 11) {
            throw new IllegalArgumentException("O telefone deve possuir 11 caracteres (somente números).");
        }
    }

    public UUID getId() {
        return id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }
}