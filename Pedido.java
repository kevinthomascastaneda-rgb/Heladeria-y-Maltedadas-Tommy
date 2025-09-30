import java.util.ArrayList;

public class Pedido {
    public int id;
    private ArrayList<Helado> itemsHelado;
    private ArrayList<Malteada> itemsMalteada;
    private static int nextId = 1;

    public Pedido() {
        this.id = nextId++;
        this.itemsHelado = new ArrayList<>();
        this.itemsMalteada = new ArrayList<>();
    }

    public void agregarHelado(Helado helado) {
        this.itemsHelado.add(helado);
    }

    public void agregarMalteada(Malteada malteada) {
        this.itemsMalteada.add(malteada);
    }

    public float calcularTotal() {
        float total = 0;
        // Precio fijo ficticio para Helado (asumiendo 5000 por cada helado)
        total += itemsHelado.size() * 5000; 
        
        for (Malteada m : itemsMalteada) {
            // Llama a calcularPrecio() que está en la clase Malteada
            total += m.calcularPrecio();
        }
        return total;
    }

    // Getters
    public int getId() {
        return id;
    }

    public ArrayList<Helado> getItemsHelado() {
        return itemsHelado;
    }

    public ArrayList<Malteada> getItemsMalteada() {
        return itemsMalteada;
    }
    
    // El método toString() ahora lista todos los detalles
    @Override
    public String toString() {
        String detalle = "--- DETALLE DEL PEDIDO ID " + id + " ---\n";
        
        // 1. Helados
        detalle += "HELADOS (" + itemsHelado.size() + "):\n";
        if (itemsHelado.isEmpty()) {
            detalle += "  (Ninguno)\n";
        } else {
            for (Helado h : itemsHelado) {
                // El precio fijo de 5000 se añade aquí para la factura
                detalle += String.format("  - %s | Precio: $%.2f\n", h.toString(), 5000.0f);
            }
        }
        
        // 2. Malteadas
        detalle += "MALTEADAS (" + itemsMalteada.size() + "):\n";
        if (itemsMalteada.isEmpty()) {
            detalle += "  (Ninguna)\n";
        } else {
            for (Malteada m : itemsMalteada) {
                // El precio individual de la malteada se usa aquí
                detalle += String.format("  - %s\n", m.toString());
            }
        }
        
        detalle += String.format("\nTOTAL DEL PEDIDO: $%.2f", calcularTotal());
        detalle += "\n----------------------------------------";
        return detalle;
    }
}