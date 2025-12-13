/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Lenovo
 */
public class PemesananDb {
    private static final String IP = "192.168.10.209"; 
    private static final String PORT = "1433";
    private static final String DB_NAME = "GameCornerDB"; 
    private static final String USER = "gamecorner";             // atau user SQL kamu
    private static final String PASS = "1234";       // password SQL

    private static final String URL =
        "jdbc:sqlserver://" + IP + ":" + PORT +
        ";databaseName=" + DB_NAME +
        ";encrypt=true;trustServerCertificate=true";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}


