package aula12_09.exercicio;

public class Carro extends Veiculo {
    Carro(String placa){
        super(placa);
    }
    @Override
    public double calcularPedagio(){
        return 10.0;
    }
    
}
