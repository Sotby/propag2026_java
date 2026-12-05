package lista_vetor_objetos;

public class Exercicio05 {
    public static void main(){
        Livro livros[] = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.9),
            new Livro("Java: Como Programar", "Deitel", 289),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.9),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.5),
            new Livro("Lógica de Programação", "Forbellone", 89.9)
        };
        int contagem = 0;
        for(int i = 0; i < livros.length; i++){
            if(livros[i].getPreco()>50){
                contagem++;
            }
        }
        System.out.printf("Livros acima de R$ 50,00: %d\n",contagem);
    }
}
