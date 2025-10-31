import java.util.Scanner;

class VistaConsola {
    private Scanner sc = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("\n--- MENÚ ---");
        System.out.println("1. Listar equipos");
        System.out.println("2. Buscar por ID");
        System.out.println("3. Buscar por nombre");
        System.out.println("4. Ordenar por consumo eléctrico");
        System.out.println("5. Salir");
        System.out.print("Seleccione opción: ");
    }

    public int leerOpcion() { return sc.nextInt(); }
    public String leerTexto(String msg) { System.out.print(msg); return sc.next(); }
}
