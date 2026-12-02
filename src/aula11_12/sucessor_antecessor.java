package aula11_12;
import bibliotecas.Scan;
public class sucessor_antecessor {
    public static void main(){
        System.out.print("Insira um valor: ");
        int v = Scan.scanint();
        System.out.println("Numero: "+v+"\nSucessor: "+(v+1)+"\nAntecessor: "+(v-1));
    }
}
