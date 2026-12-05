package lista_vetor_objetos;

public class Exercicio04 {
    public static void main(){
        Livro livros[] = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.9),
            new Livro("Java: Como Programar", "Deitel", 289),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.9),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.5),
            new Livro("Lógica de Programação", "Forbellone", 89.9)
        };
        int menor = 0, maior = 0;
        for(int i = 0; i < livros.length; i++){
            if(livros[i].getPreco() > livros[maior].getPreco()){
                maior = i;
            }
            if(livros[i].getPreco() < livros[menor].getPreco()){
                menor = i;
            }
        }
        System.out.printf("Mais caro: %s (R$ %.2f)\n",livros[maior].getTitulo(),livros[maior].getPreco());
        System.out.printf("Mais barato: %s (R$ %.2f)\n",livros[menor].getTitulo(),livros[menor].getPreco());
    }
}
