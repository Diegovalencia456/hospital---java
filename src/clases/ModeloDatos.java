package clases;

import clases.empleado.EmpleadoEventual;
import clases.empleado.EmpleadoPlanilla;
import clases.empleado.Medico;
import java.util.ArrayList;
import java.util.HashMap;

public class ModeloDatos {
    HashMap<String, Paciente> pacientesMap = new HashMap<>();
    HashMap<String, EmpleadoPlanilla> empleadosPlanillaMap = new HashMap<>();
    HashMap<String, EmpleadoEventual> empleadosEventualMap = new HashMap<>();
    HashMap<String, Medico> medicosMap = new HashMap<>();
    ArrayList<CitaMedica> citasList = new ArrayList<>();

    public void registrarPersona(Paciente p) {
        pacientesMap.put(p.getNumeroDeDNI(), p);
        System.out.println("Paciente " + p.getNombre() + " registrado.");
    }

    public void registrarPersona(EmpleadoPlanilla e) {
        empleadosPlanillaMap.put(e.getNumeroDeDNI(), e);
        System.out.println("Empleado Planilla " + e.getNombre() + " registrado.");
    }

    public void registrarPersona(EmpleadoEventual e) {
        empleadosEventualMap.put(e.getNumeroDeDNI(), e);
        System.out.println("Empleado Eventual " + e.getNombre() + " registrado.");
    }

    public void registrarPersona(Medico m) {
        medicosMap.put(m.getNumeroDeDNI(), m);
        System.out.println("Médico " + m.getNombre() + " registrado.");
    }

    public void registrarCita(CitaMedica cita) {
        citasList.add(cita);
        System.out.println("Cita registrada.");
    }
    public HashMap<String, Paciente> getPacientesMap() { return pacientesMap; }
    public HashMap<String, EmpleadoPlanilla> getEmpleadosPlanillaMap() { return empleadosPlanillaMap; }
    public HashMap<String, EmpleadoEventual> getEmpleadosEventualMap() { return empleadosEventualMap; }
    public HashMap<String, Medico> getMedicosMap() { return medicosMap; }
    public ArrayList<CitaMedica> getCitasList() { return citasList; }
}