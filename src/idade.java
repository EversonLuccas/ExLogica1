import java.util.Scanner;
public class idade {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int AnoAtual = 2025;

        System.out.print("Em que ano nasceu? ");
        int AnoNasc = sc.nextInt();
        int idade = AnoAtual - AnoNasc;
        System.out.println("Idade "+ idade);
        if (idade > 18) {
            System.out.println("Maior idade");
        } else {
            System.out.println("Menor idade");
        }






    }
}
