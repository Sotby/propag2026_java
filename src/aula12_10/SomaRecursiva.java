package aula12_10;

public class SomaRecursiva {
    public static int soma(int valor){
        if(valor <= 1){
            return 1;
        }
        return valor + soma(valor - 1);
    }
    public static void main(){
        System.out.println("Soma(5) = "+soma(5));
        System.out.println("Soma(10) = "+soma(10));
    }
}
