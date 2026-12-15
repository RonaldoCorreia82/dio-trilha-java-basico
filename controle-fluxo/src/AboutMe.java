import java.util.Locale;
import java.util.Scanner;

public class AboutMe {
    public static void main(String[] args) {

        try {

            Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

            System.out.println("Digite seu nome: ");
            String nome = scanner.nextLine();

            System.out.println("Digite seu sobrenome: ");
            String sobrenome = scanner.nextLine();

            System.out.println("Digite sua idade: ");
            int idade = scanner.nextInt();

            System.out.println("Digite sua altura: ");
            double altura = scanner.nextDouble();

            System.out.println("Olá, meu nome é " + nome.toUpperCase() + " " + sobrenome + ", tenho " + idade + " anos e minha altura é " + altura + " metros.");
            scanner.close();

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Ocorreu um erro ao ler os dados. Por favor, verifique se você digitou corretamente.");
        }
    }
}
