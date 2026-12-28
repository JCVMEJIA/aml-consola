/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aml.aml.consola.dao;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexion {
    private static final Properties CFG = new Properties();

    static {
        try (FileInputStream in = new FileInputStream("config.properties")) {
            CFG.load(in);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(
                "No se pudo leer config.properties: " + e.getMessage());
        }
    }

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(
            CFG.getProperty("db.url"),
            CFG.getProperty("db.user"),
            CFG.getProperty("db.pass"));
    }
}