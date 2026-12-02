package aula11_16;
import bibliotecas.Scan;
public class ExercicioPares {
    public static void main(){
        System.out.println("Insira um valor inteiro:");
        int n = Scan.scanint();
        for(int i = 1; i <= n;i++){
            if(i%2 == 0){
                System.out.println(i+" é par");
            } else {
                System.out.println(i+" é impar");
            }
        }
    }
}
