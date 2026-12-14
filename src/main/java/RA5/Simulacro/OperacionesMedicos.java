package RA5.Simulacro;

public class OperacionesMedicos {
    public String mostrarMedicosYSuHospital() {
        return "for $m in doc('file:Medicos.xml')//medico," +
                "$h in doc('file:Hospitales.xml')//hospital[@id = $m/hospital_id] " +
                "return concat($m/nombre, ' - ', $h/nombre)";
        // el for recorre cada medico y $h su hospital donde el id del hospital coincide con el hospital_id del medico
        // return concat devuelve el nombre del medico y el nombre del hospital separados por un guion sin etiquetas
        // <medico>
    }

    public String mostrarMedicosBarcelona() {
        return "for $h in doc('file:Hospitales.xml')//hospital[ciudad='Barcelona']," +
                "$m in doc('file:Medicos.xml')//medico[hospital_id = $h/@id] " +
                "return $m/nombre";
    }

    public String mostrarHospitalesConMasDeUnTelefono() {
        return "for $m in doc('file:Medicos.xml')//medico," +
                "$h in doc('file:Hospitales.xml')//hospital[@id = $m/hospital_id] " +
                "where count($h/telefonos/telefono) > 1 " +   // el where filtra los hospitales que tienen más de un teléfono
                "return <medico>{$m/nombre}{$m/especialidad}<hospital>{$h/nombre/text()}</hospital></medico>";
        //lo de /nombre/text() es para que solo devuelva el texto del nombre del hospital sin etiquetas
    }

    public String obtenerCardiologosMadrid() {
        return "for $m in doc('file:Medicos.xml')//medico[especialidad='Cardiología']," +
                "$h in doc('file:Hospitales.xml')//hospital[@id = $m/hospital_id and ciudad='Madrid']" +
                "return $m/nombre";
    }

    public String mostrarMedicosHospitalSanCarlos() {
        return "for $h in doc('file:Hospitales.xml')//hospital[nombre='Hospital San Carlos'], " +
                "$m in doc('file:Medicos.xml')//medico[hospital_id = $h/@id] " +
                "return $m/nombre";
    }

    public String mostrarMedicosDeSevilla() {
        return "for $h in doc('file:Hospitales.xml')//hospital[ciudad='Sevilla'], " +
                "$m in doc('file:Medicos.xml')medico[hospital_id = $h/@id] " +
                "return $m/nombre";
    }

    public String mostrarMedicosYCiudadDelHospital() {
        return "for $m in doc('file:Medicos.xml')//medico, " +
                "$h in doc('file:Hospitales.xml')//hospital[@id = $m/hospital_id] " +
                "return concat($m / nombre, ' - ', $h / ciudad) ";
    }

    // Truco para el examen: si vas a aplicar count, max, sum, avg, necesitas una secuencia entera, es decir, let.
    //for $h in /hospitales/hospital
    //let $n := count($h/telefonos/telefono)     (: $n se recalcula para CADA hospital :)
    //return <hospital nombre="{$h/nombre}" telefonos="{$n}"/>
}