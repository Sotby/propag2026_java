package lista_vetor_objetos;

public class Exercicio13 {
    static void exibirFaixaSalarial(Funcionario funcionarios[], double minimo, double maximo){
        System.out.printf("Faixa de R$ %.2f a R$ %.2f\n",minimo,maximo);
        int contagem = 0;
        for(int i = 0; i < funcionarios.length;i++){
            if(funcionarios[i].getSalario() >=  minimo && funcionarios[i].getSalario() <=  maximo){
                System.out.printf("%-20s | R$ %-5.2f\n",funcionarios[i].getNome(),funcionarios[i].getSalario());
                contagem++;
            }
        }
        if(contagem != 0){
            System.out.printf("Encontrados: %d\n",contagem);
        } else {
            System.out.printf("Nenhum funcionário nessa faixa.\n");
        }
    }
    public static void main(){
        Funcionario funcionarios[] = {
            new Funcionario("Ricardo", 2500),
            new Funcionario("Tereza", 3200),
            new Funcionario("Josué", 4100),
            new Funcionario("Marlene", 1800)
        };
        exibirFaixaSalarial(funcionarios, 2000, 3500);
        exibirFaixaSalarial(funcionarios, 5000, 8000);
    }
}
