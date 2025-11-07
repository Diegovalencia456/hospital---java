package clases;

import clases.empleado.EmpleadoEventual;
import clases.empleado.EmpleadoPlanilla;
import clases.empleado.Medico;
import javax.swing.JOptionPane;

public class Procesos {
    private final ModeloDatos miModeloDatos;

    public Procesos() {
        miModeloDatos = new ModeloDatos();
        presentarMenuOpciones();
    }

    private void presentarMenuOpciones() {
        String menu = """
                MENU HOSPITAL

                1. Registrar Paciente
                2. Registrar Empleado
                3. Registrar Cita Médica
                4. Imprimir Información
                5. Salir

                Ingrese una opción:""";
        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
            switch (opcion) {
                case 1 -> registrarPaciente();
                case 2 -> registrarEmpleado();
                case 3 -> registrarCitaMedica();
                case 4 -> imprimirInformacion();
                case 5 -> JOptionPane.showMessageDialog(null, "Sistema finalizado");
                default -> JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        } while (opcion != 5);
    }

    private void registrarPaciente() {
        Paciente p = new Paciente();
        p.registrarDatos();
        miModeloDatos.registrarPersona(p);
    }

    private void registrarEmpleado() {
        String tipo = JOptionPane.showInputDialog(
            "Tipo de empleado:\n1. Planilla\n2. Eventual\n3. Médico");
        switch (tipo) {
            case "1" -> {
                EmpleadoPlanilla ep = new EmpleadoPlanilla();
                ep.registrarDatos();
                miModeloDatos.registrarPersona(ep);
            }
            case "2" -> {
                EmpleadoEventual ee = new EmpleadoEventual();
                ee.registrarDatos();
                miModeloDatos.registrarPersona(ee);
            }
            case "3" -> {
                Medico m = new Medico();
                m.registrarDatos();
                miModeloDatos.registrarPersona(m);
            }
            default -> JOptionPane.showMessageDialog(null, "Tipo inválido");
        }
    }

    private void registrarCitaMedica() {
        if (miModeloDatos.getPacientesMap().isEmpty() || miModeloDatos.getMedicosMap().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Registre al menos un paciente y un médico primero.");
            return;
        }

        String dniPaciente = JOptionPane.showInputDialog("DNI del paciente");
        Paciente p = miModeloDatos.getPacientesMap().get(dniPaciente);
        if (p == null) {
            JOptionPane.showMessageDialog(null, "Paciente no encontrado");
            return;
        }

        String dniMedico = JOptionPane.showInputDialog("DNI del médico");
        Medico m = miModeloDatos.getMedicosMap().get(dniMedico);
        if (m == null) {
            JOptionPane.showMessageDialog(null, "Médico no encontrado");
            return;
        }

        String fecha = JOptionPane.showInputDialog("Fecha de la cita (dd/mm/aaaa)");
        String hora = JOptionPane.showInputDialog("Hora (HH:MM)");

        CitaMedica cita = new CitaMedica(p, m, fecha, hora);
        miModeloDatos.registrarCita(cita);
    }

    private void imprimirInformacion() {
        String opcion = JOptionPane.showInputDialog("""
            Imprimir:
            1. Pacientes
            2. Empleados Planilla
            3. Empleados Eventual
            4. Médicos
            5. Citas Médicas""");

        StringBuilder sb = new StringBuilder();

        switch (opcion) {
            case "1" -> miModeloDatos.getPacientesMap().values().forEach(p -> sb.append(p.imprimirDatosPersona()).append("\n---\n"));
            case "2" -> miModeloDatos.getEmpleadosPlanillaMap().values().forEach(e -> sb.append(e.imprimirDatosPersona()).append("\n---\n"));
            case "3" -> miModeloDatos.getEmpleadosEventualMap().values().forEach(e -> sb.append(e.imprimirDatosPersona()).append("\n---\n"));
            case "4" -> miModeloDatos.getMedicosMap().values().forEach(m -> sb.append(m.imprimirDatosPersona()).append("\n---\n"));
            case "5" -> miModeloDatos.getCitasList().forEach(c -> sb.append(c).append("\n---\n"));
            default -> sb.append("Opción inválida");
        }

        JOptionPane.showMessageDialog(null, sb.length() == 0 ? "No hay datos" : sb.toString());
    }
}