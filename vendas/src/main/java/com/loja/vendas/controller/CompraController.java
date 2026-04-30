package com.loja.vendas.controller;

import org.springframework.web.bind.annotation.RestController;
import com.loja.vendas.service.ProdutoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class CompraController {

    private final ProdutoService produtoService;
    public CompraController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping("/compra")
    public String getMethodName(@RequestParam String produto, @RequestParam int quantidade) {
        return produtoService.calcularValorTotalProduto(produto, quantidade);
    }
    
}
