package com.marcio.quadrinhos.service;

import com.marcio.quadrinhos.modelo.ItemCaixa;
import com.marcio.quadrinhos.modelo.ItemProduto;
import com.marcio.quadrinhos.modelo.TipoItem;

import java.util.Random;

public class SorteadorItens {

    private final Random random = new Random();

    public ItemCaixa sortearItem() {
        TipoItem[] tipos = TipoItem.values();
        TipoItem tipoSorteado = tipos[random.nextInt(tipos.length)];

        // O item e escolhido de maneira aleatoria entre os tipos disponiveis.
        return new ItemProduto(tipoSorteado);
    }
}
