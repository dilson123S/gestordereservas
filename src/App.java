import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 5) {
            Menu.mostrarMenu();
            opcion = Menu.leerOpcion(sc);

            switch (opcion) {
                case 1:
                    Operaciones.obtenerNombreServicio(1);
                    Operaciones.agendarReserva(sc);


                    break;
                case 2:
                    Operaciones.listar();
                    break;
                case 3:
                    Operaciones.cancelarReserva(sc);
                    break;

                case 4:
                    Operaciones.reporte();
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Por favor, ingrese una opción válida.");
                    break;

            }

        }

    }

}
