package lista_vetor_objetos;

public class Funcionario {
    private String nome;
    private double salario;
    Funcionario(String nome, double salario){
        if(setNome(nome) == 1){
            throw new IllegalArgumentException("Nome inválido");
        }
        if(setSalario(salario) == 1){
            throw new IllegalArgumentException("Salario inválido");
        }
    }
    public String getNome() {
        return nome;
    }
    public double getSalario() {
        return salario;
    }

    public int setNome(String nome) {
        if(nome.isBlank()){
            return 1;
        }
        this.nome = nome;
        return 0;
    }
    public int setSalario(double salario) {
        if(salario <=0 ){
            return 1;
        }
        this.salario = salario;
        return 0;
    }
    public int aumentarSalario(double percentual){
        if(percentual<= 0 || percentual > 30){
            System.err.println("Percentual inválido!");
            return 1;
        }
        this.salario*=(percentual+100)/100;
        return 0;
    }
    
}

