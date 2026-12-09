package aula12_08.parte2;

public class Assistente extends Funcionario {
    private double adicional;
    Assistente(String nome, String CPF, double salario, double adicional){
        super(nome,CPF,salario);
        if(setAdicional(adicional) == 1){
            throw new IllegalArgumentException("Adicional Inválido!");
        }
    }
    public double getAdicional(){
        return adicional;
    }
    public int setAdicional(double adicional){
        if(adicional<=0){
            return 1;
        }
        this.adicional = adicional;
        return 0;
    }
    @Override
    public int aumentarSalario(double percentual){
        this.salario*=1.15;
        return 0;
    }
    @Override
    public String toString(){
        return super.toString()+"Adicional: "+adicional+"\n";
    }
}
