
public class Helado {

    private String tipoHelado;
    private String sabor;
    private String toppings;
    private String jarabe;

    public Helado (String tipoHelado, String sabor, String toppings, String jarabe) {
        this.tipoHelado = tipoHelado;
        this.sabor = sabor;
        this.toppings = toppings;
        this.jarabe = jarabe;
    }
   
    
    public String getTipoHelado() {
        return tipoHelado;
    }

    public void setTipoHelado(String tipoHelado) {
        this.tipoHelado = tipoHelado;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public String getToppings() {
        return toppings;
    }

    public void setToppings(String toppings) {
        this.toppings = toppings;
    }

    public String getJarabe() {
        return jarabe;
    }

    public void setJarabe(String jarabe) {
        this.jarabe = jarabe;
    }

    @Override
    public String toString() {
        return "Tipo: " + tipoHelado + " , sabor " + sabor +
                ", con topping: " + toppings +
                ", y jarabe de " + jarabe;
    }    
}