package lista_vetor_objetos;

public class Exercicio12 {
    static int buscarPorConta(ContaBancaria contas[], int conta){
        for(int i = 0; i < contas.length;i++){
            if(contas[i].getConta()==conta){
                return i;
            }
        }
        return -1;
    }
    static void depositarPorNumero(ContaBancaria contas[],int conta, double valor){
        int p = buscarPorConta(contas, conta);
        if(p != -1){
            System.out.printf("Conta %d encontrada na posição %d.\n",conta,p);
            contas[p].deposito(valor);
            System.out.printf("%-20s | %.2f\n",contas[p].getTitular(),contas[p].getSaldo());
        } else {
            System.out.printf("Conta %d não encontrada.\n",conta);
        }
    }
    public static void main(){
        ContaBancaria contas[] = {
            new ContaBancaria("José Almeida", 101, 10011, 500),
            new ContaBancaria("Francisca Lima", 201, 10022, 1200),
            new ContaBancaria("Raimundo Costa", 102, 20011, 300),
            new ContaBancaria("Valéria Nunes", 301, 30011, 150)
        };
        depositarPorNumero(contas, 20011, 250);
        depositarPorNumero(contas, 55555, 100);
    }
}
