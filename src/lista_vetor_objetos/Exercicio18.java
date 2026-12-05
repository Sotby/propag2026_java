package lista_vetor_objetos;
import java.util.Scanner;
public class Exercicio18 {
    static Scanner scan = new Scanner(System.in);
    public static void main(){
        System.out.print("Insira o número de produtos que deseja cadastrar: ");
        int n = scan.nextInt();
        scan.nextLine();
        Produto produtos[] = new Produto[n];
        for(int i = 0; i < n; i++){
            System.out.print("Insira o nome do produto: ");
            String nome = scan.nextLine();
            System.out.print("Insira o valor do produto: ");
            double valor = scan.nextDouble();
            scan.nextLine();
            System.out.print("Insira a quantidade atualmente em estoque: ");
            int quantidade = scan.nextInt();
            scan.nextLine();
            produtos[i] = new Produto(nome, valor, quantidade);
        }
        double total = 0;
        int maior = 0;
        for(int i = 0; i < n; i++){
            if(produtos[i].valorTotal() > produtos[maior].valorTotal()){
                maior = i;
            }
            total+=produtos[i].valorTotal();
        }
        System.out.printf("\nValor total do estoque: R$%.2f\n",total);
        System.out.printf("Maior valor em estoque: %s (R$ %.2f)\n",produtos[maior].getNome(),produtos[maior].valorTotal());
    }
}
