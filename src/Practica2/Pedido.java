package Practica2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String identificaProveedor;
    private int cantidadPedida;
    private LocalDate fechaPedido;
    private int cantidadRecibida;
    private LocalDate fechaRecibido;
    private Proveedor proveedor;
    public Pedido(int cantidadPedida, LocalDate fechaPedido, int cantidadRecibido, LocalDate fechaRecibido,
                  String identificaProveedor,
                  Proveedor proveedor) {
        this.cantidadPedida = cantidadPedida;
        this.fechaPedido = fechaPedido;
        this.cantidadRecibida = cantidadRecibida;
        this.fechaRecibido = fechaRecibido;
        this.identificaProveedor = identificaProveedor;
        this.proveedor = proveedor;
    }
    public Proveedor getProveedor() {
        return this.proveedor;
    }
    public LocalDate getFechaPedido() {
        return this.fechaPedido;
    }
    public int getCantidadPedida() {
        return this.cantidadPedida;
    }
    public LocalDate getFechaRecibido() {
        return this.fechaRecibido;
    }
    public int getCantidadRecibida() {
        return this.cantidadRecibida;
    }
    public void setDatosLlegada(int cantidadRecibida, LocalDate fechaRecibido) {
        this.cantidadRecibida = cantidadRecibida;
        this.fechaRecibido = fechaRecibido;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "identificaProveedor='" + identificaProveedor + '\'' +
                ", cantidadPedida=" + cantidadPedida +
                ", fechaPedido=" + fechaPedido +
                ", cantidadRecibida=" + cantidadRecibida +
                ", fechaRecibido=" + fechaRecibido +
                ", proveedor=" + proveedor +
                '}';
    }
}
