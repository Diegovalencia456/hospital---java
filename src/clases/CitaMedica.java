package clases;

import clases.empleado.Medico;

public class CitaMedica {
    private final Paciente paciente;
    private final Medico medico;
    private final String fecha;
    private final String hora;

    public CitaMedica(Paciente paciente, Medico medico, String fecha, String hora) {
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.hora = hora;
    }

    @Override
    public String toString() {
        return """
               Cita:
               Paciente: """ + paciente.getNombre() + " " + paciente.getApellido() + "\n" +
               "Médico: Dr. " + medico.getNombre() + " (" + medico.getEspecialidad() + ")\n" +
               "Fecha: " + fecha + " | Hora: " + hora + "\n" +
               "Consultorio: " + medico.getNumeroDeConsultorio() + "\n";
    }
    public Paciente getPaciente() { return paciente; }
    public Medico getMedico() { return medico; }
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
}