package co.edu.unbosque.view;

import java.util.Scanner;


public class Vista {

    private Scanner sc = new Scanner(System.in);

    public String pedirRol() {
        System.out.print("Ingrese su rol (DOCTOR / ENFERMERO): ");
        return sc.nextLine().trim().toUpperCase();
    }

    public int menuDoctor() {
        System.out.println("\n--- MENÚ DOCTOR ---");
        System.out.println("1. Registrar paciente");
        System.out.println("2. Listar pacientes");
        System.out.println("3. Actualizar diagnóstico");
        System.out.println("4. Eliminar paciente");
        System.out.println("5. Reporte últimas 24 horas");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
        return Integer.parseInt(sc.nextLine());
    }

    public int menuEnfermero() {
        System.out.println("\n--- MENÚ ENFERMERO ---");
        System.out.println("1. Registrar paciente");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
        return Integer.parseInt(sc.nextLine());
    }

    public String texto(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }

    public int numero(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine());
    }
}