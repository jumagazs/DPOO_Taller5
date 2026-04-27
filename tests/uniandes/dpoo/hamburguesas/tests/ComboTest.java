package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ComboTest {
	private ProductoMenu productoMenu1;
	private ProductoMenu productoMenu2;
	private ProductoMenu productoMenu3;
	private ArrayList<ProductoMenu> items;
	private ProductoAjustado productoAjustado;
	
	private Combo combo;
		
	

	@BeforeEach
	public void setUp() {
		this.productoMenu1 = new ProductoMenu("corral",14000);
		this.productoMenu2 = new ProductoMenu("papas medianas",5500);
		this.productoMenu3 = new ProductoMenu("gaseosa",5000);
		
		this.items = new ArrayList<>();
		this.items.add(productoMenu1);
		this.items.add(productoMenu2);
		this.items.add(productoMenu3);
		
		this.combo = new Combo("combo corral", 0.1, items);
	}
	
	@Test
	public void getNombreTest() {
		assertEquals("combo corral", this.combo.getNombre());
	}
	
	@Test
	public void getPrecioTest() {
		assertEquals(22050, this.combo.getPrecio());
	}
	
	
	
	@Test
	public void generarTextoFacturaTest() {
		String textoFacturaEsperado = "Combo combo corral\n Descuento: 0.1\n            22050\n";
		assertEquals(textoFacturaEsperado, this.combo.generarTextoFactura());
	}
}
