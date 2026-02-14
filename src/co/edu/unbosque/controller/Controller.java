package co.edu.unbosque.controller;

import co.edu.unbosque.model.Paciente;
import co.edu.unbosque.model.PacienteDAO;
import co.edu.unbosque.view.Vista;

public class Controller {

    private Vista vista = new Vista();
    private PacienteDAO dao = new PacienteDAO();

    public void run() {

        String rol = vista.pedirRol();
        int op;

        if (rol.equals("DOCTOR")) {

            do {
                op = vista.menuDoctor();

                switch (op) {
                    case 1:
                        registrar();
                        break;
                    case 2:
                        dao.listar().forEach(System.out::println);
                        break;
                    case 3:
                        dao.actualizarDiagnostico(
                                vista.numero("ID: "),
                                vista.texto("Nuevo diagnóstico: ")
                        );
                        break;
                    case 4:
                        dao.eliminar(vista.numero("ID a eliminar: "));
                        break;
                    case 5:
                        System.out.println(
                                "Pacientes últimas 24h: " +
                                dao.contarUltimas24Horas()
                        );
                        break;
                }
            } while (op != 0);

        } else if (rol.equals("ENFERMERO")) {

            do {
                op = vista.menuEnfermero();
                if (op == 1) {
                    registrar();
                }
            } while (op != 0);

        } else {
            System.out.println("Rol no válido. Programa finalizado.");
        }
    }

    private void registrar() {
        Paciente p = dao.crearPaciente(
                vista.texto("Nombre: "),
                vista.numero("Edad: "),
                vista.texto("Documento: "),
                vista.texto("Triage (BAJO/MEDIO/ALTO): "),
                vista.texto("Diagnóstico: ")
        );
        dao.guardar(p);
        System.out.println("Paciente registrado.");
    }
}
