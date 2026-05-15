package tiendaropa;

public class Main {

    public static void main(String[] args) {

        Tienda tienda = new Tienda();

        // ══════════════════════════════════════════════════════
        //  CARGA INICIAL DE DATOS
        // ══════════════════════════════════════════════════════

        // --- Artículos ---
        // idArticulo, nombre, unidadesStock, stockMinimo, precioNeto, precioVentaPublico
        Articulo a1  = new Articulo(1,  "Camiseta básica blanca",      45, 10, 5.20,  12.99);
        Articulo a2  = new Articulo(2,  "Camiseta básica negra",        38, 10, 5.20,  12.99);
        Articulo a3  = new Articulo(3,  "Pantalón vaquero slim",        22, 8,  18.50, 49.95);
        Articulo a4  = new Articulo(4,  "Pantalón chino beige",         15, 8,  14.00, 39.95);
        Articulo a5  = new Articulo(5,  "Sudadera con capucha",         30, 5,  12.00, 32.99);
        Articulo a6  = new Articulo(6,  "Vestido floral verano",        18, 6,  16.00, 44.95);
        Articulo a7  = new Articulo(7,  "Chaqueta de punto gris",       12, 5,  22.00, 59.99);
        Articulo a8  = new Articulo(8,  "Falda midi cuadros",            7, 5,  11.00, 29.95);
        Articulo a9  = new Articulo(9,  "Zapatillas blancas",           20, 8,  25.00, 69.99);
        Articulo a10 = new Articulo(10, "Cinturón de cuero marrón",      4, 6,   8.50, 22.99);  // bajo mínimo
        Articulo a11 = new Articulo(11, "Bufanda lana merino",           3, 5,   9.00, 24.99);  // bajo mínimo
        Articulo a12 = new Articulo(12, "Gorra visera negra",           25, 5,   4.50, 14.99);

        tienda.addArticulo(a1);  tienda.addArticulo(a2);  tienda.addArticulo(a3);
        tienda.addArticulo(a4);  tienda.addArticulo(a5);  tienda.addArticulo(a6);
        tienda.addArticulo(a7);  tienda.addArticulo(a8);  tienda.addArticulo(a9);
        tienda.addArticulo(a10); tienda.addArticulo(a11); tienda.addArticulo(a12);

        // --- Clientes ---
        // nif, nombre, kmsDesedeSede, direccion
        Cliente c1 = new Cliente("12345678A", "Laura García Ruiz",      5.2,  "Calle Mayor 10, Almendralejo");
        Cliente c2 = new Cliente("87654321B", "Carlos Pérez Morales",   12.7, "Avda. Extremadura 45, Mérida");
        Cliente c3 = new Cliente("11223344C", "María Sánchez Díaz",      3.0, "Plaza España 2, Almendralejo");
        Cliente c4 = new Cliente("44332211D", "Antonio López Flores",   28.5, "C/ Olivenza 8, Badajoz");
        Cliente c5 = new Cliente("55667788E", "Elena Martín Vega",       8.1, "C/ Concordia 17, Almendralejo");

        tienda.addCliente(c1); tienda.addCliente(c2); tienda.addCliente(c3);
        tienda.addCliente(c4); tienda.addCliente(c5);

        // --- Ventas ---

        // Ventas cliente 1 (Laura García)
        Venta v1 = new Venta(1, "2025-01-10");
        v1.addLineaVenta(new LineaVenta(a1, 2, 12.99));   // 2 camisetas blancas
        v1.addLineaVenta(new LineaVenta(a3, 1, 49.95));   // 1 pantalón vaquero
        c1.addVenta(v1);

        Venta v2 = new Venta(2, "2025-03-22");
        v2.addLineaVenta(new LineaVenta(a6, 1, 44.95));   // 1 vestido floral
        v2.addLineaVenta(new LineaVenta(a9, 1, 69.99));   // 1 zapatillas
        c1.addVenta(v2);

        // Ventas cliente 2 (Carlos Pérez) — total < 1000€, apto campaña
        Venta v3 = new Venta(3, "2025-02-14");
        v3.addLineaVenta(new LineaVenta(a5, 1, 32.99));   // 1 sudadera
        v3.addLineaVenta(new LineaVenta(a12, 2, 14.99));  // 2 gorras
        c2.addVenta(v3);

        // Ventas cliente 3 (María Sánchez)
        Venta v4 = new Venta(4, "2025-01-30");
        v4.addLineaVenta(new LineaVenta(a2, 3, 12.99));   // 3 camisetas negras
        v4.addLineaVenta(new LineaVenta(a7, 1, 59.99));   // 1 chaqueta
        v4.addLineaVenta(new LineaVenta(a10, 1, 22.99));  // 1 cinturón
        c3.addVenta(v4);

        Venta v5 = new Venta(5, "2025-04-05");
        v5.addLineaVenta(new LineaVenta(a4, 2, 39.95));   // 2 pantalones chinos
        v5.addLineaVenta(new LineaVenta(a8, 1, 29.95));   // 1 falda midi
        c3.addVenta(v5);

        // Ventas cliente 4 (Antonio López) — total < 1000€, apto campaña
        Venta v6 = new Venta(6, "2025-03-01");
        v6.addLineaVenta(new LineaVenta(a11, 1, 24.99));  // 1 bufanda
        c4.addVenta(v6);

        // Ventas cliente 5 (Elena Martín)
        Venta v7 = new Venta(7, "2025-02-20");
        v7.addLineaVenta(new LineaVenta(a1, 1, 12.99));
        v7.addLineaVenta(new LineaVenta(a5, 2, 32.99));
        v7.addLineaVenta(new LineaVenta(a9, 1, 69.99));
        c5.addVenta(v7);

        Venta v8 = new Venta(8, "2025-05-10");
        v8.addLineaVenta(new LineaVenta(a3, 2, 49.95));
        v8.addLineaVenta(new LineaVenta(a6, 1, 44.95));
        v8.addLineaVenta(new LineaVenta(a7, 1, 59.99));
        c5.addVenta(v8);

        // ══════════════════════════════════════════════════════
        //  EJECUCIÓN DE CASOS DE USO
        // ══════════════════════════════════════════════════════

        // CU implementado: Tasación del almacén
        tienda.tasacionAlmacen();

        // Los otros dos casos de uso (demostración)
        tienda.listadoVentasCliente("12345678A");
        tienda.resumenArticulosVendidos();

        // Extras
        tienda.articulosBajoStock();
        tienda.clientesVentasBajas();
    }
}
