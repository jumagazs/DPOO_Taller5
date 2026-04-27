package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import uniandes.dpoo.hamburguesas.mundo.Producto;
import uniandes.dpoo.hamburguesas.mundo.*;

public class ProductoMenuTest {
	
	private ProductoMenu productoMenu;

	@BeforeEach
	public void setUp() {
		this.productoMenu = new ProductoMenu("corral",14000);
	}
	
	@Test
	public void getNombreTest() {
		assertEquals("corral", this.productoMenu.getNombre());
	}
	
	@Test
	public void getPrecioTest() {
		assertEquals(14000, this.productoMenu.getPrecio());
	}
	
	
	
	@Test
	public void generarTextoFacturaTest() {
		String textoFacturaEsperado = "corral\n            14000\n";
		assertEquals(textoFacturaEsperado, this.productoMenu.generarTextoFactura());
	}
}
