package lista_vetor_objetos;

public class Exercicio16 {
    public static void main(){
        Produto produtos[] = {
            new Produto("Caneta", 2.5, 40),
            new Produto("Caderno", 18.9, 7),
            new Produto("Borracha", 1.20, 15),
            new Produto("Lápis", 1.5, 30)
        };
        int t = produtos.length;
        for(int i = 0; i < t; i++){
            for(int j = 0; j < (t-1)-i; j++){
                if(produtos[j].getQuantidade() < produtos[j+1].getQuantidade()){
                    Produto temp = produtos[j];
                    produtos[j] = produtos[j+1];
                    produtos[j+1] = temp;
                }
            }
        }
        System.out.println("Produtos do maior para o menor estoque: ");
        for(int i = 0; i < t; i++){
            produtos[i].exibir();
        }
    }
}
