import java.util.Locale;
import java.util.Scanner;

public class program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);      // definir locale antes do Scanner
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas pessoas seraoo digitadas? ");
        int n = sc.nextInt();
        sc.nextLine(); // consome quebra de linha depois do nextInt, se for usar nextLine depois

        String[] nomes = new String[n];
        int[] idade = new int[n];
        double[] altura = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Dados da " + (i + 1) + "a pessoa: ");
            System.out.print("Nome: ");
            nomes[i] = sc.nextLine();       // permite nomes com espaço
            System.out.print("Idade: ");
            idade[i] = sc.nextInt();
            System.out.print("Altura: ");
            altura[i] = sc.nextDouble();
            sc.nextLine(); // consome o resto da linha antes da próxima iteração
        }

        double soma = 0.0;
        for (int i = 0; i < n; i++) {
            soma += altura[i];
        }
        double mediaAltura = soma / n;

        System.out.printf("Altura media: %.2f%n", mediaAltura);

        int cont = 0;
        for (int i = 0; i < n; i++) {
            if (idade[i] < 16) {
                cont++;
            }
        }

        double percent = cont * 100.0 / n;

        System.out.printf("Pessoas com menos de 16 anos: %.1f%%%n", percent);

        for (int i=0; i<n; i++) {
            if (idade[i] < 16) {
                System.out.println(nomes[i]);
            }
        }

        sc.close();
    }
}
