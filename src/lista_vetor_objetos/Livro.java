package lista_vetor_objetos;

public class Livro {
     private String titulo;
     private String autor;
     private double preco;
     Livro(String titulo, String autor, double preco){
        if(setTitulo(titulo) == 1){
            throw new IllegalArgumentException("Titulo inválido!");
        }
        if(setAutor(autor) == 1){
            throw new IllegalArgumentException("Autor inválido!");
        }
        if(setPreco(preco)== 1){
            throw new IllegalArgumentException("Preço inválido!");
        }
     }
     public String getTitulo() {
         return titulo;
     }
     public String getAutor() {
         return autor;
     }
     public double getPreco() {
         return preco;
     }
     public int setTitulo(String titulo) {
        if(titulo.isBlank()){
            return 1;
        }
         this.titulo = titulo;
         return 0;
     }
     public int setAutor(String autor) {
        if(autor.isBlank()){
            return 1;
        }
        this.autor = autor;
        return 0;
     }
     public int setPreco(double preco) {
        if(preco <= 0){
            return 1;
        }
        this.preco = preco;
        return 0;
     }
     
}
