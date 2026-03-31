import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = -1;
        int soma = 0;

        while (num != 0) {
            System.out.print("Digite um número (0 para encerrar): ");
            num = sc.nextInt();
            soma += num;
        }

        System.out.println("Soma total: " + soma);

        sc.close();
    }
}