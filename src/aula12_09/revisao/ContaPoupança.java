package aula12_09.revisao;

public class ContaPoupança extends ContaBancaria{
    private double rendimento;
    ContaPoupança(String titular, int conta, double rendimento){
        super(titular,conta);
        if(setRendimento(rendimento) == 1){
            throw new IllegalArgumentException("Rendimento inválido");
        }
    }
    ContaPoupança(String titular, int conta,double rendimento,double saldo){
        super(titular,conta,saldo);
        if(setRendimento(rendimento) == 1){
            throw new IllegalArgumentException("Rendimento inválido");
        }
    }
    public double getRendimento(){
        return this.rendimento;
    }
    public int setRendimento(double rendimento){
        if(rendimento < 0){
            return 1;
        }
        this.rendimento = rendimento;
        return 0;
    }
    public void calcularRendimento(){
        this.saldo*=(rendimento+100)/100;
    }
    @Override
    public String toString(){
        return super.toString()+"Rendimento: "+this.rendimento+"\n";
    }
}
