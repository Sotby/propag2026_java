package atvav3;
import bibliotecas.Scan;
public class MensagemBoasVindas {
    public static void apresentar(String nome){
        System.out.println("Olá, "+nome+"! Seja bem-vindo(a).");
    }
    public static void main(){
        System.out.print("Insira o seu nome: ");
        String nome = Scan.scanString();
        apresentar(nome);
    }
}
