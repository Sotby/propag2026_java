package aula12_03;

public class SelectionSort {
    public static void main(){
        int vetor[] = {1,5,9,8,7,4,3,6,2,6,4};
        int t = vetor.length;
        for(int i = 0; i < t; i++){
            int menor = i;
            for(int j = i; j < t; j++){
                if(vetor[j] < vetor[menor]){
                    menor = j;
                }
            }
            int temp = vetor[i];
            vetor[i] = vetor[menor];
            vetor[menor] = temp;
        }
    }
}
