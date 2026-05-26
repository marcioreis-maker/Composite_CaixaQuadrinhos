package com.marcio.quadrinhos.modelo;

import java.math.BigDecimal;

public interface ItemCaixa {

    // Componente do Composite: caixa e produto individual seguem o mesmo contrato.
    String getDescricao();

    BigDecimal getValor();

    void exibir(String prefixo);
}
