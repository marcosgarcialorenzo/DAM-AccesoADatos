package RA5.Simulacro;

import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        Consultas ch = new Consultas();
        String hospitalesXML = "D:\\USERS_NO_BORRAR\\marcos.garcia222\\IdeaProjects\\DAM-AccesoADatos\\src\\main\\java\\RA5\\Simulacro\\Hospitales.xml";
        do {
            System.out.println("=====================");
            System.out.println(" MENU DE CONSULTAS ");
            System.out.println("=====================");
            System.out.println("1. Médicos y su hospital");
            System.out.println("2. Medicos de Barcelona");
            System.out.println("3. Hospitales con más de un teléfono");
            System.out.println("4. Cardiología en Madrid");
            System.out.println("5. Hospital San Carlos");
            System.out.println("6. Médicos de Sevilla");
            System.out.println("7. Médicos y ciudad del hospital");
            System.out.println("0. Salir");
            System.out.println("=====================");
            System.out.print("Selecciona una opción: ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("OBTENER LOS MEDICOS Y SUS HOSPITALES");
                    ch.mostrarMedicosYHospitales("D:\\USERS_NO_BORRAR\\marcos.garcia222\\IdeaProjects\\DAM-AccesoADatos\\src\\main\\java\\RA5\\Simulacro\\Medicos.xml", hospitalesXML);
                    break;
                case 2:
                    System.out.println("OBTENER LOS MEDICOS DE BARCELONA");
                    ch.mostrarMedicosBarcelona("D:\\USERS_NO_BORRAR\\marcos.garcia222\\IdeaProjects\\DAM-AccesoADatos\\src\\main\\java\\RA5\\Simulacro\\Medicos.xml", hospitalesXML);
                    break;
                case 3:
                    System.out.println("OBTENER LOS HOSPITALES CON MÁS DE DOS TELÉFONO");
                    ch.mostrarHospitalesMasDeUnTelefono("D:\\USERS_NO_BORRAR\\marcos.garcia222\\IdeaProjects\\DAM-AccesoADatos\\src\\main\\java\\RA5\\Simulacro\\Medicos.xml", hospitalesXML);
                    break;
                case 4:
                    System.out.println("OBTENER LOS MEDICOS DE CARDIOLOGÍA DE MADRID");
                    ch.mostrarCardiologiaMadrid("D:\\USERS_NO_BORRAR\\marcos.garcia222\\IdeaProjects\\DAM-AccesoADatos\\src\\main\\java\\RA5\\Simulacro\\Medicos.xml", hospitalesXML);
                    break;
                case 5:
                    System.out.println("OBTENER EL HOSPITAL SAN CARLOS");
                    ch.mostrarMedicosHospitalSanCarlos("D:\\USERS_NO_BORRAR\\marcos.garcia222\\IdeaProjects\\DAM-AccesoADatos\\src\\main\\java\\RA5\\Simulacro\\Medicos.xml", hospitalesXML);
                    break;
                case 6:
                    System.out.println("OBTENER LOS MEDICOS DE SEVILLA");
                    ch.mostrarMedicosSevilla("D:\\USERS_NO_BORRAR\\marcos.garcia222\\IdeaProjects\\DAM-AccesoADatos\\src\\main\\java\\RA5\\Simulacro\\Medicos.xml", hospitalesXML);
                    break;
                case 7:
                    System.out.println("OBTENER LOS MEDICOS Y LA CIUDAD DE SU HOSPITAL");
                    ch.mostrarMedicosYCiudadHospital("D:\\USERS_NO_BORRAR\\marcos.garcia222\\IdeaProjects\\DAM-AccesoADatos\\src\\main\\java\\RA5\\Simulacro\\Medicos.xml", hospitalesXML);
                    break;
                case 0:
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
        sc.close();
    }
}