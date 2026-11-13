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

