package aula11_13;
import bibliotecas.Scan;
public class App {
    public static void main(String[] args) throws Exception {
        boolean existe = false;
        int numeros[] = {1,2,3,4,5,6,7,8,9,10};
        System.out.println("Insira um valor a ser buscado: ");
        int valor = Scan.scanint();
        for(int numero : numeros){
            if(numero == valor){
                existe = true;
                break;
            }
        }
        String resposta = existe?"existe no vetor":"não existe no vetor";
        System.out.println("O valor inserido "+ resposta);
    }
}
