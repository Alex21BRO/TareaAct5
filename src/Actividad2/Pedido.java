package Actividad2;

import java.time.LocalDate;

public class Pedido {
private String identificaProveedor;
private int cantidadPedido;
private LocalDate fechaPedido;

public Pedido(String nombreProveedor, int cantidadPedido, LocalDate fechaPedido) {
    this.identificaProveedor = nombreProveedor;
    this.cantidadPedido = cantidadPedido;
    this.fechaPedido = fechaPedido;
}
    public String getIdentificaProveedor() {
    return identificaProveedor;
    }
    public void setIdentificaProveedor(String identificaProveedor) {
    this.identificaProveedor = identificaProveedor;

    }

    public void setCantidadPedido(int cantidadPedido) {
        this.cantidadPedido = cantidadPedido;
    }
    public LocalDate getFechaPedido(){
    return fechaPedido;
    }

    @Override
    public String toString() {
        return "PROVEEDOR IDENTIFICADO:\t"+identificaProveedor+" "+"CANTIDAD DE PEDIDO:\t"+cantidadPedido+"\t"+"FECHA DE PEDIDO:\t"+fechaPedido;
    }
}
