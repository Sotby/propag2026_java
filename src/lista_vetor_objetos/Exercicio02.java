package lista_vetor_objetos;

public class Exercicio02 {
    public static void main(){
        Aluno alunos[] = {
            new Aluno("Luiz", 8, 9),
            new Aluno("Patrícia", 5, 6),
            new Aluno("Severino", 7, 7.5),
            new Aluno("Jackson",9.5,8.5)
        };
        System.out.println("Aprovados: ");
        for(int i = 0; i < alunos.length; i++){
            if(alunos[i].calcularMedia()>=7){
                System.out.printf("| %-20s | Média: %2.2f |\n",alunos[i].getNome(),alunos[i].calcularMedia());
            }
        }
    }
}
