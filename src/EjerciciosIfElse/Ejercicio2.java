package EjerciciosIfElse;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Tipo de animal (perro, gato, ave, otro): ");
        String tipo = sc.nextLine().toLowerCase();

        System.out.print("Edad del animal (años): ");
        double edad = sc.nextDouble();

        String veterinario = "";
        boolean vacunaExtra = false;

        switch (tipo) {
            case "perro":
                veterinario = "Dr. Roberto Perez";
                if (edad > 5) vacunaExtra = true;
                break;
            case "gato":
                veterinario = "Dra. Camila Fernandez";
                if (edad > 5) vacunaExtra = true;
                break;
            case "ave":
                veterinario = "Dr. Pedro Prieto";
                break;
            default:
                veterinario = "Dra. Maria Torres";
        }

        System.out.println("Veterinario asignado: " + veterinario);
        if (vacunaExtra) {
            System.out.println("Recomendación: Vacunación adicional sugerida.");
        }
    }
}
