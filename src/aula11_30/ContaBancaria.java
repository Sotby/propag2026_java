package aula11_30;

public class ContaBancaria {
    private String titular;
    private String agencia; 
    private String conta;
    private double saldo;

    ContaBancaria(String titular, String agencia, String conta){
        this.titular = titular;
        this.agencia = agencia;
        this.conta = conta;
        this.saldo = 0;
    }
    
    //Retornos
    public String getTitular(){
        return this.titular;
    }
    public String getAgencia(){
        return this.agencia;
    }
    public String getConta(){
        return this.conta;
    }
    public double getSaldo(){
        return this.saldo;
    }
    //Atualizações
    public int deposito(double valor){
        if(valor <= 0){
            return 1;
        }
        this.saldo+=valor;
        return 0;
    }
    public int saque(double valor){
        if(valor <= 0){
            return 1;
        }
        if(valor > saldo){
            return 1;
        }
        this.saldo-=valor;
        return 0;
    }
    public int setTitular(String titular){
        if(titular.isBlank()){
            return 1;
        }
        this.titular = titular;
        return 0;
    }
}
