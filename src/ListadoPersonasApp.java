import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class ListadoPersonasApp {
    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in);
        // Definir lista fuera del ciclo para que persista durante toda la ejecución
        List<Persona> personas = new ArrayList<>();

        var salir = false;
        while (!salir) {
            mostrarMenu();
            try {
                salir = ejecutarOperacion(consola, personas);
            } catch (Exception e) {
                System.out.println("Ocurrió un error: " + e.getMessage());
            }
        }
    }

    private static void mostrarMenu() {
        System.out.print("""
                **** Listado de Personas ****
                1. Agregar persona
                2. Listar
                3. Salir
                    """);
        System.out.print("Seleccione una opción: ");
    }

    private static boolean ejecutarOperacion(Scanner consola, List<Persona> personas) {
        var opcion = Integer.parseInt(consola.nextLine());
        var salir = false;

        switch (opcion) {
            case 1 -> {
                System.out.print("Ingrese el nombre de la persona: ");
                var nombre = consola.nextLine();
                System.out.print("Ingrese el Telefono de la persona: ");
                var tel = consola.nextLine();
                System.out.print("Ingrese el Email de la persona: ");
                var email = consola.nextLine();
                
                var persona = new Persona(nombre, tel, email);
                personas.add(persona);
                System.out.println("Persona agregada exitosamente.");
            }
            case 2 -> {
                System.out.println("Listado de personas:");
                personas.forEach(System.out::println);
            }
            case 3 -> {
                System.out.println("Saliendo del programa...");
                return true; // Indicar que se desea salir
            }
            default -> System.out.println("Opción no válida. Intente nuevamente.");
        }
        return false; // Continuar con el ciclo
    }

 

    
}
