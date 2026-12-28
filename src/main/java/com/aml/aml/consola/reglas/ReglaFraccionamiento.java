/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aml.aml.consola.reglas;

//import com.aml.aml.consola.reglas.ReglaFraccionamiento;
//mport com.aml.aml.consola.dao.Conexion;
import java.math.BigDecimal;
import java.sql.*;
/**
 *
 * @author jcvm
 */
public class ReglaFraccionamiento {
    public int ejecutar(Connection con) throws SQLException {
        String sql = "{call sp_regla_fraccionamiento(?, ?, ?, ?)}";
        try (CallableStatement cs = con.prepareCall(sql)) {
            
            cs.setBigDecimal(1,new BigDecimal("8000"));
            cs.setBigDecimal(2, new BigDecimal("9999.99"));
            cs.setInt(3, 3);
            cs.registerOutParameter(4, Types.INTEGER);
            
            cs.execute();
            return cs.getInt(4);
        }
    }
}
