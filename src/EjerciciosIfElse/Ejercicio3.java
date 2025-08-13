package EjerciciosIfElse;
//importo scanner y lo que necesito para darle formato a la hora//
import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.Duration;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");

        System.out.print("Tipo de vehículo (auto, moto, bicicleta): ");
        String tipo = sc.nextLine().toLowerCase();

        System.out.print("Hora de llegada (formato HH:mm): ");
        String horaTexto = sc.nextLine();

        LocalTime horaLlegada;
        try {
            horaLlegada = LocalTime.parse(horaTexto, formatoHora);
        } catch (DateTimeParseException e) {
            System.out.println("Formato de hora inválido. Usa HH:mm (ej. 08:50).");
            return;
        }

        LocalTime horaActual = LocalTime.now(); // Hora actual del sistema
        Duration duracion = Duration.between(horaLlegada, horaActual);

        long minutos = duracion.toMinutes();
        double horas = minutos / 60.0;

        if (horas < 0) {
            System.out.println("La hora de llegada no puede ser posterior a la hora actual.");
            return;
        }

        double tarifaPorHora = 0;

        switch (tipo) {
            case "auto":
                tarifaPorHora = 2000;
                break;
            case "moto":
                tarifaPorHora = 1500;
                break;
            case "bicicleta":
                tarifaPorHora = 500;
                break;
            default:
                System.out.println("Tipo de vehículo no válido.");
                return;
        }

        double costoTotal = tarifaPorHora * horas;

        // 🕗 Aplicar recargo si llegó después de las 20:00
        if (horaLlegada.isAfter(LocalTime.of(20, 0))) {
            costoTotal *= 1.20; // Aplica 20% de recargo
            System.out.println("⚠️ Recargo del 20% aplicado por ingreso después de las 8:00 pm.");
        }

        System.out.printf("⏱️ Tiempo de permanencia: %.2f horas%n", horas);//inicia una instrucción de formato %+.2f que es el decimal
        System.out.printf("💰 Costo total del parqueo:$%.0f%n", costoTotal);//.0 decimal y la n es salto de linea
    }
}