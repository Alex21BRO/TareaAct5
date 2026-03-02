package Actividad2;


import java.time.LocalDate;

public class Mercancia {
        private int existencia;
        private String nombre;
        private LocalDate fechaDeUltimaEntrad;
        private int puntoReorden;

        public Mercancia(int existencia, String nombre, LocalDate fechaDeUltimaEntrad, int puntoReorden) {
            this.existencia = existencia;
            this.nombre = nombre;
            this.fechaDeUltimaEntrad = fechaDeUltimaEntrad;
            this.puntoReorden = puntoReorden;
        }

        public void setExistencia() {
            this.existencia = existencia;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public void setFechaDeUltimaEntrada(LocalDate fecha) {
            this.fechaDeUltimaEntrad= fecha;
        }

        public void setPuntoReorden(int puntoReorden) {
            System.out.println("Punto de reorden: " + puntoReorden);

        }
        public  String toString() {
            return "Mercancia\t"+nombre+"\t"+"Existencia\t"+existencia+"\t"+"FECHA DE ULTIMA ENTRADA\t"+fechaDeUltimaEntrad+"\t"+"PUNTO DE REORDEN:\t"+puntoReorden;
        }
    }

