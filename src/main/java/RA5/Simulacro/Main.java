package RA5.Simulacro;

import net.sf.saxon.s9api.SaxonApiException;
import net.sf.saxon.s9api.XdmItem;
import net.sf.saxon.s9api.XdmValue;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static OperacionesMedicos cx = new OperacionesMedicos();

    private static int leerEntero() {
        while (! sc.hasNextInt()) {
            System.out.print("Introduce un número válido: ");
            sc.next();
        }
        int numero = sc.nextInt();
        sc.nextLine();
        return numero;
    }

    static void main(String[] args) {
        String archivoHospitales = "Hospitales.xml";
        String archivoMedicos = "Medicos.xml";
        int opcion;
        do {
            System.out.println("""
                    ====================================
                               MENU DE CONSULTAS
                    ====================================
                    1. Listar todos los hospitales
                    2. Hospitales de Barcelona
                    3. Hospitales con más de un teléfono
                    4. Cardiología en Madrid
                    5. Hospital San Carlos
                    6. Médicos de Sevilla
                    7. Médicos y ciudad del hospital
                    0. Salir
                    =====================================
                    Selecciona una opción:
                    """);
            opcion = leerEntero();
            String xquery = null;
            String archivoH = archivoHospitales;
            String archivoM = archivoMedicos;
            switch (opcion) {
                case 1:
                    xquery = cx.mostrarMedicosYSuHospital();
                    break;
                case 2:
                    xquery = cx.mostrarMedicosBarcelona();
                    break;
                case 3:
                    xquery = cx.mostrarHospitalesConMasDeUnTelefono();
                    break;
                case 4:
                    xquery = cx.obtenerCardiologosMadrid();
                    break;
                case 5:
                    xquery = cx.mostrarMedicosHospitalSanCarlos();
                    break;
                case 6:
                    xquery = cx.mostrarMedicosDeSevilla();
                    break;
                case 7:
                    xquery = cx.mostrarMedicosYCiudadDelHospital();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    continue;
            }
            try {
                XdmValue resultadoM =
                        Operaciones.ejecutarConsulta(xquery, archivoM);
                XdmValue resultadoH =
                        Operaciones.ejecutarConsulta(xquery, archivoH);
                if (resultadoM.isEmptySequence() || resultadoH.isEmptySequence()) {
                    System.out.println("No se encontraron resultados.");
                } else {
                    for (XdmItem item : resultadoH) {
                        System.out.println(item);
                    }
                    for (XdmItem item : resultadoM) {
                        System.out.println(item);
                    }
                }
            } catch (SaxonApiException e) {
                System.out.println("Error al ejecutar la consulta XQuery.");
                e.printStackTrace();
            }
        } while (opcion != 0);
    }
}