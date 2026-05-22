package Productos;

import java.util.Objects;

import enums.empresa.CategoriaProducto;



public class Producto {
	private String nombre;
	private double precio;
	private CategoriaProducto categoria;
	
	public Producto(String nombre, double precio, CategoriaProducto categoria) {
		this.nombre=nombre;
		this.precio=precio;
		this.categoria=categoria;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre=nombre;
	}
	
	public double getPrecio() {
		return precio;
	}
	
	public void setPrecio(double precio) {
		this.precio=precio;
	}
	
	public CategoriaProducto getCategoria() {
		return categoria;
	}
	
	public void setCategoria(CategoriaProducto categoria) {
		this.categoria=categoria;
	}
	
	@Override
	public boolean equals(Object o) {
		if (this==o) return true;
		if (o==null || getClass() != o.getClass()) return false;
		Producto producto = (Producto) o;
		return Objects.equals(nombre, producto.nombre);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(nombre);
	}
	
	@Override
	public String toString() {
		return String.format("%s (%s) - %.2f€", nombre, categoria, precio);
	}
}
