package candidatura;

public class ProcessoSeletivo {
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao processo seletivo!");
        analisarCandidato(1500.0);
        analisarCandidato(2200.0);
        analisarCandidato(2000.0);

        
    }
    static void analisarCandidato(Double salarioPretendido) {
            double salarioMinimo = 2000.0;
            if (salarioPretendido < salarioMinimo) {
                System.out.println("O candidato não atende ao requisito de salário mínimo.");
            } else if (salarioPretendido == salarioMinimo) {
                System.out.println("O candidato atende ao requisito de salário mínimo.");
            } else {
                System.out.println("O candidato atende ao requisito de salário mínimo.");
            }
        }
}