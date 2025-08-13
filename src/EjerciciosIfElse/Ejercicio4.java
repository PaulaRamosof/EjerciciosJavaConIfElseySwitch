package EjerciciosIfElse;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Tipo de prenda (camisa, pantalón, chaqueta): ");
        String prenda = sc.nextLine().toLowerCase();

        System.out.print("Cantidad de prendas: ");
        int cantidad = sc.nextInt();

        double precioUnitario = 0;

        switch (prenda) {
            case "camisa":
                precioUnitario = 25000;
                break;
            case "pantalón":
                precioUnitario = 40000;
                break;
            case "chaqueta":
                precioUnitario = 60000;
                break;
            default:
                System.out.println("Tipo de prenda no válido.");
                return;
        }

        double total = precioUnitario * cantidad;

        if (cantidad > 5) {
            total *= 0.85; // Aplica 15% de descuento
            System.out.println("🎉 Descuento del 15% aplicado por comprar más de 5 unidades.");
        }

        System.out.printf("🧾 Total a pagar: $%.0f%n", total);
    }
}