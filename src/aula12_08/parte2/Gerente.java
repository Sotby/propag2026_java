package aula12_08.parte2;

public class Gerente extends Funcionario {
    private String setor;
    Gerente(String nome, String cpf, double salario, String setor){
        super(nome,cpf,salario);
        if(setSetor(setor) == 1){
            throw new IllegalArgumentException("Setor inválido!");
        }
    }
    public String getSetor(){
        return this.setor;
    }
    public int setSetor(String setor){
        if(setor.isBlank()){
            return 1;
        }
        this.setor = setor;
        return 0;
    }
    @Override
    public int aumentarSalario(double percentual){
        this.salario*=1.25;
        return 0;
    }
    @Override
    public String toString(){
        return super.toString()+"Setor: "+setor+"\n";
    }
}
