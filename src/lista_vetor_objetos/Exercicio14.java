package lista_vetor_objetos;

public class Exercicio14 {
    public static void main(){
        Produto produtos[] = {
            new Produto("Caneta", 2.5, 40),
            new Produto("Caderno", 18.9, 7),
            new Produto("Borracha", 1.20, 15),
            new Produto("Lápis", 1.5, 30)
        };
        int maior = 0, total = 0;
        for(int i = 0; i < produtos.length; i++){
            if(produtos[i].getQuantidade() > produtos[maior].getQuantidade()){
                maior = i;
            }
            total+=produtos[i].getQuantidade();
        }
        System.out.printf("Total de unidades: %d\n",total);
        System.out.printf("Média por produto: %.2f\n",(double)total/produtos.length);
        System.out.printf("Maior estoque: %s (%d un.)\n",produtos[maior].getNome(),produtos[maior].getQuantidade());
    }   
}
