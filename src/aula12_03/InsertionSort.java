package aula12_03;

public class InsertionSort {
    public static void main(){
        int vetor[] = {1,5,9,8,7,4,3,6,2,6,4};
        int t = vetor.length;
        for(int i = 1; i < t; i++){
            for(int j = i; j > 0; j--){
                if(vetor[j] < vetor[j-1]){
                    int temp = vetor[j];
                    vetor[j] = vetor[j-1];
                    vetor[j-1] = temp;
                } else {
                    break;
                }
            }
        }
    }
}
