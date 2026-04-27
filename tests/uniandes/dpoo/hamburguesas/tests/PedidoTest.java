package uniandes.dpoo.hamburguesas.tests;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import uniandes.dpoo.hamburguesas.mundo.*;

public class PedidoTest {

    private Pedido pedido;
    private ProductoMenu productoMenu;
    private ProductoAjustado productoAjustado;
    private Combo combo;
    
    @BeforeEach
    public void setUp() {

    		this.pedido = new Pedido("Pepe", "Calle 123 # 45-67");

        this.productoMenu = new ProductoMenu("corral", 14000);

        ProductoMenu corralQueso = new ProductoMenu("corral queso", 16000);
        this.productoAjustado = new ProductoAjustado(corralQueso);
        this.productoAjustado.agregarIngrediente(new Ingrediente("suero costeño", 3000));
        this.productoAjustado.eliminarIngrediente(new Ingrediente("piña", 2500));

        ArrayList<ProductoMenu> itemsCombo = new ArrayList<>();
        itemsCombo.add(new ProductoMenu("corral", 14000));
        itemsCombo.add(new ProductoMenu("papas medianas", 5500));
        itemsCombo.add(new ProductoMenu("gaseosa", 5000));
        this.combo = new Combo("combo corral", 0.1, itemsCombo);

        this.pedido.agregarProducto(productoMenu);
        this.pedido.agregarProducto(productoAjustado);
        this.pedido.agregarProducto(combo);
    }
    
    @Test
    public void getIdPedidoTest() {
        Pedido otro = new Pedido("Pablo", "Cra 1");
        assertEquals(this.pedido.getIdPedido() + 1, otro.getIdPedido());
    }
    
    @Test
    public void getNombreClienteTest() {
        assertEquals("Pepe", this.pedido.getNombreCliente());
    }

    @Test
    public void getPrecioTotalPedidoTest() {
        assertEquals(65509, this.pedido.getPrecioTotalPedido());
    }

    @Test
    public void generarTextoFacturaTest() {
        String esperado =
            "Cliente: Pepe\n" +
            "Dirección: Calle 123 # 45-67\n" +
            "----------------\n" +
            productoMenu.generarTextoFactura() +
            productoAjustado.generarTextoFactura() +
            combo.generarTextoFactura() +
            "----------------\n" +
            "Precio Neto:  55050\n" +
            "IVA:          10459\n" +
            "Precio Total: 65509\n";

        assertEquals(esperado, this.pedido.generarTextoFactura());
    }

    @Test
    public void guardarFacturaTest(@TempDir File carpetaTemporal) throws IOException {
        File archivo = new File(carpetaTemporal, "factura_test.txt");
        this.pedido.guardarFactura(archivo);

        assertTrue(archivo.exists());

        String contenidoArchivo = Files.readString(archivo.toPath());
        assertEquals(this.pedido.generarTextoFactura(), contenidoArchivo);
    }
    
    @Test
    public void debugTest() {
        System.out.println(new File(".").getAbsolutePath());
    }

}
