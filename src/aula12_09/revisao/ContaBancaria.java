package aula12_09.revisao;

public class ContaBancaria {
    private String titular;
    private int conta;
    protected double saldo;
    ContaBancaria(String titular, int conta){
        this(titular,conta,0);
    }
    ContaBancaria(String titular,int conta, double saldo){
        if(setTitular(titular) == 1){
            throw new IllegalArgumentException("Titular inválido!");
        }
        if(setConta(conta) == 1){
            throw new IllegalArgumentException("Conta inválida!");
        }
        if(deposito(saldo) == 1){
            throw new IllegalArgumentException("Saldo inicial inválido!");
        }
    }
    public String getTitular(){
        return this.titular;
    }
    public int getConta(){
        return this.conta;
    }
    public double getSaldo(){
        return this.saldo;
    }
    public int setTitular(String titular){
        if(titular.isBlank()){
            return 1;
        }
        this.titular = titular;
        return 0;
    }
    public int setConta(int conta){
        if(conta <= 0){
            return 1;
        }
        this.conta = conta;
        return 0;
    }
    public int deposito(double valor){
        if(valor < 0){
            return 1;
        }
        this.saldo+=valor;
        return 0;
    }
    public int saque(double valor){
        if(valor < 0 || valor > this.saldo){
            return 1;
        }
        this.saldo-=valor;
        return 0;
    }
    public String toString(){
        return "Titular: "+titular+"\nConta: "+conta+"\nSaldo: R$"+saldo+"\n";
    }
}
