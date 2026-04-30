package com.loja.vendas.service;

import org.springframework.stereotype.Service;

@Service
public class ProdutoService {
    public String calcularValorTotalProduto(String nomeProduto, int quantidade) {
        String produto = nomeProduto.toUpperCase();
        double valorUnitario;

        switch (produto) {
            case "FRANGO":
                valorUnitario = 10.0;
                break;
            case "PERU":
                valorUnitario = 18.0;
                break;
            case "CHESTER":
                valorUnitario = 22.0;
                break;
            default:
                return "Produto inválido. Por favor, escolha entre FRANGO, PERU ou CHESTER.";
        }

        double valorTotal = valorUnitario * quantidade;

        if (quantidade > 10) {
            valorTotal *= 0.95; 
        }

        if (quantidade <= 0) {
            return "Quantidade inválida. Por favor, informe uma quantidade positiva.";
        }

        return String.format("Produto: %s | Quantidade: %dkg | Valor Total: R$ %.2f", nomeProduto.toUpperCase(), quantidade, valorTotal);
    }
}
