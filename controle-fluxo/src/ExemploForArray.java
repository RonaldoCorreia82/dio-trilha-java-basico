public class ExemploForArray {
    public static void main(String[] args) {
        String[] estados = {"Acre", "Bahia", "Ceará", "Distrito Federal", "Espírito Santo"};

        for (int i = 0; i < estados.length; i++) {
            System.out.println("O Estado no indice " + i + " é: " + estados[i]);
        }

        for (int i = 0; i < estados.length; i++) {
            String mensagem = estados[i].equals("Bahia") 
                ? "O Estado no indice X " + i + " é: " + estados[i] + " (Meu estado!)" 
                : "O Estado no indice X " + i + " é: " + estados[i];
                
            System.out.println(mensagem);
        }
    }
}
