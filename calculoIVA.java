import java.util.Scanner;

public class calculoIVA {
    public static void main(String[] args) {
        
        final double IVA = 0.21;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa el precio del producto: ");
        double precioOriginal = scanner.nextDouble();
        double precioFinal = precioOriginal + (precioOriginal * IVA);
        
        System.out.println("\n--- Resumen de Compra ---");
        System.out.println("Precio original: $" + precioOriginal);
        System.out.println("Porcentaje de IVA aplicado: 21%");
        System.out.println("Precio final con IVA incluido: $" + precioFinal);
        
        scanner.close();
    }
}
