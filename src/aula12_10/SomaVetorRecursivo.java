package aula12_10;

public class SomaVetorRecursivo {
    public static int somaVetor(int vetor[], int pos){
        if(pos == 0){
            return vetor[pos];
        }
        return vetor[pos] + somaVetor(vetor,pos-1);
    }
    public static void main(){
        int vetor[] = {4,8,15,16,23,42};
        System.out.println("Soma vetor = "+somaVetor(vetor,vetor.length-1)); 
    }
}