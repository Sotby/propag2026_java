package bibliotecas;
import java.util.Scanner;
public class Scan {
    static Scanner scanner = new Scanner(System.in);
    public static int scanint(){
        int r = 0;
        while(true){
            try{
                r = scanner.nextInt();
                scanner.nextLine();
                return r;
            } catch (Exception e){
                scanner.nextLine();
                System.err.println("Entrada inválida tente novamente");
            }
        }
    }
    public static double scandouble(){
        double r = 0;
        while(true){
            try{
                r = scanner.nextDouble();
                scanner.nextLine();
                return r;
            } catch (Exception e){
                scanner.nextLine();
                System.err.println("Entrada inválida tente novamente");
            }
        }
    }
    public static String scanString(){
        String r = "";
        while(true){
            try{
                r = scanner.nextLine();
                scanner.nextLine();
                return r;
            } catch (Exception e){
                scanner.nextLine();
                System.err.println("Entrada inválida tente novamente");
            }
        }
    }
    public static float scanfloat(){
        float r = 0;
        while(true){
            try{
                r = scanner.nextFloat();
                scanner.nextLine();
                return r;
            } catch (Exception e){
                scanner.nextLine();
                System.err.println("Entrada inválida tente novamente");
            }
        }
    }
    
}
