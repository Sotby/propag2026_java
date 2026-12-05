package lista_vetor_objetos;
public class Aluno {
    private String nome;
    private double notas[] = new double[2];
    Aluno(String nome, double n1, double n2){
        if(setNome(nome) == 1){
            throw new IllegalArgumentException("Nome inválido!");
        }
        if(setNotas(n1,n2) == 1){
            throw new IllegalArgumentException("Notas inválidas!");
        }
    }
    public String getNome() {
        return nome;
    }
    public double[] getNotas(){
        return notas;
    }
    public int setNome(String nome) {
        if(nome.isBlank()){
            return 1;
        }
        this.nome = nome;
        return 0;
    }
    public int setNotas(double n1, double n2){
        if(n1 < 0  || n1 > 10 || n2 < 0 || n2 > 10){
            return 1;
        }
        this.notas[0] = n1;
        this.notas[1] = n2;
        return 0;
    }
    public double calcularMedia(){
        return (notas[0]+notas[1])/2;
    }
}
