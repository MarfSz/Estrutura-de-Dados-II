# <p align="center"> Caminho Minimo em Grafos </p>

## <p align="center"> Dijkstra </p>

O Algoritmo de Dijkstra é um método usado para encontrar o caminho mais curto (ou de menor custo) entre um vértice inicial e todos os outros vértices em um grafo ponderado (onde as arestas possuem pesos ou distâncias positivos).

> <p align="center"> Como funciona? </p>

1. <p><strong>Inicialização:</strong> Atribui-se distância zero ao vértice de partida e distância infinita a todos os outros vértices.</p>

2. <p><strong>Exploração (Relaxamento):</strong> A partir do vértice atual, o algoritmo olha os seus vizinhos, calcula a distância acumulada e atualiza caso encontre um caminho menor do que o registrado anteriormente.</p>

3. <p><strong>Seleção:</strong> Escolhe-se o próximo vértice não visitado com a menor distância acumulada e o processo se repete até que todos os vértices sejam alcançados.</p>

> <p align="center"> Exemplo: </p>

<br>

<div align="center">
    <p><strong>Grafo de referência:</strong></p>
    <img src="Grafo Ponderado.jpg" alt="Grafo">
</div>
<br><br>

<p align="center"><strong>Matriz de adjacência:</strong></p>

<table align="center" border="1" cellpadding="5" cellspacing="0" width="500">
    <tr>
        <td bgcolor="#292928" align="center"><b></b></td>
        <td bgcolor="#292928" align="center"><b>0</b></td>
        <td bgcolor="#292928" align="center"><b>1</b></td>
        <td bgcolor="#292928" align="center"><b>2</b></td>
        <td bgcolor="#292928" align="center"><b>3</b></td>
        <td bgcolor="#292928" align="center"><b>4</b></td>
        <td bgcolor="#292928" align="center"><b>5</b></td>
        <td bgcolor="#292928" align="center"><b>6</b></td>
        <td bgcolor="#292928" align="center"><b>7</b></td>
        <td bgcolor="#292928" align="center"><b>8</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>0</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>4</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>8</b></td>
        <td align="center"><b>-</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>1</b></td>
        <td align="center"><b>4</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>8</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>11</b></td>
        <td align="center"><b>-</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>2</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>8</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>7</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>4</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>2</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>3</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>7</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>9</b></td>
        <td align="center"><b>14</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>4</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>9</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>10</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>5</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>4</b></td>
        <td align="center"><b>14</b></td>
        <td align="center"><b>10</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>2</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>6</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>2</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>1</b></td>
        <td align="center"><b>6</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>7</b></td>
        <td align="center"><b>8</b></td>
        <td align="center"><b>11</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>1</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>7</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>8</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>2</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>-</b></td>
        <td align="center"><b>6</b></td>
        <td align="center"><b>7</b></td>
        <td align="center"><b>-</b></td>
    </tr>
</table>
<br>

No algoritmo de Dijkstra, temos duas filas, a "Fila de Prioridade" e a "Nuvem". E ao invés da tabela ter a coluna "Visitados" e "Anterior", vai ser "Distância" e "Anterior", pois vamos guardar a soma dos pesos que resultam na distância percorrida para chegar em determinado vértice.

Aqui, o professor escolheu o 0 como vértice de origem.
`F. de Prioridade: 0` `Nuvem: N/A`

Como nos outros algoritmos de busca, começamos procurando o vértice mais próximo na matriz de adjacência, que no caso é o 1. Mas dessa vez temos que olhar o peso, da adjacência, que é igual a 4. Então vamos no 1, colocamos o 0 como anterior e 4 como a Distância. Por fim, antes de procurarmos o próximo vértice que faz adjacência com o 0, adicionamos o 1 na fila de prioridade. 
`F. de Prioridade: 0, 1` `Nuvem: N/A`

Obs: A fila de prioridade é de acordo com a distância em relação ao vértice de origem, ou seja, vai do mais perto ao mais distante, como do 0 ao 1 tem 4 de distância, ele entra após o 0 e se mantém lá até que seja encontrado um vértice com a distância menor. Caso seja encontrado com distância maior, ele é adicionado depois do 1, e assim segue-se até que todos os vértices e seus caminhos mais curtos em relação à origem tenham sido descobertos.

Além o 1, o 0 também faz adjacência com o vértice 7 e da origem até ele(do 0 ao 7), a distância é igual a 8. Então preenchemos a tabela e colocamos ele atrás do 1 na fila de prioridade. Para finalizar, é só colocar o 0 na nuvem.
`F. de Prioridade: 1, 7` `Nuvem: 0`

Agora o 1, ele faz adjacência com o 0, o 2 e o 7, desconsideramos o zero já que ele foi visitado. Do um ao dois, a distância é 8, mas queremos saber a distância de zero à dois, então somamos o 4 (do 0 ao 1) e o 8 (do 1 ao 2), que no caso, nos dá o valor 12, então adicionamos na tabela a distância e seu anterior. Para irmos para o sete o valor é 11, então do 0 ao 1 e do 1 ao 7, fica igual à 15 (4+11), mas já temos um caminho mais curto do 0 ao 7, então desconsideramos e não alteramos os valores do 7 na tabela. Encerramos mexendo nas filas.
`F. de Prioridade: 7, 2` `Nuvem: 0, 1`

Vamos para o 7 pois ele vem primeiro na fila. Nisso vemos que ele faz adjacência com 0, 1, 6 e 8, mas o 0 e o 1 já foram visitados e já estão na nuvem.
Vendo as adjacências, do 0 ao 6 passando pelo 7, temos os valor 9 (8+1), já do 0 ao 8 passando pelo 7, temos 15 (8+7). Já que não temos outros valores preenchidos para o 6 e o 8, adicionamos tudo à tabela e depois arrumamos a fila respeitando o peso (distância).
`F. de Prioridade: 6, 2, 8 ( O seis entra na frente, pois a distância é menor: 6(9), 2(12), 8(15) )` `Nuvem: 0, 1, 7`

Agora é só repetir isso, até que todos os caminhos tenham sido percorridos, ou seja, até que todos os vértices estejam na nuvem.

[A] = anterior | [P] = preenchido | [V] = vazio | [N] = n° do vértice do anterior

Próximo vértice: 6
Adjacências: 5, 7[A] e 8
Peso partindo do 0: 5 = 11 | 8 = 15
Tabela: 5[V] = 11 = preencher tabela | 8[P] = [6]15 < 15[7] = é igual, não é necessário alterar
`F. de Prioridade: 5, 2, 8` `Nuvem: 0, 1, 7, 6`

Próximo vértice: 5
Adjacências: 2, 3, 4 e 6[A]
Peso partindo do 0: 2 = 15 | 3 = 25 | 4 = 21
Tabela: 2[P] = [5]15 < 12[1] = 15 é maior, então, não altera | 3[V] = 25 = preencher tabela | 4[v] = 21 = preencher tabela
`F. de Prioridade: 2, 8, 4, 3` `Nuvem: 0, 1, 7, 6, 5`

Próximo vértice: 2
Adjacências: 1[A], 3, 5 e 8
Peso partindo do 0: 3 = 19 | 5 = 16 | 8 = 14
Tabela: 3[P] = [2]19 < 25[5] = 19 é menor, então alteramos | 5[P] = [2]16 < 11[6] = 16 é maior, então, não altera | 8[P] = [2]14 < 15[7] = 14 é menor, então alteramos
`F. de Prioridade: 8, 3, 4` `Nuvem: 0, 1, 7, 6, 5, 2`

Próximo vértice: 8
Adjacências: 2[A], 6 e 7
Peso partindo do 0: N/A
Tabela: Todos os vértices já tiveram suas adjacência exploradas e estão na nuvem.
`F. de Prioridade: 3, 4` `Nuvem: 0, 1, 7, 6, 5, 2, 8`

Próximo vértice: 3
Adjacências: 2[A], 4 e 5
Peso partindo do 0: 4 = 28
Tabela: 4[P] = [3]28 < 21[5] = 28 é maior, então, não altera
`F. de Prioridade: 4` `Nuvem: 0, 1, 7, 6, 5, 2, 8, 3`

Próximo vértice: 4
Adjacências: 3 e 5[A]
Peso partindo do 0: N/A
Tabela: Todos os vértices já estão na nuvem.
`F. de Prioridade: N/A` `Nuvem: 0, 1, 7, 6, 5, 2, 8, 3, 4`

<table align="center" border="1" cellpadding="5" cellspacing="0" width="500">
    <tr>
        <td bgcolor="#292928" align="center"><b></b></td>
        <td bgcolor="#292928" align="center"><b>Distância</b></td>
        <td bgcolor="#292928" align="center"><b>Anterior</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>0</b></td>
        <td align="center"><b>0</b></td>
        <td align="center"><b>-1</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>1</b></td>
        <td align="center"><b>4</b></td>
        <td align="center"><b>0</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>2</b></td>
        <td align="center"><b>12</b></td>
        <td align="center"><b>1</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>3</b></td>
        <td align="center"><b>19</b></td>
        <td align="center"><b>2</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>4</b></td>
        <td align="center"><b>21</b></td>
        <td align="center"><b>5</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>5</b></td>
        <td align="center"><b>11</b></td>
        <td align="center"><b>6</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>6</b></td>
        <td align="center"><b>9</b></td>
        <td align="center"><b>7</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>7</b></td>
        <td align="center"><b>8</b></td>
        <td align="center"><b>0</b></td>
    </tr>
    <tr>
        <td bgcolor="#292928" align="center"><b>8</b></td>
        <td align="center"><b>14</b></td>
        <td align="center"><b>2</b></td>
    </tr>
</table>
<br>
