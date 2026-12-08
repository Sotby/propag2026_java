package aula12_07;

public class TesteFuncionarios {
    public static void main(){
        Gerente gerente = new Gerente("Pablo","12345778910",24900,"Administrativo");
        Assistente assistente = new Assistente("Marcos","98765432112",4200,600);
        gerente.exibirDados();
        System.out.printf("Setor: %s\n",gerente.getSetor());
        assistente.exibirDados();
        System.out.printf("Adicional: %.2f",assistente.getAdicional());
    }
}
