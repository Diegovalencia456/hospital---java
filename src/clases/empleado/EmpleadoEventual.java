package clases.empleado;

import javax.swing.JOptionPane;

public class EmpleadoEventual extends Empleado {
    private double honorariosPorHora;
    private String fechaTerminoContrato;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        honorariosPorHora = Double.parseDouble(JOptionPane.showInputDialog("Honorarios por hora"));
        fechaTerminoContrato = JOptionPane.showInputDialog("Fecha término de contrato (dd/mm/aaaa)");
    }

    @Override
    public String imprimirDatosPersona() {
        String datos = super.imprimirDatosPersona();
        datos += "Honorarios por Hora: $" + honorariosPorHora + "\n";
        datos += "Fin de Contrato: " + fechaTerminoContrato + "\n";
        return datos;
    }

    public double getHonorariosPorHora() { return honorariosPorHora; }
    public String getFechaTerminoContrato() { return fechaTerminoContrato; }
}