import java.util.Scanner; 
public class TARIFAINTELIGENTE {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println( "Tipo de vehículo que prestará el servicio entre 1 y 3");
        int v = sc.nextInt();
        if (v < 1 || v > 3) {
            System.out.println("Tipo de vehículo no válido");
        }

        System.out.println("Ingrese la  distancia del viaje");
        float km = sc.nextFloat();
        if (km < 0 ) {
            System.out.println("Distancia inválida");
        }

        System.out.println("Ingrese la hora de inicio de su viaje");
        int hora = sc.nextInt();
        if (hora > 23) {
            System.out.println("Hora inválida");
        }

        sc.nextLine();

         System.out.print("¿Es domingo o festivo? (S/N): \n ");
        String d = sc.nextLine().strip().toUpperCase();
        if (!d.equals("S") && !d.equals("N")) {
            System.out.println("Respuesta S/N inválida");
        }

        System.out.println("¿Hay lluvia fuerte en la vía? (S/N):\n");
        String L = sc.nextLine().strip().toUpperCase();
        if (!L.equals("S") && !L.equals("N")) {
            System.out.println("Respuesta S/N inválida");
        }

        System.out.println("¿Es viaje rural? (S/N):");
        String R = sc.nextLine().strip().toUpperCase();
        if (!R.equals("S") && !R.equals("N")) {
            System.out.println("Respuesta S/N inválida");
        }

        System.out.println("Tipo de pasajero (1-4): ");
        int p = sc.nextInt();
        if (p < 1 || p > 4) {
            System.out.println("Tipo de pasajero no válido");
        }

        System.out.println("Edad del pasajero");
        int edad = sc.nextInt();
        if (edad < 0 || edad > 120) {
            System.out.println("Edad fuera de rango");
        }
        sc.close();

    // REGLA UNO

         double tarifaKm = 0;
        double tarifaMinima = 0;
        
        if (v == 1) {           // Motocarro
            tarifaKm = 1000;
            tarifaMinima = 5000;
        } else if (v == 2) {    // Automóvil
            tarifaKm = 2000;
            tarifaMinima = 8000;
        } else {                // Camioneta 4x4
            tarifaKm = 2500;
            tarifaMinima = 12000;
        }
        
        double subtotal = km * tarifaKm;
        boolean aplicoMinima = false;
        
        if (subtotal < tarifaMinima) {
            subtotal = tarifaMinima;
            aplicoMinima = true;
        }

        // REGLA DOS

        double recargo = 0.0;
        
        // Nocturno
        if (hora >= 22 || hora < 5) {
            recargo = recargo + 0.20;
        }
        
        // Domingo o festivo
        if (d.equals("S")) {
            recargo = recargo + 0.15;
        }
        
        // Lluvia fuerte
        if (L.equals("S")) {
            recargo = recargo + 0.10;
        }
        
        // Rural
        if (R.equals("S")) {
            recargo = recargo + 0.25;
        }
        
        double valorConRecargos = subtotal * (1 + recargo);

    // REGLA TRES

        double descuento = 0.0;
        String tipoPasajero = "";
        
        if (p == 1) {
            descuento = 0.10;
            tipoPasajero = "Pasajero Frecuente";
        } else if (p == 2) {
            descuento = 0.08;
            tipoPasajero = "Estudiante";
        } else if (p == 3) {
            descuento = 0.12;
            tipoPasajero = "Adulto Mayor";
        } else {
            descuento = 0.0;
            tipoPasajero = "Pasajero Ocasional";
        }
        
        double totalFinal = valorConRecargos * (1 - descuento);

    // REGLA CUATRO

         boolean aplicoSolidaria = false;
        
        if (R.equals("N")) {  // Viaje urbano
            if (totalFinal < tarifaMinima) {
                totalFinal = tarifaMinima;
                aplicoSolidaria = true;
            }
        }
    // RESIVO FINAL 

        System.out.println("\n" + "=".repeat(55));
        System.out.println("              RECIBO DE VIAJE - TAXIYOPAL");
        System.out.println("=".repeat(55));
        System.out.println("Vehículo: " + v + "          Kilómetros: " + km + " km");
        System.out.printf("Subtotal base:         $%,.0f%n", subtotal);
        
        if (aplicoMinima) {
            System.out.println("→ Se aplicó tarifa mínima");
        }
        
        System.out.printf("Recargos aplicados:    %.0f%%%n", recargo * 100);
        System.out.printf("Valor con recargos:    $%,.0f%n", valorConRecargos);
        System.out.println("Descuento (" + tipoPasajero + "): " + (descuento * 100) + "%");
        System.out.printf("TOTAL A PAGAR:         $%,.0f%n", totalFinal);
        
        if (aplicoSolidaria) {
            System.out.println("→ Se aplicó tarifa solidaria mínima");
        }
        
        System.out.println("=".repeat(55));
        
        sc.close();
    }
}