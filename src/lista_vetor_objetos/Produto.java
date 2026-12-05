package lista_vetor_objetos;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;
    Produto(String nome, double preco, int quantidade){
        if(setNome(nome) == 1){
            throw new IllegalArgumentException("Nome inválido");
        }
        if(setPreco(preco) == 1){
            throw new IllegalArgumentException("Preço inválido");
        }
        if(adicionarEstoque(quantidade) == 1){
            throw new IllegalArgumentException("Quantidade inserida inválida!");
        }
    }
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public int getQuantidade() {
        return quantidade;
    }

    public int setNome(String nome) {
        if(nome.isBlank()){
            return 1;
        }
        this.nome = nome;
        return 0;
    }
    public int setPreco(double preco) {
        if(preco <=0){
            return 1;
        }
        this.preco = preco;
        return 0;
    }
    public int adicionarEstoque(int estoque){
        if(estoque < 0){
            return 1;
        }
        this.quantidade+=estoque;
        return 0;
    }
    public int removerEstoque(int estoque){
        if(estoque < 0){
            return 1;
        }
        if(estoque > this.quantidade){
            return 2;
        }
        this.quantidade-=estoque;
        return 0;
    }
    public double valorTotal(){
        return preco*quantidade;
    }
    public void exibir(){
        System.out.printf("| %-20s | R$ %-5.2f | %5d un. |\n",this.nome,this.preco,this.quantidade);
    }
}
