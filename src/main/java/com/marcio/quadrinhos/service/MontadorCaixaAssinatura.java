package com.marcio.quadrinhos.service;

import com.marcio.quadrinhos.modelo.CaixaAssinatura;
import com.marcio.quadrinhos.modelo.NivelCliente;

public class MontadorCaixaAssinatura {

    private final SorteadorItens sorteadorItens = new SorteadorItens();

    public CaixaAssinatura montarCaixa(NivelCliente nivel) {
        CaixaAssinatura caixa = new CaixaAssinatura(nivel);

        // A caixa composta recebe itens aleatorios ate atingir o limite do nivel do cliente.
        for (int i = 0; i < nivel.getQuantidadeItens(); i++) {
            caixa.adicionar(sorteadorItens.sortearItem());
        }

        return caixa;
    }
}
