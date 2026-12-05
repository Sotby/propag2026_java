package lista_vetor_objetos;

public class Exercicio03 {
    public static void main(){
        Livro livros[] = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.9),
            new Livro("Java: Como Programar", "Deitel", 289),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.9),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.5),
            new Livro("Lógica de Programação", "Forbellone", 89.9)
        };
        double total = 0;
        for(int i = 0; i < livros.length;i++){
            total+= livros[i].getPreco();
        }
        System.out.printf("Total: %.2f\n",total);
        System.out.printf("Preço médio: %.2f\n",total/livros.length);
    }
}
