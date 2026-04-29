public class TiposDados {
    public static void main(String[] args) {
        // Primitivos
        int inteiro = 42;
        long longo = 1234567890L;
        float flutuante = 3.14f;
        double duplo = 2.71828;
        char caractere = 'A';
        boolean logico = true;

        // Referência
        String texto = "Olá, Java!";
        int[] array = {1, 2, 3};

        // Exibição
        System.out.println("int: " + inteiro);
        System.out.println("long: " + longo);
        System.out.println("float: " + flutuante);
        System.out.println("double: " + duplo);
        System.out.println("char: " + caractere);
        System.out.println("boolean: " + logico);
        System.out.println("String: " + texto);
        System.out.print("Array: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}