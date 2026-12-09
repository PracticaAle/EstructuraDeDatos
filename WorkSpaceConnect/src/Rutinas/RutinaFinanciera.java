/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Rutinas;

import Datos.Ingreso;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author rueda
 */
public class RutinaFinanciera {

    private String nombreArchivo = "ingresos.txt";

    public boolean registrarIngreso(Ingreso ingreso) {

        if (ingreso.getFecha() == null
                || ingreso.getFecha().trim().isEmpty()
                || ingreso.getTotalIngreso() <= 0) {

            JOptionPane.showMessageDialog(null,
                    "Datos del ingreso incorrectos");
            return false;
        }

        File archivo = new File(nombreArchivo);
        String contenido = "";
        boolean encontrado = false;

        try {

            if (archivo.exists()) {

                Scanner lector = new Scanner(archivo);

                while (lector.hasNextLine()) {

                    String datos[] = lector.nextLine().split(";");

                    if (datos[0].equals(ingreso.getFecha())) {

                        double total = Double.parseDouble(datos[1])
                                + ingreso.getTotalIngreso();

                        contenido = contenido + datos[0] + ";"
                                + total + "\n";

                        encontrado = true;

                    } else {

                        contenido = contenido + datos[0] + ";"
                                + datos[1] + "\n";
                    }
                }

                lector.close();
            }

            if (encontrado == false) {

                contenido = contenido + ingreso.getFecha() + ";"
                        + ingreso.getTotalIngreso() + "\n";
            }

            FileWriter escritor = new FileWriter(nombreArchivo);

            escritor.write(contenido);
            escritor.close();

            return true;

        } catch (IOException e) {

            JOptionPane.showMessageDialog(null,
                    "Error al registrar el ingreso");

            return false;
        }
    }

    public double consultarIngresoPorFecha(String fecha) {

        double total = 0;
        File archivo = new File(nombreArchivo);

        if (archivo.exists()) {

            try {
                Scanner lector = new Scanner(archivo);

                while (lector.hasNextLine()) {

                    String datos[] = lector.nextLine().split(";");

                    if (datos[0].equals(fecha)) {
                        total = total + Double.parseDouble(datos[1]);
                    }
                }

                lector.close();

            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,
                        "Error al consultar los ingresos");
            }
        }

        return total;
    }

    public double calcularTotalAcumulado() {

        double total = 0;
        File archivo = new File(nombreArchivo);

        if (archivo.exists()) {

            try {
                Scanner lector = new Scanner(archivo);

                while (lector.hasNextLine()) {

                    String datos[] = lector.nextLine().split(";");

                    total = total + Double.parseDouble(datos[1]);
                }

                lector.close();

            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,
                        "Error al calcular el total");
            }
        }

        return total;
    }

    public int contarDias() {

        int cantidad = 0;
        String fechas = "";
        File archivo = new File(nombreArchivo);

        if (archivo.exists()) {

            try {
                Scanner lector = new Scanner(archivo);

                while (lector.hasNextLine()) {

                    String datos[] = lector.nextLine().split(";");

                    if (!fechas.contains(";" + datos[0] + ";")) {

                        fechas = fechas + ";" + datos[0] + ";";
                        cantidad++;
                    }
                }

                lector.close();

            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,
                        "Error al contar los dias");
            }
        }

        return cantidad;
    }

    public double calcularPromedio() {

        int dias = contarDias();

        if (dias == 0) {
            return 0;
        }

        return calcularTotalAcumulado() / dias;
    }

    public String generarReporteFinanciero() {

        String mensaje = "REPORTE FINANCIERO\n\n";
        String fechas = "";
        File archivo = new File(nombreArchivo);

        if (archivo.exists()) {

            try {
                Scanner lector = new Scanner(archivo);

                while (lector.hasNextLine()) {

                    String datos[] = lector.nextLine().split(";");

                    if (!fechas.contains(";" + datos[0] + ";")) {

                        mensaje = mensaje + datos[0] + ": "
                                + consultarIngresoPorFecha(datos[0])
                                + "\n";

                        fechas = fechas + ";" + datos[0] + ";";
                    }
                }

                lector.close();

            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,
                        "Error al generar el reporte");
            }
        }

        mensaje = mensaje + "\nTotal acumulado: "
                + calcularTotalAcumulado();

        mensaje = mensaje + "\nDias registrados: "
                + contarDias();

        mensaje = mensaje + "\nPromedio diario: "
                + calcularPromedio();

        return mensaje;
    }

    public void mostrarMenu() {
        int opcion = 0;
        while (opcion != 5) {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(
                        "***MÓDULO FINANCIERO***\n\n"
                        + "1. Consultar ingresos por fecha\n"
                        + "2. Total acumulado\n"
                        + "3. Promedio diario\n"
                        + "4. Reporte financiero\n"
                        + "5. Regresar\n\n"
                        + "Digite una opción:"));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "¡Debe digitar un número válido!");
                opcion = 0;
            }
            if (opcion == 1) {
                String fecha = JOptionPane.showInputDialog("Digite la fecha (día/mes/año, ejemplo 5/12/2026):");
                if (fecha != null) {
                    JOptionPane.showMessageDialog(null, "Ingresos del " + fecha + ": ₡" + consultarIngresoPorFecha(fecha));
                }
            } else if (opcion == 2) {
                JOptionPane.showMessageDialog(null, "Total acumulado: ₡" + calcularTotalAcumulado());
            } else if (opcion == 3) {
                JOptionPane.showMessageDialog(null, "Promedio diario: ₡" + calcularPromedio());
            } else if (opcion == 4) {
                JOptionPane.showMessageDialog(null, generarReporteFinanciero());
            }
        }
    }
}
