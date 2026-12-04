package aula12_03;

public class BubbleSort {
    public static void main(){
        int vetor[] = {4,1,5,2,6,3,7,4,8,5,9,6}; //12
        int t = vetor.length;
        for(int i = 0; i < t; i++){
            for(int j = 0; j < (t-1)-i; j++){
                if(vetor[j] > vetor[j+1]){
                    int temp = vetor[j];
                    vetor[j] = vetor[j+1];
                    vetor[j+1] = temp;
                }
            }
        }
        for(int i = 0; i < t; i++){
            System.out.print(vetor[i]+" ");
        }
    }
}
