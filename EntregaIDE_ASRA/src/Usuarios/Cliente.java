package Usuarios;

import java.util.HashSet;

import Pedidios.Pedido;

public class Cliente extends Usuario{
	private HashSet<Pedido> pedidos;
	
	public Cliente(String nombre, String email, String telefono) {
		super(nombre, email, telefono);
		this.pedidos= new HashSet<>();
	}
	
	public void addPedido(Pedido pedido) {
		if(pedido != null) {
			this.pedidos.add(pedido);
		}
	}
	
	public HashSet<Pedido> getPedidos() {
		return pedidos;
	}

	public void setPedidos(HashSet<Pedido> pedidos) {
		this.pedidos = pedidos;
	}

	@Override
	public String toString() {
		return "Cliente["+super.toString()+"]";
	}
}
