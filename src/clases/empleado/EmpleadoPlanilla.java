package clases.empleado;

import javax.swing.JOptionPane;

public class EmpleadoPlanilla extends Empleado {
    private double salarioMensual;
    private double porcentajeAdicionalPorHoraExtra;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        salarioMensual = Double.parseDouble(JOptionPane.showInputDialog("Salario mensual"));
        porcentajeAdicionalPorHoraExtra = Double.parseDouble(JOptionPane.showInputDialog("Porcentaje adicional por hora extra (%)"));
    }

    @Override
    public String imprimirDatosPersona() {
        String datos = super.imprimirDatosPersona();
        datos += "Salario Mensual: $" + salarioMensual + "\n";
        datos += "Adicional por Hora Extra: " + porcentajeAdicionalPorHoraExtra + "%\n";
        return datos;
    }

    public double getSalarioMensual() { return salarioMensual; }
    public double getPorcentajeAdicionalPorHoraExtra() { return porcentajeAdicionalPorHoraExtra; }
}