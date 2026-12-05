package lista_vetor_objetos;

public class Exercicio17 {
    public static void main(){
        Aluno alunos[] = {
            new Aluno("Luiz", 8, 9),
            new Aluno("Patrícia", 5, 6),
            new Aluno("Severino", 7, 7.5),
            new Aluno("Jackson",9.5,8.5)
        };
        int t = alunos.length;
        for(int i = 0; i < t; i++){
            for(int j = 0; j < (t-1)-i; j++){
                if(alunos[j].calcularMedia() < alunos[j+1].calcularMedia()){
                    Aluno temp = alunos[j];
                    alunos[j] = alunos[j+1];
                    alunos[j+1] = temp; 
                }
            }
        }
        System.out.println("Ranking: ");
        for(int i = 0; i < t; i++){
            System.out.printf("%dº %-20s | %2.2f\n",i+1,alunos[i].getNome(),alunos[i].calcularMedia());
        }
    }
}
