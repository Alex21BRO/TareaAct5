package Practica2;

import java.time.LocalDate;

public class Principal {
    public static void main(String[] args) {
        Proveedor proveedor,proveedor2;
        proveedor=new Proveedor("COCA","2721731562","ORIZABA VER");
        Mercancia m1=new Mercancia("Refrescos",245, LocalDate.of(2026,03,23),25);
        m1.addProveedor(proveedor);
        Pedido pedidito;
        pedidito=new Pedido(234,LocalDate.of(2026,12,13),234,
                LocalDate.of(2027,1,14),"COCA",proveedor);

        System.out.println(m1);
        System.out.println(pedidito);
    }
}
