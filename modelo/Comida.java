package modelo;

public class Comida extends Producto {
    private boolean caliente;

    public Comida(String nombre, double precio, boolean caliente) {
        super(nombre, precio);
        this.caliente = caliente;
    }

    @Override
    public String descripcion() {
        return getNombre() + (caliente ? " servida(o) caliente" : " servida(o) fría(o)");
    }
}