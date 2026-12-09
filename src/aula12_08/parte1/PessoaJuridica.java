package aula12_08.parte1;

public class PessoaJuridica  extends Contribuinte{
    private String CNPJ;
    PessoaJuridica(String nome, double rendimento, String cnpj){
        super(nome,rendimento);
        if(setCNPJ(cnpj) == 1){
            throw new IllegalArgumentException("CPF inválido!");
        }
    }
    public int setCNPJ(String CNPJ){
        CNPJ = CNPJ.replaceAll("[./-]","");
        if(CNPJ.isBlank()){
            return 1;
        }
        if(CNPJ.length() != 14){
            return 1;
        }
        this.CNPJ = CNPJ;
        return 0;
    }
    public String getCNPJ(){
        return CNPJ;
    }
    @Override
    public double calcularImposto(){
        return this.rendimentos * 0.15;
    }
    @Override
    public String toString(){
        return super.toString()+"\nPessoaJuridica [cpf = "+CNPJ+" ]";
    }

}
