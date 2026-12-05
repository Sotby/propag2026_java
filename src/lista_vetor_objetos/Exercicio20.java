package lista_vetor_objetos;

public class Exercicio20 {
    static int buscarPorConta(ContaBancaria contas[], int conta){
        for(int i = 0; i < contas.length; i++){
            if(contas[i].getConta() == conta){
                return i;
            }
        }
        return -1;
    }
    static void transferirPorNumero(ContaBancaria contas[],int origem, int destino, double valor){
        int o = buscarPorConta(contas, origem);
        int d = buscarPorConta(contas, destino);
        if(o != -1 && d != -1){
            contas[o].transferir(contas[d], valor);
        } else {
            System.err.println("Conta não encontrada!");
        }
    }
    public static void main(){
        ContaBancaria contas[] = {
            new ContaBancaria("José Almeida", 101, 10011, 500),
            new ContaBancaria("Francisca Lima", 201, 10022, 1200),
            new ContaBancaria("Raimundo Costa", 102, 20011, 300),
        };
        transferirPorNumero(contas, 10022, 20011, 200);
        transferirPorNumero(contas, 99999, 10011, 50);
        for(int i = 0; i < contas.length; i++){
            System.out.printf("| %-6d | %-20s | R$ %-5.2f |\n",contas[i].getConta(),contas[i].getTitular(),contas[i].getSaldo());
        }
    }
}
