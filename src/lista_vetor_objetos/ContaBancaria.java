package lista_vetor_objetos;

public class ContaBancaria {
    private String titular;
    private int agencia;
    private int conta;
    private double saldo;
    ContaBancaria(String titular, int agencia, int conta, double depositoInicial){
        if(setTitular(titular) == 1){
            throw new IllegalArgumentException("Titular inválido!");
        }
        if(setAgencia(agencia) == 1){
            throw new IllegalArgumentException("Agencia inválida!");
        }
        if(setConta(conta) == 1){
            throw new IllegalArgumentException("Conta inválida!");
        }
        if(deposito(depositoInicial) == 1){
            throw new IllegalArgumentException("Quantia inicial inválida!");
        }
    }
    public String getTitular() {
        return titular;
    }
    public int getAgencia() {
        return agencia;
    }
    public int getConta() {
        return conta;
    }
    public double getSaldo() {
        return saldo;
    }
    public int setTitular(String titular) {
        if(titular.isBlank()){
            return 1;
        }
        this.titular = titular;
        return 0;
    }
    public int setAgencia(int agencia) {
        if(agencia <= 0){
            return 1;
        }
        this.agencia = agencia;
        return 0;
    }
    public int setConta(int conta) {
        if(conta <= 0){
            return 1;
        }
        this.conta = conta;
        return 0;
    }
    public int deposito(double saldo) {
        if(saldo < 0){
            return 1;
        }
        this.saldo+= saldo;
        return 0;
    }
    public int saque(double saldo){
        if(saldo < 0){
            return 1;
        }
        this.saldo-=saldo;
        return 0;
    }
    public int transferir(ContaBancaria destino,double valor){
        if(valor > this.saldo || valor <= 0){
            return 1;
        }
        if(this.saque(valor) == 1){
            return 1;
        }
        if(destino.deposito(valor) == 1){
            this.deposito(valor);
            return 1;
        }
        return 0;
    }
    
    
}
