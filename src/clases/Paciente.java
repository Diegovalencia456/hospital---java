package clases;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Paciente extends Persona {
    private int numeroHistoriaClinica;
    private String sexo;
    private String grupoSanguineo;
    private final ArrayList <String> listaMedicamentosAlergico;

    public Paciente() {
        listaMedicamentosAlergico = new ArrayList<>();
    }

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        numeroHistoriaClinica = Integer.parseInt(JOptionPane.showInputDialog("Número de historia clínica"));
        sexo = JOptionPane.showInputDialog("Sexo (M/F)");
        grupoSanguineo = JOptionPane.showInputDialog("Grupo sanguíneo (A+, O-, etc.)");

        String continuar = "si";
        while (continuar.equalsIgnoreCase("si")) {
            String medicamento = JOptionPane.showInputDialog("Medicamento al que es alérgico");
            if (medicamento != null && !medicamento.trim().isEmpty()) {
                listaMedicamentosAlergico.add(medicamento);
            }
            continuar = JOptionPane.showInputDialog("¿Agregar otro medicamento? (si/no)");
        }
    }

    @Override
    public String imprimirDatosPersona() {
        String datos = super.imprimirDatosPersona();
        datos += "Historia Clínica: " + numeroHistoriaClinica + "\n";
        datos += "Sexo: " + sexo + "\n";
        datos += "Grupo Sanguíneo: " + grupoSanguineo + "\n";
        datos += "Alergias: " + (listaMedicamentosAlergico.isEmpty() ? "Ninguna" : listaMedicamentosAlergico) + "\n";
        return datos;
    }
    public int getNumeroHistoriaClinica() { return numeroHistoriaClinica; }
    public String getSexo() { return sexo; }
    public String getGrupoSanguineo() { return grupoSanguineo; }
    public ArrayList<String> getListaMedicamentosAlergico() { return listaMedicamentosAlergico; }
}