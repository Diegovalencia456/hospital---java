package clases.empleado;

import javax.swing.JOptionPane;

public class Medico extends EmpleadoPlanilla {
    private String especialidad;
    private int numeroDeConsultorio;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        especialidad = JOptionPane.showInputDialog("Especialidad");
        numeroDeConsultorio = Integer.parseInt(JOptionPane.showInputDialog("Número de consultorio"));
    }

    @Override
    public String imprimirDatosPersona() {
        String datos = super.imprimirDatosPersona();
        datos += "Especialidad: " + especialidad + "\n";
        datos += "Consultorio: " + numeroDeConsultorio + "\n";
        return datos;
    }

    public String getEspecialidad() { return especialidad; }
    public int getNumeroDeConsultorio() { return numeroDeConsultorio; }
}