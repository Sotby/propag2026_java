package aula12_02;

public class Produto {
    private int ID;
    private String nome;
    private double preco;
    private int estoque;
    Produto(int id, String nome){
        this(id,nome,0,0);
    }
    Produto(int id, String nome, double preco){
        this(id,nome,preco,0);
    }
    Produto(int id, String nome, double preco, int estoque){
        this.ID = id;
        this.nome = nome;
        if(setPreco(preco) == 1){
            this.preco = 0;
        };
        if(addEstoque(estoque) == 1){
            this.estoque = 0;
        }
    }
    public int getID(){
        return ID;
    }
    public String getNome(){
        return nome;
    }
    public double getPreco(){
        return preco;
    }
    public int getEstoque(){
        return estoque;
    }
    public void exibir(){
        System.out.printf("| %-3d | %-20s | %-5.2f | %-10d |\n",this.ID,this.nome,this.preco,this.estoque);
    }
    public int setNome(String nome){
        if(nome.isBlank()){
            return 1;
        }
        this.nome = nome;
        return 0;
    }
    public int setPreco(double preco){
        if(preco <= 0){
            return 1;
        }
        this.preco = preco;
        return 0;
    }
    public int addEstoque(int valor){
        if(valor <= 0){
            return 1;
        }
        this.estoque+=valor;
        return 0;
    }
    public int rmEstoque(int valor){
        if(valor <= 0){
            return 1;
        }
        if(valor > this.estoque){
            return 2;
        }
        this.estoque-=valor;
        return 0;
    }
}
