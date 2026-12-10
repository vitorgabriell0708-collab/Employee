package application;

import java.sql.Connection;

import db.DB;

public class Program2 {
    public static void main(String[] args) {
        Connection conn = DB.getConnection();
        System.out.println("Conectado");
        DB.closeConnection();
    }
    
    
}
