class SensorSuelo extends Dispositivo implements Medible, Registrable {
    private double humedad;
    private double temperatura;

    public SensorSuelo(String id, String nombre, String fab, double consumo, double hum, double temp) {
        super(id, nombre, fab, consumo);
        this.humedad = hum; this.temperatura = temp;
    }

    public double medir() { return (humedad + temperatura) / 2; }
    public void registrar() { System.out.println("Registro: humedad=" + humedad + "% temp=" + temperatura + "°C"); }
    
}
