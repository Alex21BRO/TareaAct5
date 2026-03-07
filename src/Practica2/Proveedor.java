package Practica2;

public class Proveedor {
    private String nombre;
    private String telefono;
    private String direccion;
    public Proveedor(String nombre, String telefono, String direccion) {
        this.nombre=nombre;
        this.telefono=telefono;
        this.direccion=direccion;
    }
    public String getNombre(String nombre) {
        return nombre;
    }
    public String getCapturarNumero(String capturarNumero) {
        return capturarNumero;
    }
    public String getDireccion(String direccion) {
        return direccion;
    }
    @Override
    public String toString() {
        return "Proveedor{" +
                "nombre='" + nombre + '\'' +
                ", telefono='" + telefono + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }
}
