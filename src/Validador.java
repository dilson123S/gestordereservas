import java.util.Scanner;

public class Validador {

    public static int horaValida(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        int hora = sc.nextInt();
        while (hora < 8 || hora > 17) {
            System.out.println("Hora inválida. Ingrese una hora entre 8 y 17:");
            hora = sc.nextInt();
        }
        return hora;
    }

    
    public static String nombreValido(Scanner sc, String mensaje) {

    String nombre;

    while (true) {
        System.out.print(mensaje);
        nombre = sc.nextLine();

        if (nombre != null && !nombre.trim().isEmpty()) {
            return nombre;
        }

        System.out.println("El nombre no puede estar vacío. Intente nuevamente.");
    }
}
    

    public static int servicioValido(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        System.out.println("\n");
        System.out.println("ingrese el servicio que desea acceder: ");
       
        int servicio = sc.nextInt();
        while (servicio < 1 || servicio > 3) {
            System.out.println("Servicio inválido. Ingrese un servicio válido (1, 2 o 3):");
            servicio = sc.nextInt();
        }
        return servicio;
    }

}
