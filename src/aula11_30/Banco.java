package aula11_30;
public class Banco{
    public static void main(){
        ContaBancaria conta = new ContaBancaria("Titular","Agencia","Conta");
        conta.deposito(800);
        conta.saque(300);
        if(conta.setTitular(" ") == 1){
            System.err.println("Titular inválido!");
        };
        System.out.printf("Titular: %s\nAgência: %s\nConta: %s\nSaldo: R$ %.2f",conta.getTitular(),conta.getAgencia(),conta.getConta(),conta.getSaldo());
    }
}
