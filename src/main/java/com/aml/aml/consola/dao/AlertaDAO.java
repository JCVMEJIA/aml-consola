/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aml.aml.consola.dao;

import java.sql.*;
import java.util.Set;

/**
 *
 * @author jcvm
 */
public class AlertaDAO {
    private static final Set<String> ESTADOS_VALIDOS =
            Set.of("PENDIENTE", "REVISADA", "DESCARTADA");
    
    //Estado == null -> listar todas alertas
    public void listar(String estado) throws SQLException {
    //armo el script quemado 
    String sql = "SELECT a.id, c.numero, a.regla, a.descripcion, " +
            "a.puntaje, a.estado, a.revisado_por, a.fecha_revision " + 
            "FROM alertas a JOIN cuentas c ON  c.id = a.id_cuenta " +
            "WHERE (? IS NULL OR  a.estado = ?) " +
            "ORDER BY a.puntaje DESC, a.id";
    try(Connection con = Conexion.getConexion();
    PreparedStatement ps = con.prepareStatement(sql)) {
    
    ps.setString(1, estado);
    ps.setString(2, estado);
    
    try (ResultSet rs = ps.executeQuery()) {
    boolean hay = false;
    while (rs.next()) {
       hay = true;
       System.out.println("-----------------------------------");
       System.out.println("Alerta #" + rs.getInt("id")
           + "| Cuenta: " + rs.getString("numero"));
       System.out.println("Regla: " + rs.getString("regla")
           + "| Puntaje: " + rs.getInt("puntaje")
           + "| Estado: " + rs.getString("estado"));
    System.out.println(rs.getString("descripcion"));
    
    String quien = rs.getString("Nombre del analista: ");
    if (quien != null) {
        System.out.println("Revisada por: " + quien + " el " + rs.getTimestamp("fecha_revision"));
    }
}
    if (!hay) {
        System.out.println("No hay alertas para mostrar.");
       
    
      }
    }
  }
}


//true si se actualizo, falso  si no esxite en la base ese id
public boolean actualizarEstado(int id, String nuevoEstado, String analista) throws SQLException {
    if(!ESTADOS_VALIDOS.contains(nuevoEstado)) {
        throw new IllegalArgumentException("Estado no valido: " + nuevoEstado);
    }
    
    //Armo script quemado para actualizar los estados de alerta --
    String sql = "UPDATE alertas SET estado = ?, revisado_por = ?, " +
                  "fecha_revision = NOW() WHERE id = ?";
    try (Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {
        
        ps.setString(1, nuevoEstado);
        ps.setString(2, analista);
        ps.setInt(3, id);
        return ps.executeUpdate() > 0;
    }
    
   }
}

