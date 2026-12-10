
package com.mycompany.bloodbankdbms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/BloodBankDB",
                    "root",
                    ""
            );
            return con;
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }
    }
}
