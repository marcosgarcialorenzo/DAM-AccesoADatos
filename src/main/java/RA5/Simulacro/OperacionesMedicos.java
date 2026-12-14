package RA5.Simulacro;

public class OperacionesMedicos {
    public String mostrarMedicosYSuHospital() {
        String xquery =
                "for $m in doc('file:Medicos.xml')//medico,$h in doc('file:Hospitales.xml')//hospital[@id = $m/hospital_id] return concat($m/nombre, ' - ', $h/nombre)";
        return xquery;
    }

    public String mostrarMedicosBarcelona() {
        String xquery =
                "for $h in doc('file:Hospitales.xml')//hospital[ciudad='Barcelona'],$m in doc('file:Medicos.xml')//medico[hospital_id = $h/@id] return $m/nombre";
        return xquery;
    }

    public String mostrarHospitalesConMasDeUnTelefono() {
        String xquery =
                "";
        return xquery;
    }

    public String obtenerCardiologosMadrid() {
        String xquery =
                "for $m in doc('file:Medicos.xml')//medico[especialidad='Cardiología'],$h in doc('file:Hospitales.xml')//hospital[@id = $m/hospital_id and ciudad='Madrid'] return $m/nombre";
        return xquery;
    }

    public String mostrarMedicosHospitalSanCarlos() {
        String xquery =
                "for $h in doc('file:Hospitales.xml')//hospital[nombre='Hospital San Carlos'], $m in doc('file:Medicos.xml')//medico[hospital_id = $h/@id] return $m/nombre";
        return xquery;
    }

    public String mostrarMedicosDeSevilla() {
        String xquery =
                "for $h in doc('file:Hospitales.xml')//hospital[ciudad='Sevilla'], $m in doc('file:Medicos.xml')//medico[hospital_id = $h/@id] return $m/nombre";
        return xquery;
    }
    public String mostrarMedicosYCiudadDelHospital() {
        String xquery =
                "for $m in doc('file:Medicos.xml')//medico,$h in doc('file:Hospitales.xml')//hospital[@id = $m/hospital_id] return concat($m/nombre, ' - ', $h/ciudad)";
        return xquery;
    }
}