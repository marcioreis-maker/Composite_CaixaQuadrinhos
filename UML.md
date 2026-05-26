# UML - Composite Caixa de Quadrinhos

```mermaid
classDiagram
    class CompositeCaixaQuadrinhosApplication {
        +main(String[] args)
    }

    class NivelCliente {
        <<enumeration>>
        BRONZE
        PRATA
        OURO
        PLATINA
        +getQuantidadeItens() int
    }

    class TipoItem {
        <<enumeration>>
        QUADRINHOS
        CHAVEIROS
        BUSTOS
        ADESIVOS
        POSTERS
        CAMISETAS
        CANETAS
        MINIATURAS
        +getValor() BigDecimal
    }

    class ItemCaixa {
        <<interface>>
        +getDescricao() String
        +getValor() BigDecimal
        +exibir(String prefixo)
    }

    class ItemProduto {
        -TipoItem tipo
        +getDescricao() String
        +getValor() BigDecimal
        +exibir(String prefixo)
    }

    class CaixaAssinatura {
        -NivelCliente nivel
        -List~ItemCaixa~ itens
        +adicionar(ItemCaixa item)
        +getDescricao() String
        +getValor() BigDecimal
        +getValorTotal() BigDecimal
        +exibirResumo()
    }

    class MontadorCaixaAssinatura {
        -SorteadorItens sorteadorItens
        +montarCaixa(NivelCliente nivel) CaixaAssinatura
    }

    class SorteadorItens {
        +sortearItem() ItemCaixa
    }

    CompositeCaixaQuadrinhosApplication ..> MontadorCaixaAssinatura
    MontadorCaixaAssinatura ..> CaixaAssinatura
    MontadorCaixaAssinatura ..> SorteadorItens
    ItemCaixa <|.. ItemProduto
    ItemCaixa <|.. CaixaAssinatura
    CaixaAssinatura o-- ItemCaixa
    CaixaAssinatura --> NivelCliente
    ItemProduto --> TipoItem
```
