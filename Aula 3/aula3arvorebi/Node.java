package aula3arvorebi;

public class Node {
    int x;
    Node esq;
    Node dir;
    
    public Node(int valor){
        x = valor;
        esq = dir = null;
    }
    
    //Adiciona nós com seus valores atribuidos
    public void add(int valor){
        if(valor > x){
            if(dir!=null)dir.add(valor);
            else dir = new Node(valor);
        }else{
            if(esq!=null)esq.add(valor);
            else esq = new Node(valor);
        }
    }

    //Remove apenas nós folhas
    public void removeF(int valor, Node pai){
        
        if(valor < x) esq.removeF(valor, this);
        else if(valor > x) dir.removeF(valor, this);
        else if(valor == x){
            if(esq==null && dir==null){
                if(pai.esq==this)pai.esq = null;
                else pai.dir = null;
                System.out.println("Sucesso: Valor removido com sucesso!");
            }else{
                System.out.println("Erro ao remover: Seu valor nao e uma folha!");
            }
        }
    }
    
    //Remove nós (Enari pediu)
    public void remove(int valor, Node pai){
        
        if(valor < x) esq.remove(valor, this);
        else if(valor > x) dir.remove(valor, this);
        else if(valor == x){
            if(esq==null && dir!=null) {
                if(pai.esq==this)pai.esq = dir;
                else pai.dir = dir;
            }
            if(esq!=null && dir==null) {
                if(pai.esq==this)pai.esq = esq;
                else pai.dir = esq;
            }
            if(esq==null && dir==null) {
                if(pai.esq==this)pai.esq = null;
                else pai.dir = null;
            }
            if(esq!=null && dir!=null) x = dir.valorMnr(this);
            System.out.println("Valor removido com sucesso!");
            
            return;
        }
    }
    
    //Recursividade do "remove"
    public int valorMnr(Node pai){
        int n = 0;
        
        if(esq==null) {
            n = x;
            if(pai.dir==this)pai.dir = dir;
            else if(dir!=null)pai.esq = dir;
            else if(dir==null)pai.esq = null;
        }
        if(esq!=null) n += esq.valorMnr(this);
        
        return n;
    }
    
    public void showPre(){
        System.out.print(x + ", ");
        if(esq!=null) esq.showPre();
        if(dir!=null) dir.showPre();
    }
    
    public void showPos(){
        if(esq!=null) esq.showPos();
        if(dir!=null) dir.showPos();
        System.out.print(x + ", ");
    }
    
    public void showIn(){
        if(esq!=null) esq.showIn();
        System.out.print(x+ ", ");
        if(dir!=null) dir.showIn();
    }
    
    //Ex de uso do this
    public void exThis(Node pai){
        if(esq!=null) esq.exThis(this);
        System.out.print(pai.x +"r - " +x+ ", ");
        if(dir!=null) dir.exThis(this);
    }
    
    //Quantidade de nós da árvore
    public int size(){
        int e = 0, d = 0;
        
        if(esq!=null) e = esq.size();
        if(dir!=null) d = dir.size();
        
        return 1 + e + d;
    }
    
    //Soma total da árvore
    public int sum(){
        int s = 0;
        
        if(esq!=null) s += esq.sum();
        if(dir!=null) s += dir.sum();
        
        return x + s;
    }
    
    //Ex 1
    public int folhas(){
        int folha = 0;
        
        if(esq!=null) folha += esq.folhas();
        if(dir!=null) folha += dir.folhas();
        if(esq==null && dir==null) folha = 1;
        
        return folha;
    }

    //Ex 2
    public int noNFolha(){
        int noE = 0, noD = 0;
        
        if(esq!=null) noE += esq.noNFolha();
        if(dir!=null) noD += dir.noNFolha();
        if(esq==null && dir==null) return 0;
        
        return 1 + noE + noD;
    }
    
    //Ex 3
    public int somaFolhas(){
        int somaE = 0, somaD = 0, folha = 0;
        
        if(esq!=null) somaE += esq.somaFolhas();
        if(dir!=null) somaD += dir.somaFolhas();
        if(esq==null && dir==null) folha = x;
        
        return folha + somaE + somaD;
    }
    
    //Ex 4
    public int somaNFolhas(){
        int somaE = 0, somaD = 0;
        
        if(esq!=null) somaE += esq.somaNFolhas();
        if(dir!=null) somaD += dir.somaNFolhas();
        if(esq==null && dir==null) return 0;
        
        return x + somaE + somaD;
    }
    
    //Ex 5
    public int maior(){
        int vM = 0;
        
        if(dir!=null) vM += dir.maior();
        if(dir==null) vM = x;
        
        return vM;
    }
    
    //Ex 6
    public int menor(){
        int vM = 0;
        
        if(esq!=null) vM += esq.menor();
        if(esq==null) vM = x;
        
        return vM;
    }
    
    //Ex 7
    public int altura(){
        int altEsq = 0, altDir = 0;
        
        if(esq!=null) altEsq = esq.altura();
        if(dir!=null) altDir = dir.altura();
        
        return 1 + Math.max(altEsq, altDir);
    }
    
    //Ex 8
    public int nos(int valor){
        int qtd = 0;
        
        if(valor==1) return 1;
        if(esq!=null) qtd += esq.nos(valor-1);
        if(dir!=null) qtd += dir.nos(valor-1);
        
        return qtd;
    }
    
    //Ex 9
    public boolean estBi(){
        
        boolean bin = true;
        
        if(esq!=null && dir==null) return false;
        if(esq==null && dir!=null) return false;
        if(esq!=null) bin = esq.estBi();
        if(dir!=null) bin = dir.estBi();
        
        return bin;
    }
    
    //Ex 10
    public void intValor(int V1, int V2){
        
        if(esq!=null) esq.intValor(V1, V2);
        if(x>V1 && x<V2) System.out.print(x+ ", ");
        if(dir!=null) dir.intValor(V1, V2);
    }
    
    //Ex 11
    public int umFilho(){
        int qtd = 0;
        
        if(esq!=null && dir==null) qtd = 1;
        if(esq==null && dir!=null) qtd = 1;
        if(esq!=null) qtd += esq.umFilho();
        if(dir!=null) qtd += dir.umFilho();
        
        return qtd;
    }
    
    //Ex 12
    public int pares(){
        int qtd = 0;
        
        if(x%2 == 0)qtd = 1;
        if(esq!=null) qtd += esq.pares();
        if(dir!=null) qtd += dir.pares();
        
        return qtd;
    }
    
    //Ex 13
    public int media(int valor, int qtd){
        return valor/qtd;
    }
    
    //Ex 14
    public int rptd(int v){
        int qtd = 0;
        
        if(v == x) qtd = 1;
        if(esq!=null) qtd += esq.rptd(v);
        if(dir!=null) qtd += dir.rptd(v);
        
        return qtd;
    }
    
    //Ex 15
    public int nivelX(int v, int nivel){
        int n = 0;
        
        if(v > x) n = dir.nivelX(v, nivel+1);
        if(v < x) n = esq.nivelX(v, nivel+1);
        if(v == x) return n = nivel;
        
        return n;
    }
    
    //Ex 16
    public int somaNvl(int v, int nivel){
        int soma = 0;
        
        if(v == nivel) return x;
        if(esq!=null) soma += esq.somaNvl(v, nivel + 1);
        if(dir!=null) soma += dir.somaNvl(v, nivel + 1);
        
        return soma;
    }
    
    //Ex 17
    public int doisFi(){

        int n = 0;
        
        if(esq!=null) n += esq.doisFi();
        if(dir!=null) n += dir.doisFi();
        if(esq!=null && dir!=null) n += 1;
        
        return n;
    }

    //Ex 18
    public boolean degen(){

        boolean degen = true;

        if(dir!=null && esq!=null) return false;
        if(dir!=null) degen = dir.degen();
        if(esq!=null) degen = esq.degen();

        return degen;
    }

    //Ex 19
    public void maiorX(int valor){

        if(esq!=null) esq.maiorX(valor);
        if(valor<x) System.out.print(x+ ", ");
        if (dir!=null) dir.maiorX(valor);

    }

    //Ex 20
    public boolean sumEqual(Node pai){
        boolean Equal = false;
        
        if(esq==null && dir==null) Equal  = true;
        else if(esq.sum() == dir.sum()) Equal  = true;

        return Equal;
    }

    //Ex 21
    public int balanc(){
        int hd = 1, he = 1, fb;

        if(esq!=null) he += esq.altura();
        if(dir!=null) hd += dir.altura();

        fb = hd - he;

        return fb;
    }

    //Ex 22
    public int xPai (Node pai, int valor){
        int n = -9999999;

        if(valor<x && esq!=null) n = esq.xPai(this, valor);
        else if(valor>x && dir!=null) n = dir.xPai(this, valor);
        else if(valor==x && pai!=this) n = pai.x;
        
        return n;
    }

    //Ex 23
    public int folhaImp(){
        int n = 0;

        if(esq!=null) n += esq.folhaImp();
        if(dir!=null) n += dir.folhaImp();
        if(esq==null && dir==null)
            if(x%2 != 0) n += 1;

        return n;
    }

    //Ex 24
    public int umNull(){
        int n = 0;

        if(esq!=null) n += esq.umNull();
        if(dir!=null) n += dir.umNull();
        if(esq==null && dir!=null) n += 1;
        else if(esq!=null && dir==null) n += 1;

        return n;
    }

    //Ex 25
    public void abaixoN(int valor, int nivel){
        
        if(esq!=null) esq.abaixoN(valor, nivel+1);
        if(nivel>valor) System.out.print(x+ ", ");
        if(dir!=null) dir.abaixoN(valor, nivel+1);

    }

    //Ex 26
    public Node msmPai(int n, Node pai){
        Node p = null;
        
        if(n<x && esq!=null) p = esq.msmPai(n, this);
        else if(n>x && dir!=null) p = dir.msmPai(n, this);
        else if(n==x) p = pai;
        
        return p;
    }

    //Ex 27
    public int difMM(){
        return this.maior() - this.menor();
    }

    //Ex 28
    public boolean arvCheia(int nivel, int altura){
        boolean cheia = true;
        
        if(esq==null && dir==null)
            if(nivel != altura) return false;
            else return true;

        if(esq==null && dir!=null) return false;
        else if(esq!=null && dir==null) return false;

        if(esq!=null) cheia = esq.arvCheia(nivel+1, altura);
        if(dir!=null) cheia = dir.arvCheia(nivel+1, altura);

        return cheia;
    }

    //Ex 29
    public int nParSum(int nivel){
        int s = 0;

        if(nivel%2 == 0) s += x;
        if(esq!=null) s += esq.nParSum(nivel+1);
        if(dir!=null) s += dir.nParSum(nivel+1);
        
        return s;
    }

    //Ex 30
    public boolean caminhoSum(int n){
        boolean t = false;

        if(esq==null && dir==null) return x == n;

        if(esq!=null && !t) t = esq.caminhoSum(n - x);
        if(dir!=null && !t) t = dir.caminhoSum(n - x);

        return t;
    }

}