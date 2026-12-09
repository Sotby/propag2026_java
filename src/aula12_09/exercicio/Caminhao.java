package aula12_09.exercicio;

public class Caminhao extends Veiculo {
    private int eixos;
    Caminhao(String placa, int eixos){
        super(placa);
        if(setEixos(eixos) == 1){
            throw new IllegalArgumentException("Numero de eixos inválidos");
        }
    }
    public int getEixos(){
        return eixos;
    }
    public int setEixos(int eixos){
        if(eixos < 2){
            return 1;
        }
        this.eixos = eixos;
        return 0;
    }
    @Override
    public double calcularPedagio(){
        return 8*eixos;
    }

}
