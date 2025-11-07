package clases.empleado;

import clases.Persona;
import javax.swing.JOptionPane;

public class Empleado extends Persona {
    private String codigoDeEmpleado;
    private int numeroDeHorasExtras;
    private String fechaDeIngreso;
    private String area;
    private String cargo;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        codigoDeEmpleado = JOptionPane.showInputDialog("Código de empleado");
        numeroDeHorasExtras = Integer.parseInt(JOptionPane.showInputDialog("Horas extras trabajadas"));
        fechaDeIngreso = JOptionPane.showInputDialog("Fecha de ingreso (dd/mm/aaaa)");
        area = JOptionPane.showInputDialog("Área");
        cargo = JOptionPane.showInputDialog("Cargo");
    }

    @Override
    public String imprimirDatosPersona() {
        String datos = super.imprimirDatosPersona();
        datos += "Código: " + codigoDeEmpleado + "\n";
        datos += "Horas Extras: " + numeroDeHorasExtras + "\n";
        datos += "Ingreso: " + fechaDeIngreso + "\n";
        datos += "Área: " + area + "\n";
        datos += "Cargo: " + cargo + "\n";
        return datos;
    }
    public String getCodigoDeEmpleado() { return codigoDeEmpleado; }
    public int getNumeroDeHorasExtras() { return numeroDeHorasExtras; }
    public String getFechaDeIngreso() { return fechaDeIngreso; }
    public String getArea() { return area; }
    public String getCargo() { return cargo; }
}