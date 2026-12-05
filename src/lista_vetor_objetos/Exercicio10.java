package lista_vetor_objetos;

public class Exercicio10 {
    public static void main(){
        int vetor[] = {42,7,19,3,25};
        int t = vetor.length;
        System.out.print("Antes: ");
        for(int i = 0; i < t; i++){
            System.out.print(vetor[i]+" ");
        }
        System.out.println("");
        for(int i = 0; i < t ;i++){
            for(int j = 0; j < (t-1)-i; j++){
                if(vetor[j] > vetor[j+1]){
                    int temp = vetor[j];
                    vetor[j] = vetor[j+1];
                    vetor[j+1] = temp;
                }
            }
        }
        System.out.print("Depois: ");
        for(int i = 0; i < t; i++){
            System.out.print(vetor[i]+" ");
        }
        System.out.println("");
    }
    
}
