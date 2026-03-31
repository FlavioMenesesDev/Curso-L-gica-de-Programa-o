import java.util.Locale;
import java.util.Scanner;

public class Matriz {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n, m;

        System.out.print("Quantas Linhas: ");
        m = sc.nextInt();
        System.out.print("Quantas Colunas: ");
        n = sc.nextInt();

        int [][] mat = new int[m][n];

        for (int i=0 ; i<m ; i++){
            for (int j=0 ; j<n ; j++){
                System.out.print("Elemento ["+ i +","+ j +"]: ");
                mat[i][j] = sc.nextInt();
            }
        }

        System.out.println();
        System.out.println("MATRIZ GERADA");
        for (int i=0 ; i<m ; i++){
            for (int j=0 ; j<n ; j++){
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }






    }
}