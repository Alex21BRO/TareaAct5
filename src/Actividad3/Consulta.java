package Actividad3;
import java.time.LocalDate;
import java.util.List;
public class Consulta {
    private LocalDate fecha;
    private List<String> sintomas; // Incluye temperatura, peso, etc.
    private List<String> diagnostico;
    private Receta receta;

    public Consulta(LocalDate fecha, List<String> sintomas, List<String> diagnostico, Receta receta) {
        this.fecha = fecha;
        this.sintomas = sintomas;
        this.diagnostico = diagnostico;
        this.receta = receta;
    }

    @Override
    public String toString() {
        return "Consulta{" +
                "fecha=" + fecha +
                ", sintomas=" + sintomas +
                ", diagnostico=" + diagnostico +
                ", receta=" + receta +
                '}';
    }
}

