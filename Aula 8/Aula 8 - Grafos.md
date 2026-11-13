# <p align="center"> Aula 8 - Grafos </p>

## <p align="center"> Busca em Profundidade - Deep First Search (DFS) </p>

O objetivo é percorrer o maior caminho possível sem visitar os mesmos vértices.

> <p align="center"> Como funciona? </p>

1. <p><strong>Ponto de partida: </strong>O algoritmo começa no nó raiz (ou em um vértice escolhido do grafo). </p>

2. <p><strong>Exploração profunda:</strong> Ele segue por um ramo ("caminho") indo o mais fundo possível, visitando os filhos ou vizinhos sucessivamente, em vez de olhar os nós do mesmo nível. </p>

3. <p><strong>Retrocesso (Backtracking):</strong> Quando chega a um beco sem saída (um nó que não tem mais vizinhos não explorados), ele volta atrás (retrocede) para o nó anterior e tenta explorar outro ramo que ainda não foi percorrido. </p>

4. <p><strong>Estrutura de dados:</strong> Para lembrar o caminho percorrido e conseguir voltar, o algoritmo utiliza uma pilha (que pode ser gerenciada explicitamente ou através da pilha de chamadas da recursão). </p>

> <p align="center"> Explicando em minhas palavras: </p>

Ele percorre de acordo com a Matriz de Adjacência, procurando a adjacência mais próxima referente à linha. Se o vértice já foi visitado, ele ignora a adjacência e passa pra próxima. Quando ele não encontra mais adjacências, no qual o vértice não foi visitado, ele volta um por um de acordo com a sequência percorrida.

> <p align="center"> Exemplo: </p>

<br>

<div align="center">
    <p><strong>Grafo e Matriz de referência:</strong></p>
    <img src="Grafo.webp" alt="Grafo"> <br><br>
    <img src="Matriz.webp" alt="Matriz">
</div>
<br><br>

Nesse caso, nós escolhemos um vértice de origem, no meu caso vai ser o 3. Com isso começamos a fazer o resto.

A adjacência mais próxima na linha do trê na matriz é o 2, ou seja, vamos pro vértice 2.

Já no dois, a mais próxima é o 1, então vamos pro vértice 1.

No 1, só temos o 5, pois o 2 já foi visitado.

No 5, acontece o mesmo, só podemos ir no 4, pois o 1 e o 2 já foram visitados.

Chegando no 4, não há mais caminhos possíveis, pois todos vértices que fazem adjacência com o 4, já foram visitados.

Para finalizar, ele volta todos os vértices visitados para conferir se não há mais nenhum caminho possível.

<table align="center" border="1" cellpadding="5" cellspacing="0" width="500">
    <tr>
        <td bgcolor="#292928" align="center"><b>Visitados</b></td>
        <td bgcolor="#292928" align="center"><b>Anterior</b></td>
    </tr>
    <tr>
        <td align="center"><b>3</b></td>
        <td align="center"><b>-1</b></td>
    </tr>
    <tr>
        <td align="center"><b>2</b></td>
        <td align="center"><b>3</b></td>
    </tr>
    <tr>
        <td align="center"><b>1</b></td>
        <td align="center"><b>2</b></td>
    </tr>
    <tr>
        <td align="center"><b>5</b></td>
        <td align="center"><b>1</b></td>
    </tr>
    <tr>
        <td align="center"><b>4</b></td>
        <td align="center"><b>5</b></td>
    </tr>
</table>
<br>

<p><strong>Grafo desconexo:</strong> quando existe dois vértices e você não consegue chegar de um para o outro por nenhum caminho.</p>

## <p align="center"> Busca em Largura | Amplitude - Breadth First Search (BFS) </p>

Tem o objetivo de encontrar e percorrer o caminho com o menor número de passos até o objetivo, onde todas as arestas têm o mesmo peso em um grafo.

> <p align="center"> Como funciona? </p>

1. <p><strong>Ponto de partida: </strong>O algoritmo começa em um nó escolhido (chamado de nó raiz ou de origem). </p>

2. <p><strong>Exploração por Níveis: </strong> Ele visita todos os vizinhos diretos (nós a uma distância de 1 passo) antes de ir para os nós do nível seguinte (distância de 2 passos, e assim por diante). </p>

3. <p><strong>Uso de Fila (FIFO): </strong>Para controlar a ordem de visitação, o algoritmo utiliza uma fila (queue), onde o primeiro nó a entrar é o primeiro a sair (método First In, First Out). </p>

4. <p><strong>Marcação: </strong>Para controlar a ordem de visitação, o algoritmo utiliza uma fila (queue), onde o primeiro nó a entrar é o primeiro a sair (método First In, First Out). </p>

Não descobertos = branco | 0
Descobertos = cinza | 1
Visitados = preto | 2

Toda vez que se descobre um vértice, ele entra na fila. Logo depois ele sai e vira o vértice de referência, se foi pra fila ele vira cinza(1), quando sai, vira preto(2). Quando um vértice já saiu da fila e não há mais adjacências a se encontrar, você coloca o vértice na nuvem.

> <p align="center"> Exemplo: </p>

<br>

<div align="center">
    <p><strong>Grafo e Matriz de referência:</strong></p>
    <img src="Grafo.webp" alt="Grafo"> <br><br>
    <img src="Matriz.webp" alt="Matriz">
</div>
<br><br>

Irei escolher novamente o vértice 3 como referência.

Adicionamos o 3 na fila e conferimos com quais vértices ele faz adjacência. 
`Fila: 3` `Nuvem: N/A`

Vemos que o três faz adjacência com o 2 e o 4, então tiramos o 3 da fila, adicionamos os outros 2 valores, colocamos que o 2 e o 4 foram visitados (tornando-os pretos, com o valor 2) e que o anterior de ambos é o 3.
`Fila: 2, 4` `Nuvem: 3`

Obs: só adicionamos uma vértice na nuvem quando ela não tem mais adjacências a se explorar e como na Busca em Profundidade, pegamos sempre a adjacência mais próxima.

Após isso, procuramos quem faz adjacência com o 2 e depois com o quatro, mas somente os que não foram visitados ainda. No caso, o 2 faz com 1 e 5, já o 4, não faz com nenhum que já não tenha sido visitado (contamos também com os que já foram visitados utilizando o 2). Não podemos esquecer de retirar os valores da fila e colocar os anteriores dos novos.
`Fila: 1, 5` `Nuvem: 3, 2, 4`

Obs: como o 2 é a adjacência mais próxima de 3, exploramos primeiro ela e, como o 4 tem as mesmas adjacências que o 2, a gente acaba não explorando nenhuma, pois já foram visitadas.

Conferimos se o 1 e o 5 têm mais adjacências. Já que eles não tem, finalizamos retirando eles da fila e adicionando-os na Nuvem.
`Fila: N/A` `Nuvem: 3, 2, 4, 1, 5`

<table align="center" border="1" cellpadding="5" cellspacing="0" width="500">
    <tr>
        <td bgcolor="#292928" align="center"><b>Visitados</b></td>
        <td bgcolor="#292928" align="center"><b>Anterior</b></td>
    </tr>
    <tr>
        <td align="center"><b>3</b></td>
        <td align="center"><b>-1</b></td>
    </tr>
    <tr>
        <td align="center"><b>2</b></td>
        <td align="center"><b>3</b></td>
    </tr>
    <tr>
        <td align="center"><b>4</b></td>
        <td align="center"><b>3</b></td>
    </tr>
    <tr>
        <td align="center"><b>1</b></td>
        <td align="center"><b>2</b></td>
    </tr>
    <tr>
        <td align="center"><b>5</b></td>
        <td align="center"><b>2</b></td>
    </tr>
</table>
<br>
