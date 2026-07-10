import java.util.Scanner;
public class Menu {

    public static void mostrarMenu(){

        System.out.println("|| gestor de reservas ||");
        System.out.println("1. crear reserva");
        System.out.println("2. listar reservas");
        System.out.println("3. Cancelar reserva");
        System.out.println("4. Ver el reporte del día");
        System.out.println("5. Salir");
    }
    public static int leerOpcion(Scanner sc ){
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
       



    }    



    





}
