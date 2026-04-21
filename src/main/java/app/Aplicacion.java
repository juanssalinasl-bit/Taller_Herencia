/*
 * Programa para calcular la Nomina de Empleados de una Empresa
 * Autor: Juan Sebastian Salinas Luna
 * Fecha: Abril 2026
 * Licencia: GNU GPL v3
 */

package app;

import model.CategoriaEmpleado;
import model.Empleado;
import model.EmpleadoPlanta;
import model.EmpleadoVentas;
import model.EmpleadoTemporal;
import model.Empresa;


import javax.swing.*;

public class Aplicacion {
    public static void main(String[] args) {
        Empresa empresa = new Empresa("Uniquindio");

        empresa.registrarEmpleado(new EmpleadoPlanta(
                "juan",
                "1208884400",
                24,
                2000000f,
                CategoriaEmpleado.JUNIOR,
                4f,
                4f,
                "Tester",
                0,
                75f,
                200f
        ));



        boolean salir = false;

        while (!salir) {
            String menu = """
                       MENU  Uniuindío 
                    1 Lista de Empleados
                    2 Agregar Empleado
                    3 Buscar Empleado
                    4 Actualizar Empleado
                    5 Eliminar Empleado
                    6 Mostrar Empleado Mayor Salario
                    7 Mostrar Nomina Total
                    8 Resumen De Pagos
                    9 Cerrar
                    
                    - Escoja una opcion:
                    """;

            String opcionStr = JOptionPane.showInputDialog(menu);
            if (opcionStr == null) break;

            int opcion;

            try {
                opcion = Integer.parseInt(opcionStr);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Ingrese un número válido");
                continue;
            }

            switch (opcion) {

                // 1 LISTA
                case 1 -> {
                    if (empresa.getListaEmpleados().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay empleados");
                    } else {
                        StringBuilder lista = new StringBuilder("EMPLEADOS:\n\n");
                        for (Empleado e : empresa.getListaEmpleados()) {
                            lista.append(e).append("\n");
                        }
                        JOptionPane.showMessageDialog(null, lista.toString());
                    }
                }

                // 2 AGREGAR
                case 2 -> {
                    Empleado nuevo = crearEmpleado();
                    if (nuevo != null) {
                        JOptionPane.showMessageDialog(null,
                                empresa.registrarEmpleado(nuevo));
                    }
                }

                // 3 BUSCAR
                case 3 -> {
                    String doc = JOptionPane.showInputDialog("Documento:");
                    Empleado e = empresa.buscarEmpleadoPorDocumento(doc);

                    JOptionPane.showMessageDialog(null,
                            (e != null) ? e : "No encontrado");
                }

                // 4 ACTUALIZAR
                case 4 -> {
                    String doc = JOptionPane.showInputDialog("Documento:");
                    String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre:");

                    JOptionPane.showMessageDialog(null,
                            empresa.actualizarEmpleado(doc, nuevoNombre));
                }

                // 5 ELIMINAR
                case 5 -> {
                    String doc = JOptionPane.showInputDialog("Documento:");

                    JOptionPane.showMessageDialog(null,
                            empresa.eliminarEmpleado(doc));
                }

                // 🔹 6 MAYOR SALARIO
                case 6 -> {
                    Empleado e = empresa.mayorSalario();

                    JOptionPane.showMessageDialog(null,
                            (e != null) ? e : "No hay empleados");
                }

                // 🔹 7 NOMINA
                case 7 -> {
                    JOptionPane.showMessageDialog(null,
                            "Total nómina: " + empresa.nominaTotal());
                }

                // 🔹 8 RESUMEN
                case 8 -> {
                    JOptionPane.showMessageDialog(null,
                            empresa.mostrarResumenPagos());
                }

                case 9 -> {
                    salir = true;
                    JOptionPane.showMessageDialog(null, "Cerrando...");
                }

                default -> JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        }
    }

    //
    public static Empleado crearEmpleado() {

        String[] tipos = {"Planta", "Ventas", "Temporal"};

        String tipo = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione tipo de empleado:",
                "Tipo",
                JOptionPane.QUESTION_MESSAGE,
                null,
                tipos,
                tipos[0]
        );

        if (tipo == null) return null;

        try {
            String nombre = JOptionPane.showInputDialog("Nombre:");
            String doc = JOptionPane.showInputDialog("Documento:");
            int edad = Integer.parseInt(JOptionPane.showInputDialog("Edad:"));
            float salarioBase = Float.parseFloat(JOptionPane.showInputDialog("Salario base:"));

            String catStr = JOptionPane.showInputDialog("Categoria (JUNIOR, SEMI_SENIOR, SENIOR):");
            CategoriaEmpleado categoria = CategoriaEmpleado.valueOf(catStr.toUpperCase());

            float salud = Float.parseFloat(JOptionPane.showInputDialog("Descuento salud (%):"));
            float pension = Float.parseFloat(JOptionPane.showInputDialog("Descuento pension (%):"));

            // SEGÚN TIPO
            switch (tipo) {

                case "Planta" -> {
                    String cargo = JOptionPane.showInputDialog("Cargo:");
                    int horas = Integer.parseInt(JOptionPane.showInputDialog("Horas extra:"));
                    float valorHora = Float.parseFloat(JOptionPane.showInputDialog("Valor hora extra:"));
                    float auxilio = Float.parseFloat(JOptionPane.showInputDialog("Auxilio transporte:"));

                    return new EmpleadoPlanta(nombre, doc, edad, salarioBase,
                            categoria, salud, pension,
                            cargo, horas, valorHora, auxilio);
                }

                case "Ventas" -> {
                    float ventas = Float.parseFloat(JOptionPane.showInputDialog("Total ventas:"));
                    float comision = Float.parseFloat(JOptionPane.showInputDialog("Porcentaje comisión:"));

                    return new EmpleadoVentas(nombre, doc, edad, salarioBase,
                            categoria, salud, pension,
                            ventas, comision);
                }

                case "Temporal" -> {
                    int dias = Integer.parseInt(JOptionPane.showInputDialog("Días trabajados:"));
                    float valorDia = Float.parseFloat(JOptionPane.showInputDialog("Valor por día:"));

                    return new EmpleadoTemporal(nombre, doc, edad, salarioBase,
                            categoria, salud, pension,
                            dias, valorDia);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error en datos: " + e.getMessage());
        }


        return null;
    }
}