package aula12_03;

public class Pessoa {
    private int id;
    private String CPF;
    private String nome;
    private String email;

    public Pessoa(int id, String cpf, String nome, String email){
        if(!validarID(id)){
            throw new IllegalArgumentException("ID inválido!");
        }
        if(!validarCPF(cpf)){
            throw new IllegalArgumentException("CPF inválido!");
        }
        if(!validarNome(nome)){
            throw new IllegalArgumentException("Nome inválido!");
        }
        if(!validarEmail(email)){
            throw new IllegalArgumentException("Email inválido!");
        }
        this.id = id;
        this.CPF = cpf;
        this.nome = nome;
        this.email = email;
    }
    public int getID(){
        return this.id;
    }
    public String getCPF(){
        return this.CPF;
    }
    public String getNome(){
        return this.nome;
    }
    public String email(){
        return this.email;
    }
    private boolean validarID(int id){
        return id > 0;
    }
    private boolean validarNome(String nome){
        return !nome.isBlank();
    }
    private boolean validarCPF(String CPF){
        return CPF.matches("\\d{11}");
    }
    private boolean validarEmail(String email){
        return !email.isBlank() && email.contains("@") && email.contains(".");
    }
    
}
