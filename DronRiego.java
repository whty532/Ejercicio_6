class DronRiego extends Dispositivo implements Accionable, Registrable { 
    private double capacidadTanque;
    private boolean enOperacion;

    public DronRiego(String id, String nombre, String fab, double consumo, double cap) {
        super(id, nombre, fab, consumo);
        this.capacidadTanque = cap; this.enOperacion = false;
    }

    public boolean isEnOperacion() {
        return enOperacion;
    }

    public double getCapacidadTanque() {
        return capacidadTanque;
    }

    public void ejecutarAccion() { enOperacion = true; System.out.println(nombre + " rociando parcela..."); }
    public void ejecutarAccipon() { ejecutarAccion(); }
    public void registrar() { System.out.println("Registro de riego completado."); }
    
}
