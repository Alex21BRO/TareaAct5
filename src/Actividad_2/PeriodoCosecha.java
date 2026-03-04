package Actividad_2;

public class PeriodoCosecha  {

    private String nombrePeriodo;
    private float toneladasPorHectarea;
    private float costoProduccionTon;
    private float ventaPromedioTon;
    public PeriodoCosecha(String nombrePeriodo, float toneladasPorHectarea, float costoProduccionTon, float ventaPromedioTon) {
        this.nombrePeriodo = nombrePeriodo;
        this.toneladasPorHectarea = toneladasPorHectarea;
        this.costoProduccionTon = costoProduccionTon;
        this.ventaPromedioTon = ventaPromedioTon;
    }

    public float getToneladasPorHectarea() {
        return toneladasPorHectarea;
    }
    public float getCostoProduccionTon() {
        return costoProduccionTon;
    }
    public float getVentaPromedioTon() {
        return ventaPromedioTon;
    }
    public String getNombrePeriodo() {
        return nombrePeriodo;
    }

}
