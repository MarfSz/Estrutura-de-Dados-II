package aula3arvorebi;

public class BTree {
    Node raiz;
    
    public BTree(){
        raiz = null;
    }
    
    public void add(int valor){
        if(raiz!=null)raiz.add(valor);
        else raiz = new Node(valor);
    }
    
    public void removeF(int valor){
        if(raiz!=null)raiz.removeF(valor, raiz);
    }
    
    public void remove(int valor){
        if(raiz!=null)raiz.remove(valor, raiz);
    }
    
    public void showPre(){
        if(raiz!=null) raiz.showPre();
    } 
    
    public void showPos(){
        if(raiz!=null) raiz.showPos();
    }
    
    public void showIn(){
        if(raiz!=null) raiz.showIn();
    }
    
    public void exThis(){
        if(raiz!=null) raiz.exThis(raiz);
    }
    
    public int size(){
        if(raiz!=null) return raiz.size();
        else return 0;
    }
    
    public int sum(){
        if(raiz!=null) return raiz.sum();
        else return 0; 
    }
    
    public int folhas(){
        if(raiz!=null) return raiz.folhas();
        else return 0;
    }
    
    public int noNFolha(){
        if(raiz!=null) return raiz.noNFolha();
        else return 0;
    }
    
    public int somaFolhas(){
        if(raiz!=null) return raiz.somaFolhas();
        else return 0;
    }
    
    public int somaNFolhas(){
        if(raiz!=null) return raiz.somaNFolhas();
        else return 0;
    }
    
    public int maior(){
        if(raiz!=null) return raiz.maior();
        else return -9999999;
    }
    
    public int menor(){
        if(raiz!=null) return raiz.menor();
        else return -9999999;
    }
    
    public int altura(){
        if(raiz!=null) return raiz.altura();
        else return 0;
    }
    
    public int nos(int valor){
        if(raiz!=null) return raiz.nos(valor);
        else return 0;
    }
    
    public boolean estBi(){
        if(raiz!=null) return raiz.estBi();
        else return false;
    }
    
    public void intValor(int V1, int V2){
        if(raiz!=null) raiz.intValor(V1, V2);
        else System.out.print("Erro: A arvore esta vazia!");
    }
    
    public int umFilho(){
        if(raiz!=null) return raiz.umFilho();
        else return 0;
    }
    
    public int pares(){
        if(raiz!=null) return raiz.pares();
        else return 0;
    }
    
    public int media(){
        if(raiz!=null) return raiz.media(raiz.sum(), raiz.size());
        else return 0;
    }
    
    public int rptd(int v){
        if(raiz!=null) return raiz.rptd(v);
        else return 0;
    }
    
    public int nivelX(int v){
        if(raiz!=null) return raiz.nivelX(v, 1);
        else return -1;
    }
    
    public int somaNvl(int v){
        if(raiz!=null) return raiz.somaNvl(v, 1);
        else return 0;
    }
    
    public int doisFi(){
        if(raiz!=null) return raiz.doisFi();
        else return 0;
    }
    
    public boolean degen(){
        if(raiz!=null) return raiz.degen();
        else return false;
    }

    public void maiorX(int valor){
        if(raiz!=null) raiz.maiorX(valor);
        else System.out.println("Erro: A arvore esta vazia!");
    }

    public boolean sumEqual(){
        if(raiz!=null) return raiz.sumEqual(raiz);
        else return true;
    }

    public int balanc(){
        if(raiz!=null) return raiz.balanc();
        else return 0;
    }

    public int xPai(int valor){
        if(raiz!=null) return raiz.xPai(raiz, valor);
        else return -9999999;
    }

    public int folhaImp(){
        if(raiz!=null) return raiz.folhaImp();
        else return 0;
    }

    public int umNull(){
        if(raiz!=null) return raiz.umNull();
        return 0;
    }

    public void abaixoN(int valor){
        if(raiz!=null) raiz.abaixoN(valor, 1);
        else System.out.println("Erro: Arvore vazia!");
    }

    public boolean msmPai(int V1, int V2){
        if (raiz!=null) 
            if(raiz.msmPai(V1, raiz).equals(raiz.msmPai(V2, raiz))) return true;
            else return false;
        else return false;
    }

    public int difMM(){
        if(raiz.size()<2) return 0;
        else return raiz.difMM(); 
    }

    public boolean arvCheia(){
        if(raiz!=null) return raiz.arvCheia(1, raiz.altura());
        else return false;
    }

    public int nParSum(){
        if(raiz!=null) return raiz.nParSum(1);
        else return 0;
    }

    public boolean caminhoSum(int n){
        if(raiz!=null) return raiz.caminhoSum(n);
        else return false;
    }
}