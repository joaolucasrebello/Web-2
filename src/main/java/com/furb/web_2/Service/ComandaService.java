package com.furb.web_2.Service;

import com.furb.web_2.Dto.Request.ComandaRequest;
import com.furb.web_2.Dto.Request.ComandaProdutoRequest;
import com.furb.web_2.Dto.Response.ClienteResponse;
import com.furb.web_2.Dto.Response.ComandaResponse;
import com.furb.web_2.Dto.Response.ProdutoResponse;
import com.furb.web_2.Entidades.Cliente;
import com.furb.web_2.Entidades.Comanda;
import com.furb.web_2.Entidades.Produto;
import com.furb.web_2.Repository.ClienteDAO;
import com.furb.web_2.Repository.ComandaDao;
import com.furb.web_2.Repository.ProdutoDAO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ComandaService {

    @Autowired
    private ComandaDao comandaRepository;

    @Autowired
    private ProdutoDAO produtoRepository;

    @Autowired
    private ClienteDAO clienteRepository;

    @Transactional
    public ComandaResponse criarComanda(ComandaRequest request) {

        Cliente cliente = clienteRepository.findById(request.idCliente()).orElseGet(() -> {
            Cliente novoCliente = new Cliente();
            novoCliente.setNome(request.nomeCliente());
            novoCliente.setTelefone(request.telefoneCliente());
            return clienteRepository.save(novoCliente);
        });

        Comanda comanda = new Comanda();
        comanda.setCliente(cliente);
        comandaRepository.save(comanda);

        List<Produto> produtos = new ArrayList<>();

        for (ComandaProdutoRequest pReq : request.produtos()) {
            Produto produto;

            if (produtoRepository.existsById(pReq.id())) {
                produto = produtoRepository.findById(pReq.id()).get();
                produto.setNome(pReq.nome());
                produto.setPreco(pReq.preco());
            } else {
                produto = new Produto();
                if (pReq.id() == null) {
                    throw new RuntimeException("ID do produto é obrigatório");
                }
                produto.setId(pReq.id());
                produto.setNome(pReq.nome());
                produto.setPreco(pReq.preco());
            }

            produto.setComanda(comanda);
            produtos.add(produtoRepository.save(produto));
        }

        comanda.setProdutos(produtos);
        comandaRepository.save(comanda);

        List<ComandaProdutoRequest> produtosResponse = produtos.stream()
                .map(p -> new ComandaProdutoRequest(p.getId(), p.getNome(), p.getPreco()))
                .toList();

        return new ComandaResponse(cliente.getId(), cliente.getNome(), cliente.getTelefone(), produtosResponse);
    }


    public List<Produto> buscarProdutos(List<Long> ids) {
        if (ids != null && !ids.isEmpty()) {
            return produtoRepository.findAllById(ids);
        }
        return produtoRepository.findAll();
    }


    public List<ClienteResponse> buscarTodosClientes() {
        List<Comanda> todas = comandaRepository.findAll();
        List<ClienteResponse> responseList = new ArrayList<>();

        for (Comanda c : todas) {
            ClienteResponse clienteResp = new ClienteResponse(
                    c.getCliente().getId(),
                    c.getCliente().getNome(),
                    c.getCliente().getTelefone()
            );
            responseList.add(clienteResp);
        }

        return responseList;
    }

    @Transactional
    public List<Produto> atualizarProdutosComanda(Long comandaId, List<ComandaProdutoRequest> produtosRequest) {
        Comanda comanda = comandaRepository.findById(comandaId)
                .orElseThrow(() -> new RuntimeException("Comanda não encontrada"));

        List<Produto> atualizados = new ArrayList<>();

        for (ComandaProdutoRequest pReq : produtosRequest) {
            Produto produto;

            if (produtoRepository.existsById(pReq.id())) {

                produto = produtoRepository.findById(pReq.id()).get();
                produto.setNome(pReq.nome());
                produto.setPreco(pReq.preco());
            } else {

                if (pReq.id() == null) {
                    throw new RuntimeException("ID do produto é obrigatório");
                }
                produto = new Produto();
                produto.setId(pReq.id());
                produto.setNome(pReq.nome());
                produto.setPreco(pReq.preco());
                produto.setComanda(comanda);
            }


            produto.setComanda(comanda);
            atualizados.add(produtoRepository.save(produto));
        }

        comanda.setProdutos(atualizados);
        comandaRepository.save(comanda);

        return atualizados;
    }

    @Transactional
    public void removerComanda(Long comandaId) {
        Comanda comanda = comandaRepository.findById(comandaId)
                .orElseThrow(() -> new RuntimeException("Comanda não encontrada"));


        for (Produto p : comanda.getProdutos()) {
            produtoRepository.delete(p);
        }


        comandaRepository.delete(comanda);
    }
}