import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa un número: ");
        int numero = scanner.nextInt();

        if (numero % 2 == 0) {
            System.out.println("El número " + numero + " Es divisible entre 2.");
        } else {
            System.out.println("El número " + numero + " No es divisible entre 2.");
        }
        scanner.close();
    }
}

