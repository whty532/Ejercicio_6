class Dispositivo implements Comparable<Dispositivo> {
    protected String nombre;
    protected String id;
    protected String fabricante;
    protected double consumoElectrico;

    public Dispositivo(String id, String nombre, String fabricante, double consumo) {
    this.id = id; this.nombre = nombre; this.fabricante = fabricante; this.consumoElectrico = consumo;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public double getConsumoElectrico() { return consumoElectrico; }

    public int compareTo(Dispositivo o) {
        return Double.compare(this.consumoElectrico, o.consumoElectrico);
    }

    public String toString() {
        return String.format("[%s] %s (%s) - Consumo: %.2fW", id, nombre, fabricante, consumoElectrico);
    }
    
}
