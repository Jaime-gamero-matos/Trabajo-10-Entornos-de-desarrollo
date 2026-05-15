package tiendaropa;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Tienda {

    private ArrayList<Articulo> articulos;
    private ArrayList<Cliente> clientes;

    public Tienda() {
        this.articulos = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }

    // ──────────────────────────────────────────
    //  Gestión de artículos y clientes
    // ──────────────────────────────────────────

    public void addArticulo(Articulo a) { articulos.add(a); }
    public void addCliente(Cliente c) { clientes.add(c); }

    public ArrayList<Articulo> getArticulos() { return articulos; }
    public ArrayList<Cliente> getClientes() { return clientes; }

    public Articulo buscarArticulo(int idArticulo) {
        for (Articulo a : articulos) {
            if (a.getIdArticulo() == idArticulo) return a;
        }
        return null;
    }

    public Cliente buscarCliente(String nif) {
        for (Cliente c : clientes) {
            if (c.getNif().equalsIgnoreCase(nif)) return c;
        }
        return null;
    }

    // ──────────────────────────────────────────
    //  CU1: Listar ventas de un cliente
    // ──────────────────────────────────────────

    public void listadoVentasCliente(String nif) {
        System.out.println("\n========================================");
        System.out.println("  LISTADO DE VENTAS DEL CLIENTE: " + nif);
        System.out.println("========================================");

        Cliente cliente = buscarCliente(nif);
        if (cliente == null) {
            System.out.println("  ERROR: No existe ningún cliente con NIF " + nif);
            return;
        }

        System.out.println("  Cliente: " + cliente.getNombre());
        System.out.println("  Dirección: " + cliente.getDireccion());
        System.out.println("----------------------------------------");

        if (cliente.getVentas().isEmpty()) {
            System.out.println("  El cliente no tiene ventas registradas.");
            return;
        }

        double totalGeneral = 0;
        for (Venta v : cliente.getVentas()) {
            System.out.printf("  Venta #%d  [%s]%n", v.getIdVenta(), v.getFecha());
            for (LineaVenta lv : v.getLineasVenta()) {
                System.out.printf("    - %-30s x%d  @%.2f€  = %.2f€%n",
                        lv.getArticulo().getNombre(),
                        lv.getCantidad(),
                        lv.getPrecioUnitario(),
                        lv.getSubtotal());
            }
            System.out.printf("    Importe venta: %.2f€%n", v.getImporteTotal());
            System.out.println("  ......................................");
            totalGeneral += v.getImporteTotal();
        }
        System.out.printf("%n  TOTAL ACUMULADO CLIENTE: %.2f€%n", totalGeneral);
        System.out.println("========================================\n");
    }

    // ──────────────────────────────────────────
    //  CU2: Resumen de artículos vendidos
    // ──────────────────────────────────────────

    public void resumenArticulosVendidos() {
        System.out.println("\n========================================");
        System.out.println("   RESUMEN DE ARTÍCULOS VENDIDOS");
        System.out.println("========================================");

        // Mapa idArticulo -> unidades totales vendidas
        HashMap<Integer, Integer> mapa = new HashMap<>();

        for (Cliente c : clientes) {
            for (Venta v : c.getVentas()) {
                for (LineaVenta lv : v.getLineasVenta()) {
                    int id = lv.getArticulo().getIdArticulo();
                    mapa.put(id, mapa.getOrDefault(id, 0) + lv.getCantidad());
                }
            }
        }

        if (mapa.isEmpty()) {
            System.out.println("  No hay ventas registradas.");
            return;
        }

        System.out.printf("  %-5s %-30s %s%n", "ID", "Artículo", "Uds. vendidas");
        System.out.println("  -----------------------------------------------");
        for (Map.Entry<Integer, Integer> entry : mapa.entrySet()) {
            Articulo a = buscarArticulo(entry.getKey());
            if (a != null) {
                System.out.printf("  %-5d %-30s %d%n",
                        a.getIdArticulo(), a.getNombre(), entry.getValue());
            }
        }
        System.out.println("========================================\n");
    }

    // ──────────────────────────────────────────
    //  CU3: Tasación del almacén  ← IMPLEMENTADO
    // ──────────────────────────────────────────

    public void tasacionAlmacen() {
        System.out.println("\n========================================");
        System.out.println("      TASACIÓN DEL ALMACÉN");
        System.out.println("========================================");
        System.out.printf("  %-5s %-30s %-10s %-12s %s%n",
                "ID", "Artículo", "Uds. stock", "Precio neto", "Importe neto");
        System.out.println("  ---------------------------------------------------------------");

        double totalAlmacen = 0;

        for (Articulo a : articulos) {
            double importeNeto = a.getUnidadesStock() * a.getPrecioNeto();
            totalAlmacen += importeNeto;
            System.out.printf("  %-5d %-30s %-10d %-12.2f %.2f€%n",
                    a.getIdArticulo(),
                    a.getNombre(),
                    a.getUnidadesStock(),
                    a.getPrecioNeto(),
                    importeNeto);
        }

        System.out.println("  ---------------------------------------------------------------");
        System.out.printf("  VALOR TOTAL INVERTIDO EN ALMACÉN: %.2f€%n", totalAlmacen);
        System.out.println("========================================\n");
    }

    // ──────────────────────────────────────────
    //  Extra: Artículos bajo stock mínimo
    // ──────────────────────────────────────────

    public void articulosBajoStock() {
        System.out.println("\n========================================");
        System.out.println("  ARTÍCULOS CON STOCK BAJO MÍNIMO");
        System.out.println("========================================");
        boolean hayAlguno = false;
        for (Articulo a : articulos) {
            if (a.tieneStockBajoMinimo()) {
                System.out.printf("  [!] %-30s | Stock: %d | Mínimo: %d%n",
                        a.getNombre(), a.getUnidadesStock(), a.getStockMinimo());
                hayAlguno = true;
            }
        }
        if (!hayAlguno) System.out.println("  Todos los artículos tienen stock suficiente.");
        System.out.println("========================================\n");
    }

    // ──────────────────────────────────────────
    //  Extra: Clientes con ventas < 1000€
    // ──────────────────────────────────────────

    public void clientesVentasBajas() {
        System.out.println("\n========================================");
        System.out.println("  CLIENTES CON VENTAS TOTALES < 1000€");
        System.out.println("========================================");
        boolean hayAlguno = false;
        for (Cliente c : clientes) {
            if (c.getTotalVentas() < 1000.0) {
                System.out.printf("  NIF: %-12s | %-25s | Total: %.2f€%n",
                        c.getNif(), c.getNombre(), c.getTotalVentas());
                hayAlguno = true;
            }
        }
        if (!hayAlguno) System.out.println("  No hay clientes con ventas por debajo de 1000€.");
        System.out.println("========================================\n");
    }
}
