package lista_vetor_objetos;

public class Exercicio07 {
    public static void main(){
        Funcionario funcionarios[] = {
            new Funcionario("Ricardo", 2500),
            new Funcionario("Tereza", 3200),
            new Funcionario("Josué", 4100),
            new Funcionario("Marlene", 1800)
        };
        funcionarios[0].aumentarSalario(40);
        for(int i = 0; i < funcionarios.length;i++){
            System.out.printf("%-20s | R$ %-5.2f -> ",funcionarios[i].getNome(),funcionarios[i].getSalario());
            funcionarios[i].aumentarSalario(10);
            System.out.printf("R$ %-5.2f\n",funcionarios[i].getSalario());
        }
    }
}
