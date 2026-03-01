package com.furb.web_2.Controller;

import com.furb.web_2.Dto.Request.AtualizarProdutosRequest;
import com.furb.web_2.Dto.Request.ComandaProdutoRequest;
import com.furb.web_2.Dto.Request.ComandaRequest;
import com.furb.web_2.Dto.Response.ClienteResponse;
import com.furb.web_2.Dto.Response.ComandaResponse;
import com.furb.web_2.Dto.Response.ProdutoResponse;
import com.furb.web_2.Entidades.Produto;
import com.furb.web_2.Repository.ProdutoDAO;
import com.furb.web_2.Service.ComandaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/Furb/Web/v1/")
@Tag(name = "Comanda", description = "Operações relacionadas a comandas")
public class ComandaController {

    @Autowired
    private ComandaService comandaService;

    @Autowired
    private ProdutoDAO produtoDAO;

    public ComandaController(ComandaService comandaService, ProdutoDAO produtoDAO) {
        this.comandaService = comandaService;
        this.produtoDAO = produtoDAO;
    }


    @Operation(summary = "Cria uma nova comanda com cliente e produtos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Comanda criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Erro de validação nos dados enviados"),
            @ApiResponse(responseCode = "404", description = "Produto ou cliente não encontrado")
    })
    @PostMapping("/comandas")
    public ResponseEntity<ComandaResponse> registrarComanda(@Valid @RequestBody ComandaRequest comandaRequest) {
        ComandaResponse response = comandaService.criarComanda(comandaRequest);
        return ResponseEntity.status(201).body(response);
    }



    @Operation(summary = "Buscar produtos de uma comanda (ou todos se id não informado)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produtos retornados com sucesso"),
            @ApiResponse(responseCode = "404", description = "Comanda ou produtos não encontrados")
    })
    @GetMapping("/comandas")
    public ResponseEntity<Object> buscarProdutosOuCLientes(
            @RequestParam(required = false, name = "id") Long id) {


        if (id == null) {

            List<ClienteResponse> clientes = comandaService.buscarTodosClientes();
            return ResponseEntity.ok(clientes);
        } else {

            List<Produto> produtos = comandaService.buscarProdutos(List.of(id));
            if (produtos.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            List<ProdutoResponse> responseList = new ArrayList<>();
            for (Produto p : produtos) {
                responseList.add(new ProdutoResponse(p.getId(), p.getNome(), p.getPreco()));
            }
            return ResponseEntity.ok(responseList);
        }
    }


    @PutMapping("/comandas/{id}")
    public ResponseEntity<List<ProdutoResponse>> atualizarProdutos(
            @PathVariable Long id,
            @RequestBody AtualizarProdutosRequest request) {

        List<Produto> atualizados = comandaService.atualizarProdutosComanda(id, request.produtos());

        List<ProdutoResponse> responseList = new ArrayList<>();
        for (Produto p : atualizados) {
            responseList.add(new ProdutoResponse(p.getId(), p.getNome(), p.getPreco()));
        }

        return ResponseEntity.ok(responseList);
    }

    @DeleteMapping("/comandas/{id}")
    @Operation(summary = "Remove uma comanda pelo ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comanda removida com sucesso"),
            @ApiResponse(responseCode = "404", description = "Comanda não encontrada")
    })
    public ResponseEntity<Object> removerComanda(@PathVariable Long id) {
        comandaService.removerComanda(id);

        return ResponseEntity.ok(
                Map.of("Message", "Comanda removida")
        );
    }
}