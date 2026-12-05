package lista_vetor_objetos;

public class Exercicio06 {
    static int buscaPorNome(Aluno alunos[], String nome){
        for(int i = 0; i < alunos.length; i++){
            if(alunos[i].getNome().equals(nome)){
                return i;
            }
        }
        return -1;
    }
    public static void main(){
        Aluno alunos[] = {
            new Aluno("Luiz", 8, 9),
            new Aluno("Patrícia", 5, 6),
            new Aluno("Severino", 7, 7.5),
            new Aluno("Jackson",9.5,8.5)
        };
        int pSeverino = buscaPorNome(alunos, "Severino");
        int pFernanda = buscaPorNome(alunos, "Fernanda");
        if(pSeverino != -1){
            System.out.printf("%s | Média: %.2f\n",alunos[pSeverino].getNome(),alunos[pSeverino].calcularMedia());
        } else {
            System.out.println("Severino: aluno não encontrado.");
        }
        if(pFernanda != -1){
            System.out.printf("%s | Média: %.2f\n",alunos[pFernanda].getNome(),alunos[pFernanda].calcularMedia());
        } else {
            System.out.println("Fernanda: aluno não encontrado.");
        }

    }
}
