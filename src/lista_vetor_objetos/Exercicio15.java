package lista_vetor_objetos;

public class Exercicio15 {
    static int contarNaFaixa(ContaBancaria contas[],double minimo, double maximo){
        int contagem = 0;
        for(int i = 0; i < contas.length; i++){
            if(contas[i].getSaldo()>= minimo && contas[i].getSaldo()<= maximo){
                contagem++;
            }
        }
        System.out.printf("Saldo entre R$ %.2f e R$ %.2f: %d conta(s)\n",minimo,maximo,contagem);
        return contagem;
    }
    public static void main(){
        ContaBancaria contas[] = {
            new ContaBancaria("José Almeida", 101, 10011, 500),
            new ContaBancaria("Francisca Lima", 201, 10022, 1200),
            new ContaBancaria("Raimundo Costa", 102, 20011, 300),
            new ContaBancaria("Valéria Nunes", 301, 30011, 150)
        };
        contarNaFaixa(contas, 300, 1000);
        contarNaFaixa(contas, 1000, 2000);
        contarNaFaixa(contas, 2000, 5000);
    }
}
