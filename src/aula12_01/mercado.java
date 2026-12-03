package aula12_01;
import bibliotecas.Scan;
public class mercado {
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
        System.err.println("ID inserido não encontrado!");
        return -1;
    }
    private static void cadastrar(){
        System.out.print("Insira o nome do produto: ");
        String nome = Scan.scanString();
        System.out.println("O produto ja tem preço?\n1 - Sim\n2 - Não");
        int r = Scan.scanint();
        switch(r){
            case 1:
                System.out.print("Insira o valor do produto: ");
                double valor = Scan.scandouble();
                System.out.println("O produto já tem estoque?\n1 - Sim\n2 - Não");
                r = Scan.scanint();
                switch(r){
                    case 1:
                        System.out.print("Insira o estoque atual: ");
                        int estoque = Scan.scanint();
                        produtos[n_produtos] = new Produto(prox_id,nome,valor,estoque);
                    break;
                    case 2:
                        produtos[n_produtos] = new Produto(prox_id,nome,valor);
                    break;
                }
            break;
            case 2:
                produtos[n_produtos] = new Produto(prox_id,nome);
            break;
        }
        prox_id++;
        n_produtos++;
    }
    private static void editar(){
        System.out.print("Insira o ID do produto que deseja alterar: ");
        int id = Scan.scanint();
        int p = busca_id(id);
        if(p != -1){
            System.out.println("Nome: "+produtos[p].getNome()+"\nPreço: "+produtos[p].getPreco()+"\nO que deseja altera?\n1 - Nome\n2 - Preço");
            int r = Scan.scanint();
            switch(r){
                case 1:
                    System.out.print("Insira o novo nome do produto: ");
                    String nome = Scan.scanString();
                    if(produtos[p].setNome(nome) == 1){
                        System.err.println("O nome não pode ser vazio!");
                    } else {
                        System.out.println("Nome atualizado com sucesso!");
                    }
                break;
                case 2:
                    System.out.print("Insira o novo preço do produto: ");
                    double preco = Scan.scandouble();
                    if(produtos[p].setPreco(preco) == 1){
                        System.err.println("Valor inserido inválido!");
                    } else {
                        System.out.println("Preço atualizado dom sucesso!");
                    }
                break;
            }
        }
    }
    private static void venda(){
        System.out.print("Insira o ID do produto vendido: ");
        int id = Scan.scanint();
        int p = busca_id(id);
        if(p != -1){
            System.out.print("Nome: "+produtos[p].getNome()+"Insira a quantidade vendida: ");
            int n_vendas = Scan.scanint();
            switch(produtos[p].removerEstoque(n_vendas)){
                case 0:
                    System.out.println("Faturamento nessa venda: "+(n_vendas*produtos[p].getPreco()));
                break;
                case 1:
                    System.err.println("Valor inserido inválido");
                break;
                case 2:
                    System.err.println("Estoque insuficiente para essa venda");
                break;
            }
        }
    }
    private static void novoEstoque(){
        System.out.print("Insira o ID do produto: ");
        int id = Scan.scanint();
        int p = busca_id(id);
        if(p != -1){
            System.out.print("Nome: "+produtos[p].getNome()+"\nEstoque: "+produtos[p].getEstoque()+"\nInsira quantos produtos entraram em estoque: ");
            int n = Scan.scanint();
            if(produtos[p].adicionarEstoque(n) == 0){
                System.out.println("Estoque atualizado com sucesso!");
            } else {
                System.err.println("Valor inválido");
            };
        }
    }
    private static void removerProduto(){
        System.out.print("Insira o ID do produto que deseja remover: ");
        int id = Scan.scanint();
        int p = busca_id(id);
        if(p != -1){
            System.out.println("Nome: "+produtos[p].getNome()+"\nTem certeza que deseja deleta-lo?\n1 - Sim\n2 - Não");
            int r = Scan.scanint();
            switch(r){
                case 1:
                    for(int i = p; i < n_produtos-1; i++){
                        produtos[i] = produtos[i+1];
                    }
                    n_produtos--; 
                break;
                case 2:
                    System.out.println("Saindo...");
                break;
            }
        }
    }
    private static void verProduto(){
        System.out.println("Como deseja buscar o produto?\n1 - ID\n2 - Nome");
        int r = Scan.scanint();
        switch(r){
            case 1:
                System.out.print("Insira o ID: ");
                int id = Scan.scanint();
                int p = busca_id(id);
                if(p != -1){
                    System.out.printf("| %-20s | %-20s | %-20s | %-20s |\n","ID","Nome","Preço","Estoque");
                    System.out.printf("| %-20d | %-20s | %-20.2f| %-20d |\n",produtos[p].getID(),produtos[p].getNome(),produtos[p].getPreco(),produtos[p].getEstoque());
                }
            break;
            case 2:
                System.out.print("Insira o nome que deseja buscar: ");
                String nome = Scan.scanString();
                System.out.printf("| %-20s | %-20s | %-20s | %-20s |\n","ID","Nome","Preço","Estoque");
                for(int i = 0; i < n_produtos;i++){
                    if(produtos[i].getNome().contains(nome)){
                        System.out.printf("| %-20d | %-20s | %-20.2f| %-20d |\n",produtos[i].getID(),produtos[i].getNome(),produtos[i].getPreco(),produtos[i].getEstoque());
                    }
                }
            break;
        }
    }
    public static void main(){
        int r = -1;
        do{
            System.out.println("====/Sistema Mercado\\====");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Alterar Produto");
            System.out.println("3 - Registrar Venda");
            System.out.println("4 - Registrar chegada de estoque");
            System.out.println("5 - Remover Produto");
            System.out.println("6 - Buscar Produto");
            System.out.println("0 - Sair");
            System.out.print("Resposta> ");
            r = Scan.scanint();
            switch(r){
                case 1:
                    cadastrar();
                break;
                case 2:
                    editar();
                break;
                case 3:
                    venda();
                break;
                case 4:
                    novoEstoque();
                break;
                case 5:
                    removerProduto();
                break;
                case 6:
                    verProduto();
                break;
                case 0:
                    System.out.println("Saindo...");
                break;
            }
        } while (r != 0);
    }
}
