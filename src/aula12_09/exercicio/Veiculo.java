package aula12_09.exercicio;

public abstract class Veiculo {
    private String placa;
    Veiculo(String placa){
        if(setPlaca(placa) == 1){
            throw new IllegalArgumentException("Placa inválida");
        }
    }
    public String getPlaca(){
        return placa;
    }
    public int setPlaca(String placa){
        if(placa.isBlank()){
            return 1;
        }
        this.placa = placa;
        return 0;
    }
    public double calcularPedagio(){
        return 0.0;
    }
    public String toString(){
        return "Placa: "+placa+"\nPedagio: "+calcularPedagio()+"\n";
    }

}
