package Ejecutable;

import Pedidios.Pedido;
import Productos.Producto;
import Usuarios.Cliente;
import Usuarios.Repartidor;
import enums.empresa.CategoriaProducto;

public class Main {
	public static void main(String[] args) {
		System.out.println("===SISTEMA DE GESTIÓN DE PEDIDOS DE COMIDA===");
		
		Producto p1 = new Producto("Hamburguesa Completa", 12.50, CategoriaProducto.COMIDA);
        Producto p2 = new Producto("Refresco de Cola", 2.50, CategoriaProducto.BEBIDA);
        
        Cliente cliente = new Cliente("Juan Pérez", "juan@email.com", "600111222");
        Repartidor repartidor = new Repartidor("Carlos Veloz", "carlos@reparto.com", "600333444", "Zona Centro");

        System.out.println("\n--- Estado Inicial ---");
        System.out.println(cliente);
        System.out.println(repartidor);
        
        Pedido pedido1 = new Pedido("PED-001", cliente);
        cliente.addPedido(pedido1);
        
        System.out.println("\n--- Añadiendo Productos ---");
        pedido1.agregarProducto(p1);
        pedido1.agregarProducto(p2);
        pedido1.agregarProducto(p1);
        
        System.out.println("Total del pedido: " + pedido1.getTotal() + "€");
        
        System.out.println("\n--- Asignando Repartidor ---");
        
        pedido1.entregarPedido();
        
        pedido1.asignarRepartidor(repartidor);
        
        System.out.println("Estado Pedido: " + pedido1.getEstado());
        System.out.println("Estado Repartidor: " + repartidor.getEstado());
        
        System.out.println("\n--- Finalizando Entrega ---");
        pedido1.entregarPedido();
        
        System.out.println("Estado Pedido: " + pedido1.getEstado());
        System.out.println("Estado Repartidor: " + repartidor.getEstado());

        System.out.println("\n--- Resumen Final del Pedido ---");
        System.out.println(pedido1);
	}
}
