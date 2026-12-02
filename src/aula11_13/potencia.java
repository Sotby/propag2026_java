package aula11_13;
import bibliotecas.Scan;
public class potencia {
    public static double pon(int base, int potencia){
        double v = 1;
        if(potencia >= 0){
            for(int i = 0; i < potencia; i++){
                v*=base;
            }
        } else {
            potencia*=-1;
            for(int i = 0; i < potencia; i++){
                v/=base;
            }
        }
        
        return v;
    }
    public static void main(){
        System.out.println("Insira a base: ");
        int v = Scan.scanint();
        System.out.println("Insira o expoente: ");
        int potencia = Scan.scanint();
        System.out.printf("O resuldato de %d elevado a %d é igual a: %f",v,potencia,pon(v,potencia));
    }
}
