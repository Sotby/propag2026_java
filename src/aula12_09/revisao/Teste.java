package aula12_09.revisao;

public class Teste {
    public static void main(){
        ContaBancaria contas[] = {
            new ContaBancaria("Pedro",145,400),
            new ContaCorrente("Algusto",457,300,400),
            new ContaPoupança("Maria",712,20,100)
        };
        int t = contas.length;
        System.out.println("Antes:");
        for(int i = 0; i < t; i++){
            System.out.println(contas[i]);
        }
        System.out.println("Depois:");
        for(int i = 0; i < t; i++){
            if(contas[i] instanceof ContaPoupança){
                ContaPoupança poupança = (ContaPoupança) contas[i];
                poupança.calcularRendimento();
            }
            contas[i].saque(700);
            System.out.println(contas[i]);
        }
    }
}
