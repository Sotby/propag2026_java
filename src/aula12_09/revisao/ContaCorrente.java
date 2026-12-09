package aula12_09.revisao;

public class ContaCorrente extends ContaBancaria {
    private double limite;
    ContaCorrente(String titular, int conta, double limite){
        super(titular,conta);
        if(setLimite(limite) == 1){
            throw new IllegalArgumentException("Limite inválido");
        }
    }
    ContaCorrente(String titular, int conta, double limite,double saldo){
        super(titular,conta,saldo);
        if(setLimite(limite) == 1){
            throw new IllegalArgumentException("Limite inválido");
        }
    }
    public double getLimite(){
        return limite;
    }
    public int setLimite(double limite){
        if(limite < 0){
            return 1;
        }
        this.limite = limite;
        return 0;
    }
    @Override
    public int saque(double valor){
        if(valor < 0 || valor > this.saldo + this.limite){
            return 1;
        }
        this.saldo-=valor;
        return 0;
    }
    @Override
    public String toString(){
        return super.toString()+"Limite: "+this.limite+"\n";
    }
}
