package com.fag.lucasmartins.arquitetura_software.controller;

import com.fag.lucasmartins.arquitetura_software.controller.mapper.PessoaDTO;
import com.fag.lucasmartins.arquitetura_software.controller.mapper.PessoaDTOMapper;
import com.fag.lucasmartins.arquitetura_software.model.bo.PessoaBO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @PostMapping
    public ResponseEntity<Object> cadastrarPessoa(@RequestBody PessoaDTO pessoaDTO) {
        try {
            PessoaBO pessoaBO = PessoaDTOMapper.toBo(pessoaDTO);

            String sql = "INSERT INTO pessoa (id, nome_completo, cpf, data_nascimento, email, telefone) VALUES (?, ?, ?, ?, ?, ?)";
            jdbcTemplate.update(sql, pessoaBO.getId().toString(), pessoaBO.getNomeCompleto(), pessoaBO.getCpf(), pessoaBO.getDataNascimento(), pessoaBO.getEmail(), pessoaBO.getTelefone());

            Map<String, Object> response = new HashMap<>();
            response.put("mensagem", "Pessoa cadastrada com sucesso!");
            response.put("id", pessoaBO.getId());
            response.put("nomeCompleto", pessoaBO.getNomeCompleto());
            response.put("cpf", pessoaBO.getCpf());
            response.put("dataNascimento", pessoaBO.getDataNascimento());
            response.put("email", pessoaBO.getEmail());
            response.put("telefone", pessoaBO.getTelefone());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro ao processar requisição: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> listarPessoas() {
        try {
            String sql = "SELECT id, nome_completo, cpf, data_nascimento, email, telefone FROM pessoa";
            List<Map<String, Object>> pessoas = jdbcTemplate.queryForList(sql);
            return ResponseEntity.ok(pessoas);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}