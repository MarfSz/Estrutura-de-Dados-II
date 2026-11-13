# Aula 4 - Árvore Balanceada

## Árvores binárias de pesquisa e ordenação

A eficiência dos algoritmos aplicados sobre as árvores binároas dependem da estrutura da árvore.
Quanto mais proxima de uma árvore cheia, menor a altura da árvore para uma determinada quantidade de nós e uma busca demandará menor quantidade de comparações para ser feita.

## Árvores binárias balanceadas

Como visto anteriormente, quanto mais próximo da estrutura de uma árvore cheia, menor a quantidade de níveis da árvore e menor a quantdade média de comparações que serão necessárias para se realizar uma busca.
Define-se como uma árvore binária balanceada uma árvore binária de busca e ordenção que tem o fator de balanceamento de todos os nós entre [1, 0, -1]. 

## Árvores de pesquisa auto balanceadas

1. Árvores AVL
2. Árvores Rubro Negra ou Red-Black
3. Árvore 2-3
4. Árvore AA
5. Árvores B

## Árvores AVL

O nome AVL é devido aos criadores desta Estrutura de Dados: Adelson, Velsky e Landis, que, apresentaram sua criação em 1962 em um artigo intitulado “Algoritmos para Organização da
Informação”.
O critério de balanceamento de uma Árvore AVL é que a diferença absoluta entre a altura da subárvore esquerda e a altura da subárvore direita de qualquer nó deve estar entre 1, 0 ou -1.

## Fator de Balanceamento de um Nó

**hd - he = fb** 

> A ordem pode ser invertida [he - hd = fb]

hd = Altura da subárvore direita

he = Altura da subárvore esquerda

fb = Fator de balanceamento do nó

**Árvore balanceada** Deve ter o fator entre [0, 1, -1];

## Balanceamento de uma AVL

Para realizar o balanceamento, são empregados os seguintes tipos de rotação:

1. Rotação à esquerda
2. Rotação à direita
3. Rotação Esquerda-Direita
4. Rotação Direita-Esquerda