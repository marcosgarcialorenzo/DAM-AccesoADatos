package RA2.simulacro;

import java.sql.*;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class OperacionesHospital {

    private static final List<String> ESPECIALIDADES_PERMITIDAS =
            Arrays.asList("CIRUJANO", "PSIQUIATRA", "DERMATOLOGO");

    // OPCION 1: Mostrar todos los médicos
    public void mostrarTodosMedicos() {
        String sql = "SELECT cod_hospital, dni, apellidos, especialidad FROM medicos";
        try (Connection conn = ConexionHospital.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("Cod. Hospital : " + rs.getInt("cod_hospital"));
                System.out.println("DNI           : " + rs.getInt("dni"));
                System.out.println("Apellidos     : " + rs.getString("apellidos"));
                System.out.println("Especialidad  : " + rs.getString("especialidad"));
                System.out.println("----------------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // OPCION 2: Mostrar todos los hospitales
    public void mostrarTodosHospitales() {
        String sql = "SELECT cod_hospital, nombre, direccion, num_plazas FROM hospitales";
        try (Connection conn = ConexionHospital.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("Cod. Hospital : " + rs.getInt("cod_hospital"));
                System.out.println("Nombre        : " + rs.getString("nombre"));
                System.out.println("Dirección     : " + rs.getString("direccion"));
                System.out.println("Nº Plazas     : " + rs.getInt("num_plazas"));
                System.out.println("----------------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // OPCION 3: Obtener por cada hospital el número de empleados (médicos)
    public void numeroEmpleadosPorHospital() {
        String sql = """
                SELECT h.cod_hospital, COUNT(m.dni) AS num_empleados
                FROM hospitales h
                LEFT JOIN medicos m ON h.cod_hospital = m.cod_hospital
                GROUP BY h.cod_hospital
                ORDER BY h.cod_hospital
                """;
        try (Connection conn = ConexionHospital.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("Código Hospital: " + rs.getInt("cod_hospital")
                        + ", Número de Empleados: " + rs.getInt("num_empleados"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // OPCION 4: Mostrar el nombre del hospital que tiene mayor número de plazas
    public void hospitalMayorNumPlazas() {
        String sql = """
                SELECT nombre
                FROM hospitales
                WHERE num_plazas = (SELECT MAX(num_plazas) FROM hospitales)
                """;
        try (Connection conn = ConexionHospital.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                do {
                    System.out.println("Hospital con mayor número de plazas: " + rs.getString("nombre"));
                } while (rs.next());
            } else {
                System.out.println("No hay hospitales registrados.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // OPCION 5: Insertar nuevos hospitales con al menos 250 plazas
    public void insertarHospital(Scanner sc) {
        try {
            System.out.print("Código de hospital: ");
            int cod = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Nombre: ");
            String nombre = sc.nextLine().trim();
            System.out.print("Dirección: ");
            String direccion = sc.nextLine().trim();
            System.out.print("Número de plazas: ");
            int plazas = Integer.parseInt(sc.nextLine().trim());
            if (plazas < 250) {
                System.out.println("Error: el hospital debe tener como mínimo 250 plazas.");
                return;
            }
            String sql = "INSERT INTO hospitales (cod_hospital, nombre, direccion, num_plazas) VALUES (?, ?, ?, ?)";
            try (Connection conn = ConexionHospital.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, cod);
                ps.setString(2, nombre);
                ps.setString(3, direccion);
                ps.setInt(4, plazas);

                int filas = ps.executeUpdate();
                System.out.println(filas > 0 ? "Hospital insertado correctamente." : "No se insertó el hospital.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Dato numérico no válido.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // OPCION 6: Insertar nuevos médicos sólo con CIRUJANO, PSIQUIATRA y DERMATOLOGO
    public void insertarMedico(Scanner sc) {
        try {
            System.out.print("Código de hospital: ");
            int codHospital = Integer.parseInt(sc.nextLine().trim());
            System.out.print("DNI: ");
            int dni = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Apellidos: ");
            String apellidos = sc.nextLine().trim();
            System.out.print("Especialidad (CIRUJANO, PSIQUIATRA, DERMATOLOGO): ");
            String especialidad = sc.nextLine().trim().toUpperCase();
            if (especialidad.equals("DERMATOLOGOS")) {
                especialidad = "DERMATOLOGO";
            }
            if (! ESPECIALIDADES_PERMITIDAS.contains(especialidad)) {
                System.out.println("Error: solo se permiten las especialidades CIRUJANO, PSIQUIATRA o DERMATOLOGO.");
                return;
            }
            String sql = "INSERT INTO medicos (cod_hospital, dni, apellidos, especialidad) VALUES (?, ?, ?, ?)";
            try (Connection conn = ConexionHospital.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, codHospital);
                ps.setInt(2, dni);
                ps.setString(3, apellidos);
                ps.setString(4, especialidad);

                int filas = ps.executeUpdate();
                System.out.println(filas > 0 ? "Médico insertado correctamente." : "No se insertó el médico.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Dato numérico no válido.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // OPCION 7: Modificar el número de plazas de un hospital dado
    public void modificarPlazasHospital(Scanner sc) {
        try {
            System.out.print("Código de hospital: ");
            int codHospital = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Nuevo número de plazas: ");
            int nuevasPlazas = Integer.parseInt(sc.nextLine().trim());
            String sql = "UPDATE hospitales SET num_plazas = ? WHERE cod_hospital = ?";
            try (Connection conn = ConexionHospital.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, nuevasPlazas);
                ps.setInt(2, codHospital);
                int filas = ps.executeUpdate();
                System.out.println(filas > 0
                        ? "Número de plazas actualizado correctamente."
                        : "No se encontró ningún hospital con ese código.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Dato numérico no válido.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // OPCION 8: Borrar primer y último hospital (y sus médicos relacionados)
    public void borrarPrimerYUltimoHospital() {
        String sqlExtremos = """
                SELECT cod_hospital FROM hospitales
                WHERE cod_hospital = (SELECT MIN(cod_hospital) FROM hospitales)
                   OR cod_hospital = (SELECT MAX(cod_hospital) FROM hospitales)
                """;
        String sqlBorrarMedicos = "DELETE FROM medicos WHERE cod_hospital = ? OR cod_hospital = ?";
        String sqlBorrarHospitales = "DELETE FROM hospitales WHERE cod_hospital = ? OR cod_hospital = ?";
        try (Connection conn = ConexionHospital.getConnection()) {
            conn.setAutoCommit(false);
            int primero = - 1;
            int ultimo = - 1;
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery(sqlExtremos)) {
                if (rs.next()) primero = rs.getInt("cod_hospital");
                if (rs.next()) ultimo = rs.getInt("cod_hospital");
            }
            if (primero == - 1) {
                System.out.println("No hay hospitales para borrar.");
                conn.rollback();
                return;
            }
            if (ultimo == - 1) {
                ultimo = primero;
            }
            int medicosEliminados;
            try (PreparedStatement psMed = conn.prepareStatement(sqlBorrarMedicos)) {
                psMed.setInt(1, primero);
                psMed.setInt(2, ultimo);
                medicosEliminados = psMed.executeUpdate();
            }
            int hospitalesEliminados;
            try (PreparedStatement psHosp = conn.prepareStatement(sqlBorrarHospitales)) {
                psHosp.setInt(1, primero);
                psHosp.setInt(2, ultimo);
                hospitalesEliminados = psHosp.executeUpdate();
            }
            conn.commit();
            System.out.println("Registros de medicos eliminados: " + medicosEliminados);
            System.out.println("Registros de hospitales eliminados: " + hospitalesEliminados);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // OPCION 9: Número de especialidades por hospital
    public void numeroEspecialidadesPorHospital() {
        String sql = """
                SELECT h.nombre, COUNT(DISTINCT m.especialidad) AS num_especialidades
                FROM hospitales h
                LEFT JOIN medicos m ON h.cod_hospital = m.cod_hospital
                GROUP BY h.cod_hospital, h.nombre
                ORDER BY h.nombre
                """;
        try (Connection conn = ConexionHospital.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("Hospital: " + rs.getString("nombre"));
                System.out.println("Especialidades: " + rs.getInt("num_especialidades"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // OPCION 10: Hospitales con más de una especialidad
    public void hospitalesMasDeUnaEspecialidad() {
        String sql = """
                SELECT h.nombre, COUNT(DISTINCT m.especialidad) AS num_especialidades
                FROM hospitales h
                JOIN medicos m ON h.cod_hospital = m.cod_hospital
                GROUP BY h.cod_hospital, h.nombre
                HAVING COUNT(DISTINCT m.especialidad) > 1
                ORDER BY h.nombre
                """;
        try (Connection conn = ConexionHospital.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            boolean hayResultados = false;
            while (rs.next()) {
                hayResultados = true;
                System.out.println("Hospital: " + rs.getString("nombre"));
                System.out.println("Especialidades: " + rs.getInt("num_especialidades"));
            }
            if (! hayResultados) {
                System.out.println("No hay ningún hospital con más de una especialidad.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}