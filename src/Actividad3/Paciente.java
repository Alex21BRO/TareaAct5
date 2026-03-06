package Actividad3;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.Period;
public class Paciente {
    private String rfc; // Cambiado a String porque el RFC lleva letras
    private String nombre;
    private LocalDate fechaNacimiento;
    private List<Consulta> consultas; // La lista de expedientes

    public Paciente(String rfc, String nombre, LocalDate fechaNacimiento) {
        this.rfc = rfc;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.consultas = new ArrayList<>(); // Inicializamos la lista vacía
    }


    public int getEdad() {
        return Period.between(this.fechaNacimiento, LocalDate.now()).getYears();
    }

    public void agregarConsulta(Consulta nuevaConsulta) {
        this.consultas.add(nuevaConsulta);
    }


    public String getNombre(String nombre) {
        return this.nombre = nombre;

    }

    @Override
    public String toString() {
        return "Paciente{" +
                "rfc='" + rfc + '\'' +
                ", nombre='" + nombre + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", consultas=" + consultas +
                '}';
    }
}

