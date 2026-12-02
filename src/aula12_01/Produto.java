package aula12_01;

public class Produto {
    private int ID;
    private String nome;
    private double preco;
    private int estoque;

    Produto(int id, String nome){
        this(id,nome,0,0);
    }
    Produto(int id, String nome, double valor){
        this(id,nome,valor,0);
    }
    Produto(int id, String nome, double valor, int estoque){
        this.ID = id;
        this.nome = nome;
        if(setPreco(valor) != 0){
            this.preco = 0;
        };
        if(adicionarEstoque(estoque) != 0){
            this.estoque = 0;
        };
    }
    public int getID(){
        return this.ID;
    }
    public String getNome(){
        return this.nome;
    }
    public double getPreco(){
        return this.preco;
    }
    public int getEstoque(){
        return this.estoque;
    }

    public int setNome(String nome){
        if(nome.isBlank()){
            return 1;
        }
        this.nome = nome;
        return 0;
    }
    public int setPreco(double valor){
        if(valor <= 0){
            return 1;
        }
        this.preco = valor;
        return 0;
    }
    public int adicionarEstoque(int quantia){
        if(quantia <= 0){
            return 1;
        }
        this.estoque+=quantia;
        return 0;
    }
    public int removerEstoque(int quantia){
        if(quantia <= 0){
            return 1;
        }
        if(quantia > this.estoque){
            return 2;
        }
        this.estoque-=quantia;
        return 0;
    }
}
