import java.util.Scanner;

public class Operaciones {

    static final int MAX = 50;
    static String[] nombres = new String[MAX];
    static int[] horas = new int[MAX];
    static int[] codigo_Servicio = new int[MAX];
    static int total = 0;

    public static void agendarReserva(Scanner sc) {
        if (total == MAX) {
            System.out.println("no se pueden agendar mas reservas");
            return;
        }

        Validador validador = new Validador();
        nombres[total] = validador.nombreValido(sc, "ingrese su nombre: ");
        horas[total] = validador.horaValida(sc, "hora del servicio: ");
        codigo_Servicio[total] = validador.servicioValido(sc, "\n|||codigos disponibles: 1.Corte de cabello  2. Tinte 3. Manicure:||| ");
        total++;

        System.out.println("Reserva registrada correctamente.");

    }

    public static String obtenerNombreServicio(int codigo) {

        switch (codigo) {
            case 1:
                return "Corte de cabello";
            case 2:
                return "Tinte";
            case 3:
                return "Manicure";
            default:
                return "Desconocido";
        }
    }

    public static void listar() {

        if (total == 0) {
            System.out.println("No hay reservas agendadas.");
            return;
        }

        System.out.println("\n===== LISTADO DE RESERVAS =====");

        for (int i = 0; i < total; i++) {

            System.out.println("Reserva #" + (i + 1));
            System.out.println("Cliente : " + nombres[i]);
            System.out.println("Hora    : " + horas[i] + ":00");
            System.out.println("Servicio: " + obtenerNombreServicio(codigo_Servicio[i]));
            System.out.println("------------------------------");
        }
    }

    

    public static void cancelarReserva(Scanner sc) {
        if (total == 0) {
            System.out.println("no hay reservas agendadas");
            return;
        }

        System.out.print("Ingrese el número de reserva a cancelar: ");
        int numeroReserva = sc.nextInt();

        if (numeroReserva < 1 || numeroReserva > total) {
            System.out.println("Número de reserva inválido.");
            return;
        }

        for (int i = numeroReserva - 1; i < total - 1; i++) {
            nombres[i] = nombres[i + 1];
            horas[i] = horas[i + 1];
            codigo_Servicio[i] = codigo_Servicio[i + 1];
        }
        total--;

        nombres[total] = null;
        horas[total] = 0;
        codigo_Servicio[total] = 0;

        System.out.println("Reserva cancelada correctamente.");

    }

    public static void reporte() {

        int dineroFacturado = 0;

        // Recorrer todas las reservas
        for (int i = 0; i < total; i++) {

            switch (codigo_Servicio[i]) {

                case 1:
                    dineroFacturado += 25000;
                    break;

                case 2:
                    dineroFacturado += 50000;
                    break;

                case 3:
                    dineroFacturado += 35000;
                    break;

                default:
                    System.out.println("Código de servicio inválido para la reserva " + (i + 1));
                    break;
            }

        }

        System.out.println("===== REPORTE DEL DÍA =====");
        System.out.println("Total de citas agendadas: " + total);
        System.out.println("Dinero facturado: $" + dineroFacturado);

    }

}
