package Pedidios;

import java.time.LocalDateTime;
import java.util.HashSet;

import Productos.Producto;
import Usuarios.Cliente;
import Usuarios.Repartidor;
import enums.empresa.EstadoPedido;
import enums.empresa.EstadoRepartidor;

public class Pedido {
	private String idPedido;
	private LocalDateTime fechaPedido;
	private EstadoPedido estado;
	private Cliente cliente;
	private Repartidor repartidor;
	private HashSet<Producto> productos;
	private double total;
	
	public Pedido(String idPedido, Cliente cliente) {
		this.idPedido=idPedido;
		this.cliente=cliente;
		this.fechaPedido=LocalDateTime.now();
		this.estado=EstadoPedido.PENDIENTE;
		this.productos=new HashSet<>();
		this.total=0.0;
		this.repartidor=null;
	}
	
	
	
	public String getIdPedido() {
		return idPedido;
	}



	public void setIdPedido(String idPedido) {
		this.idPedido = idPedido;
	}



	public LocalDateTime getFechaPedido() {
		return fechaPedido;
	}



	public void setFechaPedido(LocalDateTime fechaPedido) {
		this.fechaPedido = fechaPedido;
	}



	public EstadoPedido getEstado() {
		return estado;
	}



	public void setEstado(EstadoPedido estado) {
		this.estado = estado;
	}



	public Cliente getCliente() {
		return cliente;
	}



	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}



	public Repartidor getRepartidor() {
		return repartidor;
	}



	public void setRepartidor(Repartidor repartidor) {
		this.repartidor = repartidor;
	}
	

	public HashSet<Producto> getProductos() {
		return productos;
	}



	public void setProductos(HashSet<Producto> productos) {
		this.productos = productos;
	}



	public double getTotal() {
		return total;
	}



	public void setTotal(double total) {
		this.total = total;
	}



	public boolean agregarProducto(Producto producto) {
		if (producto==null) return false;
		
		if(productos.contains(producto)) {
			System.out.println("Error: El producto "+producto.getNombre()+" ya está en el pedido.");
			return false;
		}
		
		productos.add(producto);
		calcularTotal();
		return true;
	}
	
	private void calcularTotal() {
		double suma=0;
		for (Producto p: productos) {
			suma+= p.getPrecio();
		}
		
		this.total=suma;
	}
	
	public boolean asignarRepartidor(Repartidor repartidor) {
		if (repartidor == null) return false;
		
		if (repartidor.getEstado() != EstadoRepartidor.DISPONIBLE) {
			System.out.println("Error: El repartidor "+repartidor.getNombre()+" no está disponible.");
			return false;
		}
		
		if (productos.isEmpty()) {
			System.out.println("Error: No se puede asignar repartidor a un pedido sin productos.");
			return false;
		}
		
		this.repartidor=repartidor;
		this.estado=EstadoPedido.EN_REPARTO;
		repartidor.setEstado(EstadoRepartidor.OCUPADO);
		
		System.out.println("Pedido "+idPedido+" asignado a "+repartidor.getNombre()+". Estado: En_Reparto.");
		return true;
	}
	
	public boolean entregarPedido() {
		if(this.estado != EstadoPedido.EN_REPARTO) {
			System.out.println("Error: No se pueden entregar un pedido que no esté EN_REPARTO");
			return false;
		}
		
		this.estado=EstadoPedido.ENTREGADO;
		if (this.repartidor != null) {
			this.repartidor.setEstado(EstadoRepartidor.DISPONIBLE);
		}
		
		System.out.println("Pedido "+idPedido+" Entregado. Repartidor vuelve a estar Disponible.");
		return true;
	}
	
	public void cancelarPedido() {
        if (this.estado == EstadoPedido.ENTREGADO || this.estado == EstadoPedido.CANCELADO) {
            throw new IllegalStateException("No se puede cancelar un pedido que ya ha sido entregado o cancelado.");
        }
        if (this.estado == EstadoPedido.EN_REPARTO && this.repartidor != null) {
            this.repartidor.setEstado(EstadoRepartidor.DISPONIBLE);
        }
        this.setEstado(EstadoPedido.CANCELADO);
        System.out.println("Pedido " + this.idPedido + " cancelado. Estado: " + this.estado);
    }



	@Override
	public String toString() {
        return "Pedido ID: " + idPedido + 
               "\nCliente: " + cliente.getNombre() + 
               "\nEstado: " + estado + 
               "\nProductos: " + productos.size() + 
               "\nTotal: " + String.format("%.2f€", total) +
               "\nRepartidor: " + (repartidor != null ? repartidor.getNombre() : "No asignado");
    }
}
