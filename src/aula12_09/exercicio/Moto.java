package aula12_09.exercicio;

public class Moto extends Veiculo {
    Moto(String placa){
        super(placa);
    }
    @Override
    public double calcularPedagio(){
        return 5.0;
    }
}
