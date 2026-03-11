/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mygoaltracker.connection;
import java.sql.*;
/**
 *
 * @author CYBER CAFE
 */
public class DBConnection {
    
public static Connection derbyConnection() throws SQLException
{
    String DATABASE_URL="jdbc:derby://localhost:1527/GoalTracker";
    String username="Sesona";
    String password="sesona";
    Connection connection= DriverManager.getConnection(DATABASE_URL,username,password); 
    
    return connection;
}
    
}
