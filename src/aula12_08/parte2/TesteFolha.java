package aula12_08.parte2;

public class TesteFolha {
    public static void main(){
        Funcionario funcionarios[] = {
            new Funcionario("Rita","333.444.555-66",3000),
            new Gerente("Marcos","111.222.333-44",5000,"Financeiro"),
            new Assistente("Julia","555.666.777-88",2500,300)
        };
        for(int i = 0; i < funcionarios.length;i++){
            funcionarios[i].aumentarSalario(10);
        }
        for(int i = 0; i < funcionarios.length;i++){
            System.out.println(funcionarios[i]);
        }
    }
}
