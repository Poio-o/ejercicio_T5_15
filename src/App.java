public class App {
    public static void main(String[] args) throws Exception {
        try {
            int base = Integer.parseInt(System.console().readLine("Introduzca la base: "));
            int exponente = Integer.parseInt(System.console().readLine("Introduzca el exponente máximo: "));
            int aux = 1;
            for (int i = 1; i <= exponente; i++) {
                aux *= base;
                System.out.printf("%d^%d = %d%n", base, i, aux);
            }
        } catch (NumberFormatException e) {
            System.out.println("Introduce un número válido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
        }

    }
}
