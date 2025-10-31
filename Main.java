public class Main {
    public static void main(String[] args) {
        CatalogoDispositivos catalogo = new CatalogoDispositivos();
        VistaConsola vista = new VistaConsola();

        // Carga inicial
        catalogo.agregar(new SensorSuelo("S1", "Sensor Humedad", "AgroTech", 12.5, 45, 20));
        catalogo.agregar(new DronRiego("D1", "Dron Riego", "SkyAgro", 80, 10));
        catalogo.agregar(new DronMonitoreo("D2", "Dron Monitoreo", "AgroView", 70, 24));

        int opcion;
        do {
            vista.mostrarMenu();
            opcion = vista.leerOpcion();
            switch(opcion) {
                case 1:
                    catalogo.listar().forEach(System.out::println);
                    break;
                case 2:
                    String id = vista.leerTexto("ID: ");
                    System.out.println(catalogo.buscarPorId(id));
                    break;
                case 3:
                    String nom = vista.leerTexto("Nombre: ");
                    System.out.println(catalogo.buscarPorNombre(nom));
                    break;
                case 4:
                    catalogo.ordenarPorConsumo().forEach(System.out::println);
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
            }
        } while(opcion != 5);
    }
}