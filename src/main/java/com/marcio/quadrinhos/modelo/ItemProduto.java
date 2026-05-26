package com.marcio.quadrinhos.modelo;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class ItemProduto implements ItemCaixa {

    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    private final TipoItem tipo;

    public ItemProduto(TipoItem tipo) {
        this.tipo = tipo;
    }

    @Override
    public String getDescricao() {
        return tipo.getDescricao();
    }

    @Override
    public BigDecimal getValor() {
        return tipo.getValor();
    }

    @Override
    public void exibir(String prefixo) {
        System.out.println(prefixo + getDescricao() + " - " + MOEDA.format(getValor()));
    }
}
