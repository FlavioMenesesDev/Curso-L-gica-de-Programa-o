import java.util.Locale;
import java.util.Scanner;

public class Crescente {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int a, b;

        do {
            System.out.println("Digite dois numeros:");
            a = sc.nextInt();
            b = sc.nextInt();

            if (b < a){
                System.out.println("DECRESCENTE");
            }else if (b > a){
                System.out.println("CRESCENTE");
            }
        }while(a != b);
    }

}

