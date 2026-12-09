package aula12_08.parte1;

public class Contribuinte {
    private String nome;
    protected double rendimentos;
    
    Contribuinte(String nome, double rendimentos){
        if(setNome(nome) == 1){
            throw new IllegalArgumentException("Nome inválido!");
        }
        if(setRendimentos(rendimentos) == 1){
            throw new IllegalArgumentException("Rendimento inválido!");
        }
    }
    public String getNome() {
        return nome;
    }
    public double getRendimentos() {
        return rendimentos;
    }
    public int setNome(String nome) {
        if(nome.isBlank()){
            return 1;
        }
        this.nome = nome;
        return 0;
    }
    public int setRendimentos(double rendimentos) {
        if(rendimentos < 0){
            return 1;
        }
        this.rendimentos = rendimentos;
        return 0;
    }
    public double calcularImposto(){
        return 0.0;
    }
    public String toString() {
        return "Contribuinte [nome=" + nome + ", rendimentos=" + rendimentos + "]";
    }
}
