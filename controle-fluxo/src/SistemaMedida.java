public class SistemaMedida {
    public static void main(String[] args) {
   
        String sigla = "A";

        switch (sigla) {
            case "A":
                System.out.println("Acre");
                break;
            case "B":
                System.out.println("Bahia");
                break;
            case "C":
                System.out.println("Ceará");
                break;
            default:
                System.out.println("Estado não encontrado.");
        }
    }
}
