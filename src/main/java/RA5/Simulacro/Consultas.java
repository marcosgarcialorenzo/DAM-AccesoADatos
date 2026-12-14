package RA5.Simulacro;

import net.sf.saxon.s9api.*;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import java.io.File;
import java.util.Scanner;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathFactory;

public class Consultas {

    private final Processor proc = new Processor(false);

    private XdmValue ejecutarXQuery(String xquery, String archivoMedicos, String archivoHospitales) throws SaxonApiException {
        String uriMedicos = new File(archivoMedicos).toURI().toString();
        String uriHospitales = new File(archivoHospitales).toURI().toString();

        String queryCompleta =
                "declare variable $medicos := doc('" + uriMedicos + "'); " +
                        "declare variable $hospitales := doc('" + uriHospitales + "'); " +
                        xquery;

        XQueryCompiler comp = proc.newXQueryCompiler();
        XQueryExecutable exp = comp.compile(queryCompleta);
        XQueryEvaluator eval = exp.load();
        return eval.evaluate();
    }

    public void mostrarMedicosYHospitales(String archivoMedicos, String archivoHospitales) {
        try {
            String xquery =
                    "for $m in $medicos//medico " +
                            "let $h := $hospitales//hospital[@id = $m/hospital_id] " +
                            "return <medico>{$m/nombre}{$m/especialidad}<hospital>{$h/nombre/text()}</hospital></medico>";

            XdmValue resultado = ejecutarXQuery(xquery, archivoMedicos, archivoHospitales);
            for (XdmItem item : resultado) {
                System.out.println(item.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mostrarMedicosBarcelona(String archivoMedicos, String archivoHospitales) {
        try {
            String xquery =
                    "for $m in $medicos//medico " +
                            "let $h := $hospitales//hospital[@id = $m/hospital_id] " +
                            "where $h/ciudad = 'Barcelona' " +
                            "return <medico>{$m/nombre}{$m/especialidad}<hospital>{$h/nombre/text()}</hospital></medico>";

            XdmValue resultado = ejecutarXQuery(xquery, archivoMedicos, archivoHospitales);
            for (XdmItem item : resultado) {
                System.out.println(item.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mostrarHospitalesMasDeUnTelefono(String archivoMedicos, String archivoHospitales) {
        try {
            String xquery =
                    "for $m in $medicos//medico " +
                            "let $h := $hospitales//hospital[@id = $m/hospital_id] " +
                            "where count($h/telefonos/telefono) > 2 " +
                            "return <medico>{$m/nombre}{$m/especialidad}<hospital>{$h/nombre/text()}</hospital></medico>";

            XdmValue resultado = ejecutarXQuery(xquery, archivoMedicos, archivoHospitales);
            for (XdmItem item : resultado) {
                System.out.println(item.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mostrarCardiologiaMadrid(String archivoMedicos, String archivoHospitales) {
        try {
            String xquery =
                    "for $m in $medicos//medico " +
                            "let $h := $hospitales//hospital[@id = $m/hospital_id] " +
                            "where $m/especialidad = 'Cardiología' and $h/ciudad = 'Madrid' " +
                            "return $m/nombre/text()";

            XdmValue resultado = ejecutarXQuery(xquery, archivoMedicos, archivoHospitales);
            for (XdmItem item : resultado) {
                System.out.println(item.getStringValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mostrarMedicosHospitalSanCarlos(String archivoMedicos, String archivoHospitales) {
        try {
            String xquery =
                    "for $m in $medicos//medico " +
                            "let $h := $hospitales//hospital[@id = $m/hospital_id] " +
                            "where $h/nombre = 'Hospital San Carlos' " +
                            "return <medico>{$m/nombre}{$m/especialidad}</medico>";

            XdmValue resultado = ejecutarXQuery(xquery, archivoMedicos, archivoHospitales);
            for (XdmItem item : resultado) {
                System.out.println(item.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mostrarMedicosSevilla(String archivoMedicos, String archivoHospitales) {
        try {
            String xquery =
                    "for $m in $medicos//medico " +
                            "let $h := $hospitales//hospital[@id = $m/hospital_id] " +
                            "where $h/ciudad = 'Sevilla' " +
                            "return <medico>{$m/nombre}{$m/especialidad}<hospital>{$h/nombre/text()}</hospital></medico>";

            XdmValue resultado = ejecutarXQuery(xquery, archivoMedicos, archivoHospitales);
            for (XdmItem item : resultado) {
                System.out.println(item.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mostrarMedicosYCiudadHospital(String archivoMedicos, String archivoHospitales) {
        try {
            String xquery =
                    "for $m in $medicos//medico " +
                            "let $h := $hospitales//hospital[@id = $m/hospital_id] " +
                            "return <medico>{$m/nombre}{$m/especialidad}<hospital>{$h/nombre/text()}</hospital>{$h/ciudad}</medico>";

            XdmValue resultado = ejecutarXQuery(xquery, archivoMedicos, archivoHospitales);
            for (XdmItem item : resultado) {
                System.out.println(item.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}