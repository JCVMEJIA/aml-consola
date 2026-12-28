/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aml.aml.consola.reglas;

import java.math.BigDecimal;
import java.sql.*;
/**
 *
 * @author jcvm
 */
public class ReglaMovimientoRapido {
    public int ejecutar(Connection con) throws SQLException {
    String sql = "{call sp_regla_movimiento_rapido(?, ?, ?, ?)}";
    try (CallableStatement cs = con.prepareCall(sql)) {
    cs.setBigDecimal(1, new BigDecimal("3000"));
    cs.setInt(2, 24);
    cs.setBigDecimal(3, new BigDecimal("90"));
    cs.registerOutParameter(4, Types.INTEGER);
    cs.execute();
    return cs.getInt(4);
}
}
}

