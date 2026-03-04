package Actividad_2;

public class Principal {
    public static void main(String[] args) {
         Fruta frutita=new Fruta("Mango",1.5F);
         frutita.agregarPeriodo(new PeriodoCosecha("TEMPORADA SECA",23.0F,150.0F,400.0F));
         frutita.agregarPeriodo(new PeriodoCosecha("TEMPORADA LLUVIA",12.0f,200.0f,120.0f ));
        System.out.println("GANANCIA ESTIMADA"+frutita.calcularGananciaPeriodo(0) );
    }
}
