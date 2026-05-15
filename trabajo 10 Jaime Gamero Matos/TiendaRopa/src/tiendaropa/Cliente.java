package tiendaropa;

import java.util.ArrayList;

public class Cliente {

    private String nif;
    private String nombre;
    private double kmsDesedeSede;
    private String direccion;
    private ArrayList<Venta> ventas;

    public Cliente(String nif, String nombre, double kmsDesedeSede, String direccion) {
        this.nif = nif;
        this.nombre = nombre;
        this.kmsDesedeSede = kmsDesedeSede;
        this.direccion = direccion;
        this.ventas = new ArrayList<>();
    }

    public String getNif() { return nif; }
    public String getNombre() { return nombre; }
    public double getKmsDesedeSede() { return kmsDesedeSede; }
    public String getDireccion() { return direccion; }
    public ArrayList<Venta> getVentas() { return ventas; }

    public void addVenta(Venta v) {
        ventas.add(v);
    }

    public double getTotalVentas() {
        double total = 0;
        for (Venta v : ventas) {
            total += v.getImporteTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("Cliente[%s] %s | %s", nif, nombre, direccion);
    }
}
