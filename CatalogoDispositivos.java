import java.util.*;

class CatalogoDispositivos {
    private List<Dispositivo> dispositivos = new ArrayList<>();

    public void agregar(Dispositivo d) { dispositivos.add(d); }
    public List<Dispositivo> listar() { return dispositivos; }

    public Dispositivo buscarPorId(String id) {
        return dispositivos.stream().filter(d -> d.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
    }

    public Dispositivo buscarPorNombre(String nombre) {
        return dispositivos.stream().filter(d -> d.getNombre().equalsIgnoreCase(nombre)).findFirst().orElse(null);
    }

    public List<Dispositivo> ordenarPorConsumo() {
        List<Dispositivo> copia = new ArrayList<>(dispositivos);
        Collections.sort(copia);
        return copia;
    }
}
