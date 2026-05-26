package com.marcio.quadrinhos.modelo;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CaixaAssinatura implements ItemCaixa {

    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    private final NivelCliente nivel;
    private final List<ItemCaixa> itens = new ArrayList<>();

    public CaixaAssinatura(NivelCliente nivel) {
        this.nivel = nivel;
    }

    public void adicionar(ItemCaixa item) {
        if (itens.size() >= nivel.getQuantidadeItens()) {
            throw new IllegalStateException("A caixa " + nivel.getDescricao() + " ja atingiu o limite de itens.");
        }

        // No Composite, a caixa guarda componentes. Aqui os componentes sao itens individuais.
        itens.add(item);
    }

    @Override
    public String getDescricao() {
        return "Caixa " + nivel.getDescricao() + " - limite de " + nivel.getQuantidadeItens() + " itens";
    }

    @Override
    public BigDecimal getValor() {
        return itens.stream()
                .map(ItemCaixa::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getValorTotal() {
        return getValor();
    }

    @Override
    public void exibir(String prefixo) {
        System.out.println("\n" + prefixo + getDescricao());

        for (int i = 0; i < itens.size(); i++) {
            itens.get(i).exibir((i + 1) + ". ");
        }

        System.out.println("Valor total da caixa: " + MOEDA.format(getValor()));
    }

    public void exibirResumo() {
        exibir("");
    }
}
