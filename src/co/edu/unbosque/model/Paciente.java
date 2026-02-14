package co.edu.unbosque.model;

import java.time.LocalDateTime;

public class Paciente {

    private int id;
    private String nombre;
    private int edad;
    private String documento;
    private String triage;
    private String diagnostico;
    private LocalDateTime fechaIngreso;

    public Paciente(int id, String nombre, int edad, String documento,
                    String triage, String diagnostico, LocalDateTime fechaIngreso) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.documento = documento;
        this.triage = triage;
        this.diagnostico = diagnostico;
        this.fechaIngreso = fechaIngreso;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public String toArchivo() {
        return id + ";" + nombre + ";" + edad + ";" + documento + ";" +
               triage + ";" + diagnostico + ";" + fechaIngreso;
    }

    public static Paciente fromArchivo(String linea) {
        String[] p = linea.split(";");
        return new Paciente(
                Integer.parseInt(p[0]),
                p[1],
                Integer.parseInt(p[2]),
                p[3],
                p[4],
                p[5],
                LocalDateTime.parse(p[6])
        );
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Nombre: " + nombre +
               " | Edad: " + edad +
               " | Triage: " + triage +
               " | Diagnóstico: " + diagnostico +
               " | Fecha: " + fechaIngreso;
    }
}
