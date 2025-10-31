class DronMonitoreo extends Dispositivo implements Accionable, Registrable {
    private int resolucionCamara;

    public DronMonitoreo(String id, String nombre, String fab, double consumo, int res) {
        super(id, nombre, fab, consumo);
        this.resolucionCamara = res;
    }

    public void ejecutarAccion() { System.out.println(nombre + " capturando imágenes a " + resolucionCamara + "MP"); }
    public void ejecutarAccipon() { System.out.println(nombre + " ejecutando acción (Accipon) a " + resolucionCamara + "MP"); }
    public void registrar() { System.out.println("Registro de monitoreo almacenado."); }

}
