import java.util.Locale;

public class Casting {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        int a, b;
        double resultado, resultado2;

        a = 5;
        b = 2;

        resultado2 = a / b;
        resultado = (double) a / b;
        //Para o resultado nao perder informacao tem que fazer o casting

        double c;
        int d;

        c = 5.0;
        d = (int)c;
        // Para receber um valor double tem que fazer o casting e vice e versa

        System.out.println("Resultado Sem o Casting: " + resultado2);
        System.out.println("Resultado Com o Casting: " + resultado);
        System.out.println(d);
    }

}
