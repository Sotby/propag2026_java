package aula11_13;
import bibliotecas.Scan;
public class caixa_eletronico {
    public static  void main(){
        double saldo = 1000;
        double v;
        int resposta = -1;
        do{
            System.out.printf("===%s===\n1 - Consultar saldo\n2- Depositar\n3 - Sacar\n0 - Sair\n","Caixa Eletrônico");
            resposta = Scan.scanint();
            switch(resposta){
                case 1:
                    System.out.println("Saldo atual:"+saldo);
                break;
                case 2:
                    System.out.print("Insira a quantia: ");
                    v = Scan.scandouble();
                    if(v <= 0){
                        System.err.println("Valor inválido");
                        break;
                    }
                    saldo+=v;
                break;
                case 3:
                    System.out.print("Insira a quantia: ");
                    v = Scan.scandouble();
                    if(v <= 0){
                        System.err.println("Valor inválido");
                        break;
                    }
                    if(v > saldo){
                        System.err.println("Saldo insuficiente");
                        break;
                    }
                    saldo-=v;
                break;
                case 0:
                    System.out.println("Saindo...");
                break;
                default:
                    System.err.println("Entrada Invalida!");
                break;
            }
        } while(resposta != 0);
    }
}
