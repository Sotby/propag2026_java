package lista_vetor_objetos;
import java.util.Scanner;
public class Exercicio19 {
    static Scanner scan = new Scanner(System.in);
    static int buscaProdutoNome(Produto produtos[], String nome){
        for(int i = 0; i < produtos.length; i++){
            if(produtos[i].getNome().equals(nome)){
                return i;
            }
        }
        return -1;
    }
    public static void main(){
        Produto produtos[] = {
            new Produto("Caneta", 2.5, 40),
            new Produto("Caderno", 18.9, 7),
            new Produto("Borracha", 1.20, 15),
            new Produto("Lápis", 1.5, 30)
        };
        System.out.print("Insira o nome do produto: ");
        String nome = scan.nextLine();
        System.out.print("Insira a quantia a ser removida do estoque: ");
        int quantia = scan.nextInt();
        scan.nextLine();
        int p = buscaProdutoNome(produtos, nome);
        if(p != -1){
            switch(produtos[p].removerEstoque(quantia)){
                case 1:
                    System.err.println("Quantia inválida!");
                break;
                case 2:
                    System.err.println("Estoque insuficiente!");
                break;
            }
            produtos[p].exibir();
        } else {
            System.err.println("Produto não encontrado.");
        }
    }
}
