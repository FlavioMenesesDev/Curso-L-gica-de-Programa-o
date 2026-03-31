import java.util.Locale;

public class Variaveis {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        int idade;
        double salario, altura;
        char genero;
        String nome;

        idade = 30;
        salario = 5800.50;
        altura = 1.72;
        genero = 'F';
        nome = "Maria Silva";

        System.out.print("A Funcionaria: "+ nome + " ");
        System.out.print("De " + idade + " Anos ");
        System.out.println("Recebe R$" +String.format("%.2f", salario));
        System.out.println("Idade = " + idade);
        System.out.println("Salario = " + String.format("%.2f", salario));
        System.out.println("Altura = " + String.format("%.2f", altura));
        System.out.println("Genero = " + genero);
        System.out.println("Nome = " + nome);


    }
}
