package EjerciciosIfElse;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Ingrese el total de la compra: ");
        double totalCompra = sc.nextDouble();

        System.out.print("Ingrese la cantidad de productos comprados: ");
        int cantidadProductos = sc.nextInt();

        System.out.print("¿Tiene membresía? (s/n): ");
        char tieneMembresia = sc.next().charAt(0);

        // Aplicar descuentos
        double descuento = 0;

        if (tieneMembresia == 's' || tieneMembresia == 'S') {
            descuento += 0.10; // 10% por membresía
        }

        if (cantidadProductos > 10) {
            descuento += 0.05; // 5% adicional por cantidad
        }

        double totalFinal = totalCompra * (1 - descuento);

        // Salida
        System.out.println("Total después de descuentos: $" + totalFinal);
    }
}