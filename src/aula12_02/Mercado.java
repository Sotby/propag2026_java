package aula12_02;
import bibliotecas.Scan;
public class Mercado {
    private static final int max_produtos = 100;
    private static Produto produtos[] = new Produto[max_produtos];
    private static int prox_id = 1;
    private static int n_produtos = 0;
    private static int busca_id(int id){
        for(int i = 0; i < n_produtos; i++){
            if(produtos[i].getID() == id){
                return i;
            }
        }
        System.err.println("ID não encontrado!");
        return -1;
    }
    private static void buscar(){
       System.out.println("Deseja busar por ID, nome ou estoque (id/nome/estoque): ");
       String res = Scan.scanString();
       if(res.equalsIgnoreCase("id")){
            System.out.print("Insira o ID: ");
            int p = busca_id(Scan.scanint());
            if(p != -1){
                produtos[p].exibir();
            }   
       } else if(res.equalsIgnoreCase("nome")){
            System.out.println("Insira o nome do produto: ");
            String nome = Scan.scanString();
            for(int i = 0; i < n_produtos; i++){
                if(produtos[i].getNome().toLowerCase().contains(nome.toLowerCase())){
                    produtos[i].exibir();
                }
            }
       } else if(res.equalsIgnoreCase("estoque")){
            System.out.print("Insira o valor do estoque ou max/min: ");
            String res2 = Scan.scanString();
            if(res2.equalsIgnoreCase("max")){
                int maior = 0;
                for(int i = 0; i < n_produtos; i++){
                    if(produtos[i].getEstoque() > produtos[maior].getEstoque()){
                        maior = i;
                    }
                }
                for(int i = 0; i < n_produtos; i++){
                    if(produtos[i].getEstoque() == produtos[maior].getEstoque()){
                        produtos[i].exibir();
                    }
                }

            } else if(res2.equalsIgnoreCase("min")){
                int menor = 0;
                for(int i = 0; i < n_produtos; i++){
                    if(produtos[i].getEstoque() < produtos[menor].getEstoque()){
                        menor = i;
                    }
                }
                for(int i = 0; i < n_produtos; i++){
                    if(produtos[i].getEstoque() == produtos[menor].getEstoque()){
                        produtos[i].exibir();
                    }
                }

            } else if(!res2.isBlank()){
                int estoque;
                try{
                    estoque = Integer.parseInt(res2);
                } catch (Exception e){
                    System.err.println("Valor de estoque inválido!");
                    return;
                }
                for(int i = 0; i < n_produtos; i++){
                    if(produtos[i].getEstoque() == estoque){
                        produtos[i].exibir();
                    }
                }
            }
       }
    }
    private static void cadastrar(){
        if(n_produtos < max_produtos){
            System.out.print("Insira o Nome do produto: ");
            String nome = Scan.scanString();
            System.out.print("Insira o preço do produto (enter para pular): ");
            String preco_string = Scan.scanString();
            System.out.print("Insira o estoque atual do produto (enter para pular): ");
            String estoque_string = Scan.scanString();
            if(preco_string.isBlank()){
                if(estoque_string.isBlank()){
                    produtos[n_produtos] = new Produto(prox_id,nome);
                } else {
                    int estoque = Integer.parseInt(estoque_string);
                    produtos[n_produtos] = new Produto(prox_id,nome,0,estoque);
                }
            } else {
                if(estoque_string.isBlank()){
                    double preco = Double.parseDouble(preco_string.replace(",","."));
                    produtos[n_produtos] = new Produto(prox_id,nome,preco);
                } else {
                    double preco = Double.parseDouble(preco_string.replace(",","."));
                    int estoque = Integer.parseInt(estoque_string);
                    produtos[n_produtos] = new Produto(prox_id,nome,preco,estoque);
                }
            }
            prox_id++;
            n_produtos++;
        } else {
            System.err.println("Não há espaço para mais produtos");
        }
        
    }
    private static void listar(){
        System.out.printf("| %-3s | %-20s | %5s | %-10s |\n","ID","Nome","Preco","Estoque");
        for(int i = 0; i < n_produtos; i++){
            produtos[i].exibir();
        }
    }
    private static void venda(){
        System.out.print("Insira o ID do produto: ");
        int p = busca_id(Scan.scanint());
        if(p != -1){
            produtos[p].exibir();
            System.out.println("Insira o número de vendas: ");
            int n = Scan.scanint();
            switch(produtos[p].rmEstoque(n)){
                case 0:
                    System.out.println("Venda registrada! Lucro: "+n*produtos[p].getPreco());
                break;
                case 1:
                    System.err.println("Valor inserido inválido!");
                break;
                case 2:
                    System.err.println("Estoque insuficiente para essa venda");
                break;
            }
        }
    }
    private static void atualizar(){
        System.out.print("Insira o ID do produto: ");
        int p = busca_id(Scan.scanint());
        if(p != -1){
            produtos[p].exibir();
            System.out.print("O que deseja atualizar?\n1 - Nome\n2 - Preco\n3 - Estoque\n0 - Cancelar\nResposta> ");
            int r = Scan.scanint();
            switch(r){
                case 1:
                    System.out.print("Insira o novo nome: ");
                    if(produtos[p].setNome(Scan.scanString()) == 0){
                        System.out.println("Nome atualizado com sucesso!");
                    } else {
                        System.err.println("Nome invalido!");
                    };
                break;
                case 2:
                    System.out.print("Insira o novo preço: ");
                    if(produtos[p].setPreco(Scan.scandouble()) == 0){
                        System.out.println("Preço atualizado com sucesso!");
                    } else {
                        System.err.println("Preço inválido!");
                    }
                break;
                case 3:
                    System.out.println("Insira o valor da mudança no estoque: ");
                    int n = Scan.scanint();
                    System.out.print("Esse valor foi:\n1 - Entrada\n2 - Saida\nResposta> ");
                    int r2 = Scan.scanint();
                    switch(r2){
                        case 1:
                            if(produtos[p].addEstoque(n) == 0){
                                System.out.println("Estoque atualizado com sucesso!");
                            } else {
                                System.err.println("Valor inserido inválido!");
                            };
                        break;
                        case 2:
                            if(produtos[p].rmEstoque(n) == 0){
                                System.out.println("Estoque atualizado com sucesso!");
                            } else {
                                System.err.println("Valor inserido inválido!");
                            };
                        break;
                    }
                break;
            }
        }
    }
    private static void remover(){
        System.out.print("Insira o ID do produto que deseja remover: ");
        int p = busca_id(Scan.scanint());
        if(p != -1){
            produtos[p].exibir();
            System.out.println("Tem certeza que deseja deleta-lo (S/s)?");
            String res = Scan.scanString();
            if(res.equalsIgnoreCase("s")){
                for(int i = p; i < n_produtos-1;i++){
                    produtos[i] = produtos[i+1];
                }
                n_produtos--;
            }
        }
    }
    private static void valor_total(){
        double total = 0;
        for(int i = 0; i < n_produtos; i++){
            total+=produtos[i].getPreco()*produtos[i].getEstoque();
        }
        System.out.printf("O estoque atualmente vale : R$ %.2f\n",total);
    }
    public static void main(){
        int r = -1;
        do{
            System.out.println("===Sistema Mercado===");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Buscar Produto");
            System.out.println("4 - Atualizar produto");
            System.out.println("5 - Venda de produto");
            System.out.println("6 - Remover Produto");
            System.out.println("7 - Valor total em estoque");
            System.out.println("0 - Sair");
            System.out.print("Resposta> ");
            r = Scan.scanint();
            switch(r){
                case 1:
                    cadastrar();
                break;
                case 2:
                    listar();
                break;
                case 3:
                    buscar();
                break;
                case 4:
                    atualizar();
                break;
                case 5:
                    venda();
                break;
                case 6:
                    remover();
                break;
                case 7:
                    valor_total();
                break;
                case 0:
                    System.out.println("Saindo...");
                break;
                default:
                    System.err.println("Entrada inválida!");
                break;
            }
        } while(r != 0);
    }
}
