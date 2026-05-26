# Composite_CaixaQuadrinhos

Aplicacao Spring Boot de console para representar uma loja de quadrinhos que monta caixas de assinatura conforme o nivel do cliente.

## Padrao usado

O padrao usado e o **Composite**.

A caixa de assinatura e um objeto composto por varios itens. No Composite, a caixa e o item individual seguem a mesma interface `ItemCaixa`, permitindo tratar uma caixa composta e um produto simples de forma padronizada.

## Niveis

- Bronze: 3 itens
- Prata: 5 itens
- Ouro: 7 itens
- Platina: 10 itens

## Itens disponiveis

- Quadrinhos: R$ 15,00
- Chaveiros: R$ 5,00
- Bustos: R$ 10,00
- Adesivos: R$ 1,00
- Posters: R$ 25,00
- Camisetas: R$ 25,00
- Canetas: R$ 3,00
- Miniaturas: R$ 20,00

## Regra

Cada caixa pode ter itens repetidos, desde que respeite a quantidade maxima de itens do nivel escolhido.

## Link do repositorio para o PDF

Depois de subir este projeto no GitHub, coloque o link aqui:

`https://github.com/seu-usuario/Composite_CaixaQuadrinhos`

## UML

O diagrama UML esta no arquivo [UML.md](UML.md).
