package com.marcio.quadrinhos.modelo;

public enum NivelCliente {

    BRONZE("Bronze", 3),
    PRATA("Prata", 5),
    OURO("Ouro", 7),
    PLATINA("Platina", 10);

    private final String descricao;
    private final int quantidadeItens;

    NivelCliente(String descricao, int quantidadeItens) {
        this.descricao = descricao;
        this.quantidadeItens = quantidadeItens;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getQuantidadeItens() {
        return quantidadeItens;
    }
}
