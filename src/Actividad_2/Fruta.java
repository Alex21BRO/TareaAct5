package Actividad_2;

import java.util.ArrayList;
import java.util.List;

public class Fruta {
    private String nombre;
    private float hectareasTotales;
    private ArrayList<PeriodoCosecha> periodos;
    public Fruta(String nombre, float hectareasTotales) {
        this.nombre = nombre;
        this.hectareasTotales = hectareasTotales;
        this.periodos = new ArrayList<>();
    }
    public void getNombre(){
        this.nombre = nombre;
    }
    public void agregarPeriodo(PeriodoCosecha p){
        periodos.add(p);
    }
    public double calcularCostoPeriodo (int indice){
        PeriodoCosecha p=periodos.get(indice);
        return hectareasTotales*p.getToneladasPorHectarea()*p.getCostoProduccionTon();
    }
    public double calcularGananciaPeriodo (int indice){
        PeriodoCosecha p=periodos.get(indice);
        double ingresos=hectareasTotales*p.getToneladasPorHectarea()*p.getVentaPromedioTon();
        return ingresos-calcularCostoPeriodo(indice);
    }


}
