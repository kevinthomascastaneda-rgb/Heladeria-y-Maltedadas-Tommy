import java.util.ArrayList;

public class Heladeria {
    public int id;
    private String direccion;
    private ArrayList<Pedido> listaPedidos;
    
    private ArrayList<Helado> modelosHelado;
    private ArrayList<Malteada> modelosMalteada;

    public Heladeria(int id, String direccion) {
        this.id = id;
        this.direccion = direccion;
        this.listaPedidos = new ArrayList<>();
        this.modelosHelado = new ArrayList<>(); 
        this.modelosMalteada = new ArrayList<>(); 
    }

    public void agregarPedido(Pedido pedido) {
        this.listaPedidos.add(pedido);
    }
    
    // Setters
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getDireccion() {
        return direccion;
    }

    public ArrayList<Pedido> getListaPedidos() {
        return listaPedidos;
    }
    
    // --- NUEVOS GETTERS ---
    public ArrayList<Helado> getModelosHelado() {
        return modelosHelado;
    }

    public ArrayList<Malteada> getModelosMalteada() {
        return modelosMalteada;
    }
    // ----------------------

    @Override
    public String toString() {
        return "ID: " + id + ", Dirección: " + direccion + 
               ", Pedidos: " + listaPedidos.size() + 
               ", Modelos: " + (modelosHelado.size() + modelosMalteada.size());
    }
}