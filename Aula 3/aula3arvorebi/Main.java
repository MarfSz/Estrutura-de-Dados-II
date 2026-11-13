package aula3arvorebi;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        BTree a = new BTree();
        
        a.add(50);
        a.add(30);
        a.add(80);
        a.add(78); // Nó folha
        /*a.add(80);
        a.add(80);
        a.add(80);*/
        a.add(89);
        a.add(87);
        a.add(85);
        a.add(86); // Nó folha
        a.add(90);
        a.add(92);
        a.add(100);
        /*a.add(100);
        a.add(100);
        a.add(100);
        a.add(100);
        a.add(100);*/
        a.add(110); // Nó folha
        a.add(35);
        a.add(37); // Nó folha
        a.add(25); 
        a.add(20); // Nó folha
        a.add(27); // Nó folha
        
        //System.out.println("1 - Nos folhas: " +a.folhas());
        //System.out.println("2 - Nos nao-folhas: " +a.noNFolha());
        //System.out.println("3 - Soma das folhas: " +a.somaFolhas());
        //System.out.println("4 - Soma dos nao-folhas: " +a.somaNFolhas());
        //System.out.println("5 - Maior valor: " +a.maior());
        //System.out.println("6 - Menor valor: " +a.menor());
        //System.out.println("7 - Altura: " +a.altura());
        //System.out.println("Digite o nivel que deseja saber a quantia de nos: ");
        //int valor1 = sc.nextInt();
        //System.out.println("8 - Quantia de nos no " + valor1 + " nivel: " +a.nos(valor1));
        //System.out.println("9 - A arvore e estritamente binaria? " +a.estBi());
        //System.out.println("Digite dois numeros inteiros como parametros para ver os valores entre eles: ");
        //int V1 = sc.nextInt();
        //int V2 = sc.nextInt();
        //System.out.println("10 - Veja os valores entre " +V1+ " e " +V2+ ":" );
        //a.intValor(V1, V2);
        //System.out.println("");
        //System.out.println("11 - Nos que tem um filho: " +a.umFilho());
        //System.out.println("12 - Nos que tem um valor par: " +a.pares());
        //System.out.println("13 - Media aritmetica dos valores da arvore: " +a.media());
        //System.out.println("Digite um valor e veja quantas vezes ele se repete:");
        //int valor2 = sc.nextInt();
        //System.out.println("14 - Vezes que o " +valor2+ " se repete: " +a.rptd(valor2));
        //System.out.println("Digite um valor e veja em que nivel ele esta:");
        //int valor3 = sc.nextInt();
        //System.out.println("15 - O valor " +valor3+ " esta no nivel: " +a.nivelX(valor3));
        //System.out.println("Digite um valor correspondente a um nivel e veja a soma de todos os nos nele:");
        //int valor4 = sc.nextInt();
        //System.out.println("16 - A soma de todos os nos no nivel " +valor4+ " e igual a: " +a.somaNvl(valor4));
        //System.out.println("17 - Quantidade de nos que tem dois filhos: " +a.doisFi());
        //System.out.println("18 - A arvore e degenerada? " +a.degen());
        //System.out.println("Digite um numero e veja todos valores que sao maiores que ele: ");
        //int valor5 = sc.nextInt();
        //System.out.println("19 - Veja: ");
        //a.maiorX(valor5);
        //System.out.println("20 - A soma da sub arvore direita e igual a da esquerda? " +a.sumEqual());
        //System.out.println("21 - Fator de balanceamento da raiz: " +a.balanc());
        //System.out.println("Digite um valor presente em um no e veja o valor do pai dele: ");
        //int valor6 = sc.nextInt();
        //System.out.println("22  - Valor do pai de " +valor6+ ": " +a.xPai(valor6));
        //System.out.println("23 - Quantidade de nos folhas que armazenam numeros impares: " +a.folhaImp());
        //System.out.println("24 - Quantidade de nos com um filho nulo: " +a.umNull());
        //System.out.println("Digite um numero referente a um nivel e veja todos os valores abaixo desse nivel: ");
        //int valor7 = sc.nextInt();
        //System.out.println("25 - Todos os valores abaixo do nivel " +valor7+  ": ");
        //a.abaixoN(valor7);
        //System.out.println("Digite dois valores e veja se os dois tem o mesmo pai: ");
        //int valor8 = sc.nextInt();
        //int valor9 = sc.nextInt();
        //System.out.println("26 - Os valores " +valor8+ " e " +valor9+ " tem o mesmo pai? " +a.msmPai(valor8, valor9));
        //System.out.println("27 - Diferença de valor entre o maior e menor numero armazenado na arvore: " +a.difMM());
        //System.out.println("28 - Essa arvore e uma arvore cheia? " +a.arvCheia());
        //System.out.println("29 - Soma de todos os valores que estao em um nivel par: "  +a.nParSum());
        //System.out.println("Digite um numero e veja se e igual a soma de um caminho ate um no folha: ");
        //int valor10 = sc.nextInt();
        //System.out.println("30 - O valor " +valor10+ " corresponde a soma do caminho ate um no folha? " +a.caminhoSum(valor10));

        //a.remove(80);

        sc.close();
    }
}
