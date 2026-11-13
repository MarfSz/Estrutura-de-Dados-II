# Aula 7 - Grafos

Guarda objetos e como eles se relacionam com outros objetos.

## Leonhard Euler (1707–1783)

Foi um renomado polimata suíço considerado um dos maiores e mais prolíficos matemáticos e cientistas da Enciclopédia eBiografia e da história.

### Ponte de Königsberg

O famoso problema das Sete Pontes de Königsberg foi resolvido pelo matemático suíço Leonhard Euler em 1736. Ao decifrar esse enigma, Euler não apenas resolveu uma charada popular da época, mas também fundou uma nova área da matemática: a Teoria dos Grafos.

> <p align="center"> O Enigma Original </p>

Na antiga cidade de Königsberg (na Prússia, atual Kaliningrado, Rússia), o rio Prególia dividia o território em quatro porções de terra distintas (duas margens e duas ilhas centrais). Essas partes eram interligadas por exatamente sete pontes.

O desafio que intrigava os moradores era: é possível caminhar pela cidade passando por todas as sete pontes exatamente uma vez, sem repetir nenhuma?

> <p align="center"> A Solução de Euler </p>

Euler percebeu que o mapa real da cidade, o tamanho das ilhas e o comprimento das pontes eram irrelevantes. O que importava era a forma como os elementos estavam conectados. Ele simplificou o cenário transformando-o em um diagrama (um grafo):

- Vértices (pontos): As 4 Porções de terra.

- Arestas (linhas): As 7 Pontes ligando essas terras.

Ao analisar matematicamente o desenho, Euler estabeleceu a regra fundamental dos caminhos (Caminhos Eulerianos):

1. Sempre que você entra em um pedaço de terra por uma ponte, você precisa sair dele por outra. Portanto, as pontes são usadas aos pares.

2. Isso significa que todos os pontos intermediários do passeio precisam ter um número par de pontes conectadas a eles.

3. As únicas exceções possíveis são o ponto de partida e o ponto de chegada, que podem ter um número ímpar de conexões.

Conclusão: Para que o passeio seja possível, o grafo pode ter no máximo dois vértices com número ímpar de conexões (o início e o fim) ou nenhum (o caminho começa e termina no mesmo lugar).

- Caminho Euleriano: "Todos os vértices(nós) tenham grau par"

- Caminho Hamiltoriano/Ciclo: Vértice de origem é também o vértice de destino. Percorro todos os vértices.

Caminho: Precisamos ter pelo menos um vértice entre o de origem e o de destino. Ex: A, B e C

Adjascente: É o percorrimento entre um vértice e outro. Ex: A e B

## Grafos Ponderados | Valorados

Um grafo ponderado ou valorado é um tipo de grafo em que cada aresta ou vértices(casos raros), possui um peso ou valor numérico associado.

## Grafos Direcionado | Dirigidos

Um grafo direcionado ou dirigido é uma estrutura matemática composta por um conjunto de vértices (ou nós) ligados por arestas que possuem uma direção específica, conhecidas como arcos.

Eles também podem ser ponderados, contendo peso ou valor númerico associado a arestas ou vértices.

## Adjacência

Um vértice V é adjacente a um vértice U, se existe uma aresta que permite sair de U e chegar em V.

> <p align="center"> Matriz de Adjacência </p>

### Grafo:
<div align="center">
    <img src="Grafo.webp" alt="Grafo de Exemplo">
</div>

<br><br>

### Matriz de Adjacência:
<div align="center">
    <img src="Matriz.webp" alt="Matriz de Adjacência">
    <p> Linha: Origem | Coluna: Destino </p>
</div>

<br><br>

Quando um grafo não é dirigido, ele é simétrico em relação com a diagonal. Mas se ele for dirigido, ele é assimétrico.

### Exemplo:
<div align="center">
    <img src="GrafoDirigido.png" alt="Grafo Dirigido e sua Matriz de Adjacência">
    <p>Como vocês podem ver, ao dividirmos a matriz na diagonal, a assimetria fica clara.</p>
</div>
<br><br>

Já num grafo ponderado, o valor associado serve como a marcação.

### Exemplo:
<div align="center">
    <img src="GrafoPonderado.png" alt="Grafo Ponderado e sua Matriz de Adjacência">
    <p>Na matriz de adjacência de um grafo ponderado, ao dividirmos na diagonal, acontece o mesmo que grafo normal (se mantém simétrico).</p>
</div>
<br><br>
