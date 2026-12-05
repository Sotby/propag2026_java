package lista_vetor_objetos;

public class Exercicio09 {
    public static void main(){
        ContaBancaria contas[] = {
            new ContaBancaria("José Almeida", 101, 10011, 500),
            new ContaBancaria("Francisca Lima", 201, 10022, 1200),
            new ContaBancaria("Raimundo Costa", 102, 20011, 300),
            new ContaBancaria("Valéria Nunes", 301, 30011, 150)
        };
        for(int i = 0; i < contas.length;i++){
            if(contas[i].getSaldo()<500){
                contas[i].deposito(100);
            }
            System.out.printf("%-20s | %.2f\n",contas[i].getTitular(),contas[i].getSaldo());
        }
    }
}
