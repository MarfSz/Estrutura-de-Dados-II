# <p align="center">Aula 6 - Estrutura de Dados</p>

## <p align="center"> ASC II </p>

<table align="center" border="1" cellpadding="5" cellspacing="0" width="500">
    <tr>
        <td bgcolor="black" align="center"><font color="white"><b>Char</b></font></td>
        <td bgcolor="black" align="center"><font color="white"><b>ASC II</b></font></td>
        <td bgcolor="black" align="center"><font color="white"><b>Binário</b></font></td>
    </tr>
    <tr>
        <td align="center"><b>null</b></td>
        <td align="center"><b>0</b></td>
        <td align="center"><b>0000 0000</b></td>
    </tr>
    <tr>
        <td align="center"><b>Enter</b></td>
        <td align="center"><b>13</b></td>
        <td align="center"><b>0000 0101</b></td>
    </tr>
    <tr>
        <td align="center"><b>Space</b></td>
        <td align="center"><b>32</b></td>
        <td align="center"><b>0010 0000</b></td>
    </tr>
    <tr>
        <td align="center"><b>A</b></td>
        <td align="center"><b>65</b></td>
        <td align="center"><b>0100 0001</b></td>
    </tr>
    <tr>
        <td align="center"><b>B</b></td>
        <td align="center"><b>66</b></td>
        <td align="center"><b>0100 0010</b></td>
    </tr>
    <tr>
        <td align="center"><b>C</b></td>
        <td align="center"><b>67</b></td>
        <td align="center"><b>0100 0011</b></td>
    </tr>
    <tr>
        <td align="center"><b>D</b></td>
        <td align="center"><b>68</b></td>
        <td align="center"><b>0100 0100</b></td>
    </tr>
    <tr>
        <td align="center"><b>...</b></td>
        <td align="center"><b>...</b></td>
        <td align="center"><b>...</b></td>
    </tr>
    <tr>
        <td align="center"><b>Z</b></td>
        <td align="center"><b>90</b></td>
        <td align="center"><b>0101 1010</b></td>
    </tr>
</table>

## 1952 - Claude Shannon & Robert Fano

Claude Shannon e Robert Fano foram dois cientistas pioneiros cujos trabalhos fundamentais ajudaram a moldar a teoria da informação e a ciência da computação moderna.

> <p align="center"> Codificação de Shannon-Fano </p>

### Como funciona o algoritmo?

- Ordenação: Liste todos os símbolos em ordem decrescente de probabilidade ou frequência.

- Divisão: Divida o grupo em dois subgrupos cujas somas das probabilidades fiquem o mais próximo possível do valor de 0,5 (metade).

- Atribuição de bits: Atribua o bit 0 para o subgrupo superior e o bit 1 para o subgrupo inferior.

- Repetição: Repita o processo recursivamente para cada subgrupo até que cada símbolo fique isolado em seu próprio nó folha.

#### Exemplo:

`Abracadabra - 11 char - 11 Bytes / 88 bits`

`A - 5/11`
`B - 2/11`
`C - 1/11`
`D - 1/11`
`R - 2/11`

(Depois a implementação na árvore)

## <p align="center"> Claude Shannon (1916–2001) </p> 

Foi um matemático, engenheiro, eletricista e criptógrafo norte-americano. Ele é amplamente conhecido como o "pai da teoria da informação" e o criador das bases da era digital.

> <p align="center"> Principais contribuições </p>

- Em sua tese de mestrado de 1937, provou que a álgebra booleana pode ser usada para simplificar e projetar circuitos de comutação elétrica (o alicerce de todos os computadores modernos).

- Publicou em 1948 o célebre artigo "A Mathematical Theory of Communication", que deu origem à Teoria da Informação e introduziu o conceito de bit como unidade de medida de dados.

- Trabalhou com criptografia durante a Segunda Guerra Mundial nos Laboratórios Bell.

## <p align="center"> Robert Fano (1917–2016) </p>

Cientista da computação e professor ítalo-americano do MIT (Instituto de Tecnologia de Massachusetts). Emigrou pros Estados Unidos fugindo das leis antijudaicas do facismo na Itália.

> <p align="center"> Principais contribuições </p>

- Foi o fundador e primeiro diretor do famoso Project MAC do MIT (1963), que impulsionou os sistemas de computação compartilhada (time-sharing).

- Desenvolveu junto com Claude Shannon a técnica de compactação de dados conhecida como Codificação Shannon-Fano (Shannon-Fano coding).

- Criou o algoritmo de Fano e derivou a desigualdade de Fano na teoria da informação.

## <p align="center">David Albert Huffman (1925–1999) </p>

Foi um cientista da computação norte-americano e um dos grandes pioneiros no campo da tecnologia da informação. Ele ficou mundialmente conhecido por criar a Codificação de Huffman (Huffman coding), um algoritmo fundamental para a compressão de dados sem perda (lossless data compression).

> <p align="center"> Codificação de Huffman </p>

O método reduz o espaço de armazenamento ao atribuir códigos binários de tamanhos variáveis aos símbolos com base na frequência de ocorrência deles. Caracteres mais comuns recebem sequências mais curtas de bits, enquanto os menos frequentes usam sequências mais longas.

### Como funciona o algoritmo?

1. Contagem de Frequência: O algoritmo lê os dados de entrada e calcula quantas vezes cada símbolo aparece.

2. Construção da Árvore Binária (Árvore de Huffman):
    - Cada símbolo é transformado em um nó inicial.
    - Os dois nós com as menores frequências são unidos para formar um novo nó pai, cujo valor é a soma das duas frequências.
    - O processo se repete até restar apenas um único nó principal (a raiz).

3. Atribuição de Códigos: A partir da raiz, define-se um padrão (por exemplo, 0 para o ramo esquerdo e 1 para o ramo direito) até chegar às folhas com os caracteres.

4. Propriedade de Prefixo: Nenhum código gerado é prefixo de outro. Isso elimina qualquer ambiguidade na hora de decodificar a sequência de bits.

