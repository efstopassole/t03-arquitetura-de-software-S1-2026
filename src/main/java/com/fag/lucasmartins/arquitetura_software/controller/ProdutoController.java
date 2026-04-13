package com.fag.lucasmartins.arquitetura_software.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fag.lucasmartins.arquitetura_software.controller.mapper.ProdutoDTO;
import com.fag.lucasmartins.arquitetura_software.controller.mapper.ProdutoDTOMapper;
import com.fag.lucasmartins.arquitetura_software.model.bo.ProdutoBO;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @PostMapping
    public ResponseEntity<Object> cadastrarProduto(@RequestBody ProdutoDTO produtoDTO) {
        try {
            ProdutoBO produtoBO = ProdutoDTOMapper.toBo(produtoDTO);

            String sqlInsertPedido = "INSERT INTO produto (nome, preco, preco_final, estoque, telefone, data_nascimento, cpf) VALUES (?, ?, ?, ?, ?, ?, ?)";
            jdbcTemplate.update(sqlInsertPedido, produtoBO.getNome(), produtoBO.getPreco(), produtoBO.getPrecoFinal(), produtoBO.getEstoque(), produtoBO.getTelefone(), produtoBO.getDataNascimento(), produtoBO.getCpf());

            Map<String, Object> response = new HashMap<>();
            response.put("mensagem", "Produto cadastrado com sucesso!");
            response.put("nome", produtoBO.getNome());
            response.put("estoque", produtoBO.getEstoque());
            response.put("preco", produtoBO.getPreco());
            response.put("preco_final", produtoBO.getPrecoFinal());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro ao processar requisição: " + e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> listarProdutos() {
        try {
            String sql = "SELECT nome, preco, preco_final, estoque, telefone, data_nascimento, cpf FROM produto";
            List<Map<String, Object>> produtos = jdbcTemplate.queryForList(sql);
            return ResponseEntity.ok(produtos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}