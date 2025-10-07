import java.util.ArrayList;

public class Administrador {

    private ArrayList<Heladeria> listaHeladerias;
    private int nextHeladeriaId = 1;

    public Administrador() {
        this.listaHeladerias = new ArrayList<>();
    }
    // Crear
    public boolean agregarHeladeria(String direccion) {
        if (direccion == null || direccion.trim().isEmpty()) {
            System.out.println(" Error: La dirección no puede estar vacía.");
            return false;
        }
        Heladeria nuevaHeladeria = new Heladeria(nextHeladeriaId++, direccion);
        this.listaHeladerias.add(nuevaHeladeria);
        System.out.println(" Heladería agregada con ID: " + nuevaHeladeria.id + " en " + direccion);
        return true;
    }
    // mostrar las heladerías
    public ArrayList<Heladeria> getListaHeladerias() {
        return this.listaHeladerias;
    }
    
    // buscar hela por ID
    public Heladeria buscarHeladeria(int id) {
        for (Heladeria h : listaHeladerias) {
            if (h.id == id) {
                return h;
            }
        }
        return null;
    }
    // Editar Hela
    public boolean editarHeladeria(int id, String nuevaDireccion) {
        Heladeria h = buscarHeladeria(id);
        if (h != null) {
            h.setDireccion(nuevaDireccion);
            System.out.println(" Heladería ID " + id + " actualizada a: " + nuevaDireccion);
            return true;
        }
        System.out.println(" Error: Heladería con ID " + id + " no encontrada para editar.");
        return false;
    }

    // Eliminar 
    public boolean eliminarHeladeria(int id) {
        Heladeria h = buscarHeladeria(id);
        if (h != null) {
            this.listaHeladerias.remove(h);
            System.out.println(" Heladería ID " + id + " eliminada correctamente.");
            return true;
        }
        System.out.println(" Error: Heladería con ID " + id + " no encontrada para eliminar.");
        return false;
    }

}
