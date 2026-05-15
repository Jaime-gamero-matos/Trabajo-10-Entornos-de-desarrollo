package tiendaropa;

public class Articulo {

    private int idArticulo;
    private String nombre;
    private int unidadesStock;
    private int stockMinimo;
    private double precioNeto;
    private double precioVentaPublico;

    public Articulo(int idArticulo, String nombre, int unidadesStock, int stockMinimo,
                    double precioNeto, double precioVentaPublico) {
        this.idArticulo = idArticulo;
        this.nombre = nombre;
        this.unidadesStock = unidadesStock;
        this.stockMinimo = stockMinimo;
        this.precioNeto = precioNeto;
        this.precioVentaPublico = precioVentaPublico;
    }

    public int getIdArticulo() { return idArticulo; }
    public String getNombre() { return nombre; }
    public int getUnidadesStock() { return unidadesStock; }
    public int getStockMinimo() { return stockMinimo; }
    public double getPrecioNeto() { return precioNeto; }
    public double getPrecioVentaPublico() { return precioVentaPublico; }

    public boolean tieneStockBajoMinimo() {
        return unidadesStock < stockMinimo;
    }

    @Override
    public String toString() {
        return String.format("Articulo[%d] %s | Stock: %d | PrecioNeto: %.2f€",
                idArticulo, nombre, unidadesStock, precioNeto);
    }
}
