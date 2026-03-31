import java.util.Locale;
import java.util.Scanner;

public class EntradadeDados {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int x;
        double y;
        char z;
        String s;

        System.out.println("Digite um Inteiro: ");
        x = sc.nextInt();
        System.out.println("Digite um Double: ");
        y = sc.nextDouble();
        System.out.println("Digite um Char: ");
        z = sc.next().charAt(0);
        System.out.println("Digite uma String: ");
        sc.nextLine();
        s = sc.nextLine();

        System.out.println("Inteiro: " + x);
        System.out.println("Double: "+ y);
        System.out.println("Char: "+ z);
        System.out.println("String: " + s);

    }

}
