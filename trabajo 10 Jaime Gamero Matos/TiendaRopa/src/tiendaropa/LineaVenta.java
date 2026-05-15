package tiendaropa;

public class LineaVenta {

    private Articulo articulo;
    private int cantidad;
    private double precioUnitario;

    public LineaVenta(Articulo articulo, int cantidad, double precioUnitario) {
        this.articulo = articulo;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public Articulo getArticulo() { return articulo; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }

    public double getSubtotal() {
        return cantidad * precioUnitario;
    }
}
