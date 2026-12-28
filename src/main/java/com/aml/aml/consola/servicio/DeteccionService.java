/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aml.aml.consola.servicio;

import com.aml.aml.consola.dao.Conexion;
import com.aml.aml.consola.reglas.ReglaFraccionamiento;
import com.aml.aml.consola.reglas.ReglaMovimientoRapido;
import java.sql.Connection;
import java.sql.SQLException;
//import java.math.BigDecimal;
//import java.sql.*;
/**
 *
 * @author jcvm
 */
public class DeteccionService {
    
    public int ejecutarReglas() throws SQLException {
        int total = 0;
        try (Connection con = Conexion.getConexion()) {
                con.setAutoCommit(false);
                try {
                    total += new ReglaFraccionamiento().ejecutar(con);
                    total += new ReglaMovimientoRapido().ejecutar(con);
                    //AQUI VAN LAS DEMAS REGLAS
                    con.commit();
                    
                } catch (SQLException e) {
                    con.rollback();
                    throw e;
                }
            }
            
            return total;
        }
      
    }

