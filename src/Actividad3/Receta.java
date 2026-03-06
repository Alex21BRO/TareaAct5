package Actividad3;
import java.util.List;
import java.util.ArrayList;

public class Receta {
    private List<String> medicamentos = new ArrayList<>() ;
    private String recomendaciones;
    public Receta(List<String> medicamentos, String recomendaciones) {
        this.medicamentos = medicamentos;
        this.recomendaciones = recomendaciones;
    }

    @Override
    public String toString() {
        return "Receta{" +
                "medicamentos=" + medicamentos +
                ", recomendaciones='" + recomendaciones + '\'' +
                '}';
    }
}


