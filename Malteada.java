
public class Malteada {
    private String saborBase;
    private String tipoLeche;
    private String topping;
    private float precioBase;

    public Malteada(String saborBase, String tipoLeche, String topping, float precioBase) {
        this.saborBase = saborBase;
        this.tipoLeche = tipoLeche;
        this.topping = topping;
        this.precioBase = precioBase;
    }

    public float calcularPrecio() {
        float precioTotal = this.precioBase;

        if (!this.tipoLeche.equalsIgnoreCase("Entera")) {
            precioTotal += 1500;
        }
        return precioTotal;
    }

    // Setters
    public void setSaborBase(String saborBase) {
        this.saborBase = saborBase;
    }

    public void setTipoLeche(String tipoLeche) {
        this.tipoLeche = tipoLeche;
    }

    public void setTopping(String topping) {
        this.topping = topping;
    }

    public void setPrecioBase(float precioBase) {
        this.precioBase = precioBase;
    }

    // Getters
    public String getSaborBase() {
        return saborBase;
    }

    public String getTipoLeche() {
        return tipoLeche;
    }

    public String getTopping() {
        return topping;
    }

    public float getPrecioBase() {
        return precioBase;
    }

    @Override
    public String toString() {
        return "Malteada de " + saborBase + " con leche " + tipoLeche +
               ", topping de " + topping + String.format(". Precio: $%.2f", calcularPrecio());
    }
}