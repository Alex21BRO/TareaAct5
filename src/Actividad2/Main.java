package Actividad2;


import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Proveedor> proveedores = new ArrayList<>();
        ArrayList<Pedido> pedidos = new ArrayList<>();
        Mercancia m1 = new Mercancia(1, "hola", LocalDate.of(2025, 2, 12), 1);
        System.out.println(m1);
        Mercancia m2 = new Mercancia(2, "Shampoo", LocalDate.of(2024, 12, 12), 24);
        System.out.println(m2);
        Proveedor p1 = new Proveedor("2721731562", "Alimentos Ochoa", "Orizaba Ver.");
        Proveedor p2 = new Proveedor("2721731563", "Alimentos Ocho", "Orizaba Ver.");
        Proveedor p3 = new Proveedor("2721731561", "Alimentos Ochoa", "Orizaba Ver.");
        proveedores.add(p1);
        proveedores.add(p2);
        proveedores.add(p3);


        for (Proveedor p : proveedores) {
            System.out.println(p);
        }
        for (Pedido p : pedidos) {
            System.out.println(p);
        }
        Pedido pedido1=new Pedido("Alimentos Ochoa",122,LocalDate.of(2024,12,2));
        System.out.println(pedido1);
        pedidos.add(pedido1);
    }
}
