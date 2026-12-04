package aula12_03;

public class Heapsort {
    private static void desceheap(int p, int t, int vetor[]){
        int valor = vetor[p];
        int f = (p*2)+1;
        while(f < t){
            if(f < t-1){
                if(vetor[f] < vetor[f+1]){
                    f = f+1;
                }
            }
            if(valor < vetor[f]){
                vetor[p] = vetor[f];
                p = f;
                f = (p*2)+1;
            } else {
                break;
            }
        }
        vetor[p] = valor;
    }
    private static void max_heap(int vetor[],int t){
        for(int i = t/2; i >=0; i--){
            desceheap(i,t,vetor);
        }
    }
    public static int[] heap_sort(int vetor[], int t){
        max_heap(vetor,t);
        for(int i = 0; i < t; i++){
            int temp = vetor[(t-1)-i];
            vetor[(t-1)-i] = vetor[0];
            vetor[0] = temp;
            desceheap(0,(t-1)-i,vetor); 
        }
        return vetor;
    }
}
