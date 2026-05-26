package com.marcio.quadrinhos.modelo;

import java.math.BigDecimal;

public enum TipoItem {

    QUADRINHOS("Quadrinhos", new BigDecimal("15.00")),
    CHAVEIROS("Chaveiros", new BigDecimal("5.00")),
    BUSTOS("Bustos", new BigDecimal("10.00")),
    ADESIVOS("Adesivos", new BigDecimal("1.00")),
    POSTERS("Posters", new BigDecimal("25.00")),
    CAMISETAS("Camisetas", new BigDecimal("25.00")),
    CANETAS("Canetas", new BigDecimal("3.00")),
    MINIATURAS("Miniaturas", new BigDecimal("20.00"));

    private final String descricao;
    private final BigDecimal valor;

    TipoItem(String descricao, BigDecimal valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }
}
