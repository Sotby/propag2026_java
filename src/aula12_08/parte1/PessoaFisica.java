package aula12_08.parte1;

public class PessoaFisica  extends Contribuinte{
    private String cpf;
    PessoaFisica(String nome, double rendimento, String CPF){
        super(nome,rendimento);
        if(setCPF(CPF) == 1){
            throw new IllegalArgumentException("CPF inválido!");
        }
    }
    public int setCPF(String CPF){
        CPF=CPF.replaceAll("[^0-9]","");
        if(CPF.isBlank()){
            return 1;
        }
        if(CPF.length() != 11){
            return 1;
        }
        this.cpf = CPF;
        return 0;
    }
    public String getCPF(){
        return cpf;
    }
    @Override
    public double calcularImposto(){
        return this.rendimentos * 0.12;
    }
    @Override
    public String toString(){
        return super.toString()+"\nPessoaFisica [cpf = "+cpf+" ]";
    }

}
