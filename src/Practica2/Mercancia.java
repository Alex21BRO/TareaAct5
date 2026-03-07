package Practica2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Mercancia {
    private String nombre;
    private int existencia;
    private LocalDate fechaDeUltimaEntrada;
    private int puntoReorden;
    private List<Proveedor> proveedores;
    private List<Pedido> historialPedidos;

    public Mercancia(String nombre, int existencia, LocalDate fechaDeUltimaEntrada, int puntoReorden) {
        this.nombre=nombre;
        this.existencia=existencia;
        this.fechaDeUltimaEntrada=fechaDeUltimaEntrada;
        this.puntoReorden=puntoReorden;
        this.proveedores=new ArrayList<>();

    }
    public String getNombre(String nombre1){
        return nombre;
    }
    public int getExistencia(int existencia1){
        return existencia;
    }
    public LocalDate getFechaDeUltimaEntrada(LocalDate fechaDeUltimaEntrada) {
        return fechaDeUltimaEntrada;
    }
    public int getPuntoReorden(int puntoReorden1) {
        return puntoReorden;
    }
    public void addProveedor(Proveedor proveedor) {
        proveedores.add(proveedor);
    }
    public void registrarLlegadaDePedido(Pedido p, int cantidadQueLlego) {
        p.setDatosLlegada(cantidadQueLlego,LocalDate.now());
        this.existencia += cantidadQueLlego;

        this.fechaDeUltimaEntrada = LocalDate.now();
    }
    @Override
    public String toString() {
        return "Mercancia{" +
                "nombre='" + nombre + '\'' +
                ", existencia=" + existencia +
                ", fechaDeUltimaEntrada=" + fechaDeUltimaEntrada +
                ", puntoReorden=" + puntoReorden +
                ", proveedores=" + proveedores +
                '}';
    }
}

