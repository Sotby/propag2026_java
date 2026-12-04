package aula12_03;
public class Administrador extends Pessoa {
    private String nivelAcesso;

    Administrador(int id, String cpf, String nome, String email, String nivel){
        super(id,cpf,nome,email);
        if(!validarNivel(nivel)){
            throw new IllegalArgumentException("Nivel de Acesso inválido!");
        }
        this.nivelAcesso = nivel;
    }
    private boolean validarNivel(String nivel){
        return nivel.equals("Total") || nivel.equals("Parcial");
    }
    public String getNivel(){
        return this.nivelAcesso;
    }
    
}
