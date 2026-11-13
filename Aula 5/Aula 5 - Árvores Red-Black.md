# Árvores Red-Black

As árvores Red-Black, também conhecidas como árvores Rubro-Negras (em PT-BR), são árvores binárias balanceadas de pesquisa.

## Critério de Balanceamento

O critério é diferente do utilizado nas árvores AVL.

> Não existe árvores Red-Black não balanceadas. Se ela é Red-Black, ela é balanceada.

Balanceamento nas árvores Red-Black busca manter a mesma distância entre a raiz e cada um dos nós folha.

## Como identificar?

### Propriedades de uma árvore Red-Black:

1. É uma árvore binária de busca.
2. Cada nó é vermelho ou preto.
3. A raíz é preta.
4. Considera-se que os NULL como folhas das árvores e eles são sempre preto.
5. Se um nó é vermelho, seu filhos são sempre pretos.
6. Todo caminho entre o nó e a raíz e qualquer um dos NULL atravessa a mesma quantiade de nós pretos. 

### Profundidade Negra de um nó (Black depth)

É a quantidade de nós pretos da raíz até aquele nó.

### Altura Negra da árvore (Black height) 

É a quantidade de nós pretos entre a raíz e as folhas NULL.

>Profundidade Negra dos nós NULL é igual à Altura Negra da árvore.

## Algoritmo de inserção em uma árvore Red-Black

Em uma árvore Red-Black, toda inserção gera um novo nó com cor vermelha.

A inserção é feita da mesma forma que foi realizada nas árvores binárias de Busca e Ordenação.

Após a inserção, é feita uma verificação se todas as propriedades de uma Árvore Red-Black são respeitadas.

No caso das propriedades não serem respeitadas, aplicam-se as seguintes operações para tornar uma árvore Red-Black:

1. Recoloração
2. Rotação
3. Rotação seguida por Recoloração

### Critérios:

1. Verifique se a árvore está vazia.
2. Se a árvore estiver vazia, insira o Novo Nó como Raíz e atribua a cor Preta a ele.
3. Se a árvore não estiver vazia, insira o Novo Nó como Folha, seguindo o mesmo procedimento das árvores binárias tradicionais e atribua a cor Vermelha a ele.
4. Se o nó Pai do Novo Nó tiver cor Preta, encerre o procedimento de inserção.
5. Se o nó Pai do Novo Nó tiver cor Vermelha, verifique a cor do nó irmão do Pai do Novo Nó.
    1. Se o irmão do Pai do Novo Nó for Preto ou NULL, realize Rotação seguido de Recoloração.
    2. Se o irmão do Pai do Novo Nó for Vermelho, realize a Recoloração.

