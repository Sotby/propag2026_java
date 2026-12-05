package lista_vetor_objetos;

public class Exercicio08 {
    static int contarPorAutor(Livro livros[], String autor){
        int contagem = 0;
        for(int i = 0; i < livros.length;i++){
            if(livros[i].getAutor().equals(autor)){
                contagem++;
            }
        }
        return contagem;
    }
    public static void main(){
        Livro livros[] = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.9),
            new Livro("Java: Como Programar", "Deitel", 289),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.9),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.5),
            new Livro("Lógica de Programação", "Forbellone", 89.9)
        };
        int cMachado = contarPorAutor(livros, "Machado de Assis");
        int cClarice = contarPorAutor(livros, "Clarice Lispector");
        System.out.printf("Machado de Assis: %d livro(s)\n",cMachado);
        System.out.printf("Clarice Lispector: %d livro(s)\n",cClarice);
    }
}
