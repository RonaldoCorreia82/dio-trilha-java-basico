import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) throws Exception {
        //TODO: Conhecer e importar a classe scanner.

        Scanner scanner = new Scanner(System.in);

        int numero;
        String agencia;
        String nomeCliente;
        double saldo;

        //TODO: Exibir as mensagens para os usuários.

        System.out.println("Por favor, digite o número da Conta:");
        numero = scanner.nextInt();

        System.out.println("Por favor, digite o número da Agência:");
        agencia = scanner.next();

        scanner.nextLine(); // Limpa a quebra de linha

        System.out.println("Por favor, digite o nome do Cliente:");
        nomeCliente = scanner.nextLine();

        System.out.println("Por favor, digite o saldo:");
        saldo = scanner.nextDouble();

        System.out.println();

        //TODO: Obter pela Scanner os valores digitados no terminal.

        String mensagem = "Olá " + nomeCliente
                + ", obrigado por criar uma conta em nosso banco, "
                + "sua agência é " + agencia
                + ", conta " + numero
                + " e seu saldo " + saldo
                + " já está disponível para saque.";

        

        //TODO: Exibir a mensagem Conta Criada.

        System.out.println(mensagem);
        scanner.close();
    }
}
