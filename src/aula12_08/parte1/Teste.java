package aula12_08.parte1;

public class Teste {
    public static void main(){
        PessoaFisica pf = new PessoaFisica("Carlos",4000,"123.456.789-12");
        PessoaJuridica pj = new PessoaJuridica("Padaria",20000,"22.AD6.7C8/4AA3-10");
        System.out.println(pf);
        System.out.println("PF - "+pf.calcularImposto());
        System.out.println(pj);
        System.out.println("PJ - "+pj.calcularImposto());
    }
}
