import java.util.Locale;
import java.util.Scanner;

public class TesteEntrada {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double salario1, salario2;
        String nome1, nome2;
        int idade1, idade2;
        char sexo1 , sexo2;

        System.out.print("Nome da Primeira Pessoa: ");
        nome1 = sc.nextLine();
        System.out.print("Salario: ");
        salario1 = sc.nextDouble();
        System.out.print("Idade: ");
        idade1 = sc.nextInt();
        System.out.print("Sexo:");
        sexo1 = sc.next().charAt(0);

        System.out.println();

        System.out.print("Nome da Segunda Pessoa: ");
        sc.nextLine();
        nome2 = sc.nextLine();
        System.out.print("Salario: ");
        salario2 = sc.nextDouble();
        System.out.print("Idade: ");
        idade2 = sc.nextInt();
        System.out.print("Sexo:");
        sexo2 = sc.next().charAt(0);

        sc.close();

        // SAIDA DE DADOS
        System.out.println("Dados da Primeira Pessoa:");
        System.out.println("Nome:" + nome1);
        System.out.println("Salario:" + salario1);
        System.out.println("Idade:" + idade1);
        System.out.println("Sexo:" + sexo1);

        System.out.println();

        System.out.println("Dados da Segunda Pessoa:");
        System.out.println("Nome:" + nome2);
        System.out.println("Salario:" + salario2);
        System.out.println("Idade:" + idade2);
        System.out.println("Sexo:" + sexo2);

    }

}
