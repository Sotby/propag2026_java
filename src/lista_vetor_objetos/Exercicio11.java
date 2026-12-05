package lista_vetor_objetos;

public class Exercicio11 {
    public static void main(){
        Livro livros[] = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.9),
            new Livro("Java: Como Programar", "Deitel", 289),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.9),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.5),
            new Livro("Lógica de Programação", "Forbellone", 89.9)
        };
        int t = livros.length;
        for(int i = 0; i < t; i++){
            for(int j = 0; j < (t-1)-i; j++){
                if(livros[j].getPreco() > livros[j+1].getPreco()){
                    Livro temp = livros[j];
                    livros[j] = livros[j+1];
                    livros[j+1] = temp;
                }
            }
        }
        for(int i = 0; i < t; i++){
            System.out.printf("%-50s | R$ %-4.2f\n",livros[i].getTitulo(),livros[i].getPreco());
        }
    }
}
