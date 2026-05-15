package tiendaropa;

import java.util.ArrayList;

public class Venta {

    private int idVenta;
    private String fecha;
    private ArrayList<LineaVenta> lineasVenta;

    public Venta(int idVenta, String fecha) {
        this.idVenta = idVenta;
        this.fecha = fecha;
        this.lineasVenta = new ArrayList<>();
    }

    public int getIdVenta() { return idVenta; }
    public String getFecha() { return fecha; }
    public ArrayList<LineaVenta> getLineasVenta() { return lineasVenta; }

    public void addLineaVenta(LineaVenta linea) {
        lineasVenta.add(linea);
    }

    public double getImporteTotal() {
        double total = 0;
        for (LineaVenta lv : lineasVenta) {
            total += lv.getSubtotal();
        }
        return total;
    }
}
