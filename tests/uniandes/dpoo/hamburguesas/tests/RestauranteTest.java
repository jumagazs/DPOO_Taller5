package uniandes.dpoo.hamburguesas.tests;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import uniandes.dpoo.hamburguesas.mundo.*;
import uniandes.dpoo.hamburguesas.excepciones.*;


public class RestauranteTest {
	
    private ProductoMenu productoMenu;
    private Restaurante restaurante;
	
	@BeforeEach
	public void setUp() {
		
		this.restaurante = new Restaurante();

        this.productoMenu = new ProductoMenu("corral", 14000);



	}

	
	@Test
	public void iniciarPedidoTest() throws YaHayUnPedidoEnCursoException {
		this.restaurante.iniciarPedido("Pepe", "Calle 123 # 45-67");
		Pedido pedidoActual = this.restaurante.getPedidoEnCurso();
		assertNotNull(pedidoActual);
		assertEquals("Pepe", pedidoActual.getNombreCliente());
		YaHayUnPedidoEnCursoException ex = assertThrows(YaHayUnPedidoEnCursoException.class, () -> this.restaurante.iniciarPedido("Pablo", "Calle 13"));
		assertTrue(ex.getMessage().contains("Pepe"));
		assertTrue(ex.getMessage().contains("Pablo"));
		
	}
	
	
	@Test
	public void cerrarYGuardarPedidoTest() throws YaHayUnPedidoEnCursoException, NoHayPedidoEnCursoException, IOException {
		NoHayPedidoEnCursoException ex = assertThrows(NoHayPedidoEnCursoException.class, () -> this.restaurante.cerrarYGuardarPedido());
		assertEquals("Actualmente no hay un pedido en curso", ex.getMessage());

	    this.restaurante.iniciarPedido("Pepe", "Calle 123");
	    this.restaurante.getPedidoEnCurso().agregarProducto(this.productoMenu);
	    int idPedido = this.restaurante.getPedidoEnCurso().getIdPedido();

	    this.restaurante.cerrarYGuardarPedido();

	    assertNull(this.restaurante.getPedidoEnCurso());

	    File archivoFactura = new File("./facturas/factura_" + idPedido + ".txt");
	    assertTrue(archivoFactura.exists());

	    assertEquals(1, this.restaurante.getPedidos().size());
	    assertEquals(idPedido, this.restaurante.getPedidos().get(0).getIdPedido());

	    archivoFactura.delete();
	}
	
	@Test
	public void cargarIngredientesTest() throws HamburguesaException, IOException {
	    File archivoIngredientes = new File("tests/data/ingredientes.txt");
	    File archivoMenu = new File("tests/data/menu.txt");
	    File archivoCombos = new File("tests/data/combos.txt");

	    this.restaurante.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombos);
	    assertEquals(3, this.restaurante.getIngredientes().size());
	    assertEquals("lechuga", this.restaurante.getIngredientes().get(0).getNombre());
	    assertEquals(1000, this.restaurante.getIngredientes().get(0).getCostoAdicional());

	    Restaurante restauranteRepetido = new Restaurante();
	    File archivoIngredientesRep = new File("tests/data/ingredientesRepetido.txt");
	    IngredienteRepetidoException ex = assertThrows(IngredienteRepetidoException.class,() -> restauranteRepetido.cargarInformacionRestaurante(archivoIngredientesRep, archivoMenu, archivoCombos));
	    assertEquals("El ingrediente lechuga está repetido", ex.getMessage());
	}

	@Test
	public void cargarMenuTest() throws HamburguesaException, IOException {
	    File archivoIngredientes = new File("tests/data/ingredientes.txt");
	    File archivoMenu = new File("tests/data/menu.txt");
	    File archivoCombos = new File("tests/data/combos.txt");

	    this.restaurante.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombos);
	    assertEquals(5, this.restaurante.getMenuBase().size());
	    assertEquals("corral", this.restaurante.getMenuBase().get(0).getNombre());
	    assertEquals(14000, this.restaurante.getMenuBase().get(0).getPrecio());

	    Restaurante restauranteRepetido = new Restaurante();
	    File archivoMenuRep = new File("tests/data/menuRepetido.txt");
	    ProductoRepetidoException ex = assertThrows(ProductoRepetidoException.class,() -> restauranteRepetido.cargarInformacionRestaurante(archivoIngredientes, archivoMenuRep, archivoCombos));
	    assertEquals("El producto corral está repetido", ex.getMessage());
	}

	@Test
	public void cargarCombosTest() throws HamburguesaException, IOException {
	    File archivoIngredientes = new File("tests/data/ingredientes.txt");
	    File archivoMenu = new File("tests/data/menu.txt");
	    File archivoCombos = new File("tests/data/combos.txt");

	    this.restaurante.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombos);
	    assertEquals(2, this.restaurante.getMenuCombos().size());
	    assertEquals("combo corral", this.restaurante.getMenuCombos().get(0).getNombre());
	

	    Restaurante restauranteRep = new Restaurante();
	    File archivoCombosRep = new File("tests/data/combosRepetido.txt");
	    ProductoRepetidoException ex = assertThrows(ProductoRepetidoException.class,() -> restauranteRep.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombosRep));
	    assertEquals("El producto combo corral está repetido", ex.getMessage());
	    
	    Restaurante restauranteFaltante = new Restaurante();
	    File archivoCombosFalt = new File("tests/data/combosFalta.txt");
	    ProductoFaltanteException ex2 = assertThrows(ProductoFaltanteException.class,() -> restauranteFaltante.cargarInformacionRestaurante(archivoIngredientes, archivoMenu, archivoCombosFalt));
	    assertEquals("El producto criolla no aparece en la información del restaurante", ex2.getMessage());
	}
	
}
