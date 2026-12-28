/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.aml.aml.consola;

import com.aml.aml.consola.servicio.DeteccionService;
import com.aml.aml.consola.dao.AlertaDAO;
import java.util.Scanner;

/**
 *
 * @author jcvm
 */
public class AmlConsola {

   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    AlertaDAO alertaDAO = new AlertaDAO();
    int opcion;

    do {
        System.out.println("\n=== SISTEMA AML ===");
        System.out.println("1. Ejecutar reglas de detección");
        System.out.println("2. Ver alertas pendientes");
        System.out.println("3. Ver todas las alertas");
        System.out.println("4. Cambiar estado de una alerta");
        System.out.println("0. Salir");
        System.out.print("Opción: ");

        try {
            opcion = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            opcion = -1;
        }

        try {
            switch (opcion) {
                case 1: {
                    int nuevas = new DeteccionService().ejecutarReglas();
                    System.out.println("Alertas generadas: " + nuevas);
                    break;
                }
                case 2:
                    alertaDAO.listar("PENDIENTE");
                    break;
                case 3:
                    alertaDAO.listar(null);
                    break;
                case 4: {
                    System.out.print("ID de la alerta: ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Nuevo estado (1=REVISADA, 2=DESCARTADA): ");
                    String op = sc.nextLine().trim();

                    String nuevo = op.equals("1") ? "REVISADA"
                                 : op.equals("2") ? "DESCARTADA" : null;
                    if (nuevo == null) {
                        System.out.println("Estado no válido.");
                        break;
                    }
                    System.out.print("Nombre del analista: ");
                    String analista = sc.nextLine().trim();
                    boolean ok = alertaDAO.actualizarEstado(id, nuevo, analista);
                    System.out.println(ok ? "Alerta actualizada."
                                          : "No existe una alerta con ese ID.");
                    break;
                }
                case 0:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    } while (opcion != 0);
  }
}
