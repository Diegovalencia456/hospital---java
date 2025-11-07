package clases;

import javax.swing.JOptionPane;

public class Persona {
    private String numeroDeDNI;
    private String nombre;
    private String apellido;
    private String fechaNacimiento;
    private String direccion;
    private String ciudadDeProcedencia;

    public void registrarDatos() {
        numeroDeDNI = JOptionPane.showInputDialog("Ingrese el número de DNI");
        nombre = JOptionPane.showInputDialog("Ingrese el nombre");
        apellido = JOptionPane.showInputDialog("Ingrese el apellido");
        fechaNacimiento = JOptionPane.showInputDialog("Ingrese fecha de nacimiento (dd/mm/aaaa)");
        direccion = JOptionPane.showInputDialog("Ingrese la dirección");
        ciudadDeProcedencia = JOptionPane.showInputDialog("Ingrese la ciudad de procedencia");
    }

    public String imprimirDatosPersona() {
        return "DNI: " + numeroDeDNI + "\n" +
               "Nombre: " + nombre + "\n" +
               "Apellido: " + apellido + "\n" +
               "Fecha de Nacimiento: " + fechaNacimiento + "\n" +
               "Dirección: " + direccion + "\n" +
               "Ciudad: " + ciudadDeProcedencia + "\n";
    }
    public String getNumeroDeDNI() { return numeroDeDNI; }
    public void setNumeroDeDNI(String numeroDeDNI) { this.numeroDeDNI = numeroDeDNI; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getCiudadDeProcedencia() { return ciudadDeProcedencia; }
    public void setCiudadDeProcedencia(String ciudadDeProcedencia) { this.ciudadDeProcedencia = ciudadDeProcedencia; }
}