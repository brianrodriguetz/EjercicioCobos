package co.edu.unbosque.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import co.edu.unbosque.persistencia.ArchivoPlano;



public class PacienteDAO {

    private int generarId() {
        return ArchivoPlano.leer().size() + 1;
    }

    public void guardar(Paciente p) {
        ArchivoPlano.escribir(p.toArchivo());
    }

 
    public List<Paciente> listar() {
        List<Paciente> pacientes = new ArrayList<>();
        for (String l : ArchivoPlano.leer()) {
            pacientes.add(Paciente.fromArchivo(l));
        }
        return pacientes;
    }

    public void actualizarDiagnostico(int id, String nuevoDiagnostico) {
        List<String> datos = ArchivoPlano.leer();
        List<String> nuevos = new ArrayList<>();

        for (String d : datos) {
            String[] p = d.split(";");
            if (Integer.parseInt(p[0]) == id) {
                p[6] = nuevoDiagnostico;
                d = String.join(";", p);
            }
            nuevos.add(d);
        }
        ArchivoPlano.sobrescribir(nuevos);
    }

    public void eliminar(int id) {
        List<String> datos = ArchivoPlano.leer();
        List<String> nuevos = new ArrayList<>();

        for (String d : datos) {
            if (Integer.parseInt(d.split(";")[0]) != id) {
                nuevos.add(d);
            }
        }
        ArchivoPlano.sobrescribir(nuevos);
    }

    public int contarUltimas24Horas() {
        LocalDateTime limite = LocalDateTime.now().minusHours(24);
        int contador = 0;

        for (Paciente p : listar()) {
            if (p.getFechaIngreso().isAfter(limite)) {
                contador++;
            }
        }
        return contador;
    }

    public Paciente crearPaciente(String nombre, int edad, String documento,
            String triage, String diagnostico) {
return new Paciente(
generarId(),
nombre,
edad,
documento,
triage,	
diagnostico,
LocalDateTime.now()
);
}

}
