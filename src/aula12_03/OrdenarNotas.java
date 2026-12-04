package aula12_03;

public class OrdenarNotas {
    public static void main(){
        double notas[] = {7.5,9.0,4.5,8.0,6.0};
        int t = notas.length;
        int n_trocas = 0;
        for(int i = 0; i < t; i++){
            for(int j = 0; j < (t-1)-i; j++){
                if(notas[j] > notas[j+1]){
                    double temp = notas[j+1];
                    notas[j+1] = notas[j];
                    notas[j] = temp;
                    n_trocas++;
                }
            }
        }
        System.out.println("Numero de trocas: "+n_trocas);
        System.out.println("Crescente : ");
        for(int i = 0; i < t; i++){
            System.out.print(notas[i]+" ");
        }
        System.out.println("\nDecrescente: ");
        for(int i = t-1; i>=0; i--){
            System.out.print(notas[i]+" ");
        }

    }
}