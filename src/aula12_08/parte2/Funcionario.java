package aula12_08.parte2;

public class Funcionario {
    private String nome;
    private String CPF;
    protected double salario;
    Funcionario(String nome, String cpf, double salario){
        if(setNome(nome) == 1){
             
        }
        if(setCPF(cpf) == 1){
            throw new IllegalArgumentException("CPF inválido");
        }
        if(setSalario(salario) == 1){
            throw new IllegalArgumentException("Salario inválido");
        }
    }
    public String getNome() {
        return nome;
    }
    public String getCPF() {
        return CPF;
    }
    public double getSalario() {
        return salario;
    }
    public int setNome(String nome){
        if(nome.isBlank()){
            return 1;
        }
        this.nome = nome;
        return 0;
    }
    public int setCPF(String cpf){
        cpf = cpf.replaceAll("[^0-9]","");
        if(cpf.isBlank()){
            return 1;
        }
        if(cpf.length() != 11){
            return 1;
        }
        this.CPF = cpf;
        return 0;
    }
    public int setSalario(double salario){
        if(salario<=0){
            return 1;
        }
        this.salario = salario;
        return 0;
    }
    public void exibirDados(){
        String cpf_formatado = this.CPF.substring(0,3)+"."+this.CPF.substring(3,6)+"."+this.CPF.substring(6,9)+"-"+this.CPF.substring(9,11);
        System.out.printf("| %-20s | %-20s | %5.2f |\n",cpf_formatado,this.getNome(),this.getSalario());
    }
    public int aumentarSalario(double percentual){
        this.salario*=1.10;
        return 0;
    }
    public String toString(){
        return "Nome: "+nome+"\nCPF: "+CPF+"\nSalario: R$ "+salario+"\n";
    }
}
