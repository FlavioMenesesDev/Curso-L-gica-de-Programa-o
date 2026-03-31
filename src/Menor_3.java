import java.util.Locale;
import java.util.Scanner;

public class Menor_3 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.println("Primeiro Valor: ");
        a = sc.nextInt();
        System.out.println("Segundo Valor: ");
        b = sc.nextInt();
        System.out.println("Terceiro Valor: ");
        c = sc.nextInt();

        if (a < b && a < c){
            System.out.println("MENOR = " + a);
        }else if (b < c){
            System.out.println("MENOR = " + b);
        }else{
            System.out.println("MENOR = " + c);
        }
    }

}

