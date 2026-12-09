package aula12_09.exercicio;

public class TestePedagio {
    public static void main(){
        Veiculo veiculos[] = {
            new Carro("ABC1D23"),
            new Moto("MOTOA12"),
            new Caminhao("CAM2B34",3),
            new Carro("XYZ9K87"),
            new Caminhao("TRK5C67",5)
        };
        double total = 0;
        for(int i = 0; i < veiculos.length; i++){
            System.out.println(veiculos[i]);
            total+=veiculos[i].calcularPedagio();
        }
        System.out.println("Total: "+total);

    }
}
