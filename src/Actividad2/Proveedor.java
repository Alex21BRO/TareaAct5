package Actividad2;

public class Proveedor {
private String numeroProveedor;
private String nombreProveedor;
private String direccionProveedor;
public Proveedor(String numeroProveedor, String nombreProveedor, String direccionProveedor) {
    this.numeroProveedor = numeroProveedor;
    this.nombreProveedor = nombreProveedor;
    this.direccionProveedor = direccionProveedor;
}
public String getNumeroProveedor() {
    return numeroProveedor;
}
public String getNombreProveedor() {
    return nombreProveedor;
}
public String getDireccionProveedor() {
    return direccionProveedor;
}
public String toString() {
    return "NUMERO DE PROVEEDOR:\t"+numeroProveedor+" "+"NOMBRE PROVEEDOR:\t"+nombreProveedor+" "+"DIRECCION DE PROVEEDOR:\t"+direccionProveedor;
}
}
