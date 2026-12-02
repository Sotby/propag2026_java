package aula11_11_2;
import bibliotecas.Scan;
public class exercicio {
    static final int max_notas = 3;
    public static void main(){
        float notas[];
        notas = new float[max_notas];
        for(int i = 0; i < max_notas;i++){
            System.out.print("Insira a "+(i+1)+("ª nota: "));
            notas[i] = Scan.scanfloat();
        }
        float sum = 0;
        for(int i = 0; i < max_notas; i++){
            sum+=notas[i];
        }
        System.out.println("A média de nota dos alunos é: "+sum/max_notas);
    }
}
