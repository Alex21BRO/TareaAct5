package Actividad3;
import javax.swing.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        List<String> medicinas = new ArrayList<>();
        medicinas.add("Paracetamol 500mg");
        medicinas.add("Jarabe para la tos");


        Receta receta1 = new Receta(medicinas, "Reposo absoluto por 3 días");


        List<String> sintomas = new ArrayList<>();
        sintomas.add("Fiebre 38.5°C");
        sintomas.add("Peso: 70kg");

        List<String> diagnostico = new ArrayList<>();
        diagnostico.add("Gripa común");


        Consulta primeraConsulta = new Consulta(LocalDate.now(), sintomas, diagnostico, receta1);


        Paciente p1 = new Paciente("GOMA950310", "Juan Pérez", LocalDate.of(1995, 3, 10));


        p1.agregarConsulta(primeraConsulta);


        System.out.println("Paciente: " + p1.getNombre("aALEXIS"));
        System.out.println("Edad calculada: " + p1.getEdad() + " años");
        JOptionPane.showMessageDialog(null, "Paciente: " + p1);
    }
}

