package RA2.simulacro;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OperacionesHospital op = new OperacionesHospital();
        int opcion;

        do {
            System.out.println("\nGestión de Hospitales:");
            System.out.println("1. Mostrar todos los médicos.");
            System.out.println("2. Mostrar todos los hospitales.");
            System.out.println("3. Obtener por cada hospital el número de empleados.");
            System.out.println("4. Mostrar el nombre del hospital que tiene mayor número de plazas.");
            System.out.println("5. Insertar nuevos hospitales.");
            System.out.println("6. Insertar nuevos médicos.");
            System.out.println("7. Modificar el número de plazas de un hospital dado.");
            System.out.println("8. Borrar un hospital dado.");
            System.out.println("9. Numero de Especialidades por Hospital.");
            System.out.println("10. Hospitales con mas de una especialidad.");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1 -> op.mostrarTodosMedicos();
                case 2 -> op.mostrarTodosHospitales();
                case 3 -> op.numeroEmpleadosPorHospital();
                case 4 -> op.hospitalMayorNumPlazas();
                case 5 -> op.insertarHospital(sc);
                case 6 -> op.insertarMedico(sc);
                case 7 -> op.modificarPlazasHospital(sc);
                case 8 -> op.borrarPrimerYUltimoHospital();
                case 9 -> op.numeroEspecialidadesPorHospital();
                case 10 -> op.hospitalesMasDeUnaEspecialidad();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción incorrecta.");
            }
        } while (opcion != 0);

        sc.close();
    }
}