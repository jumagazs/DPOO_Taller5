package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.*;

public class ProductoAjustadoTest {
	
	private ProductoMenu productoMenu;
	private ProductoAjustado productoAjustado;
	private Ingrediente ingredienteAñadido;
	private Ingrediente ingredienteEliminado;

	@BeforeEach
	public void setUp() {
		this.productoMenu = new ProductoMenu("corral",14000);
		this.productoAjustado = new ProductoAjustado(this.productoMenu);
		this.ingredienteAñadido = new Ingrediente("suero costeño", 3000);
		this.ingredienteEliminado = new Ingrediente("piña", 2500);
		this.productoAjustado.agregarIngrediente(ingredienteAñadido);
		this.productoAjustado.eliminarIngrediente(ingredienteEliminado);
	}
	
	@Test
	public void getNombreTest() {
		assertEquals("corral", this.productoAjustado.getNombre());
	}
	
	@Test
	public void getPrecioTest() {
		assertEquals(17000, this.productoAjustado.getPrecio());
	}	
	
	
	
	@Test
	public void generarTextoFacturaTest() {
		String textoFacturaEsperado = "corral    +suero costeño                3000    -piña            17000\n";
		assertEquals(textoFacturaEsperado, this.productoAjustado.generarTextoFactura());
	}

}
