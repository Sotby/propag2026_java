package aula12_10;

public class PotenciaRecursiva {
    public static int potencia(int base, int expoente){
        if(expoente == 0){
            return 1;
        }
        return base*potencia(base,expoente-1);
    }
    public static void main(){
        System.out.println("2^10 = "+potencia(2,10));
        System.out.println("3^4 = "+potencia(3,4));
        System.out.println("5^0 = "+potencia(5,0));
    }
}
