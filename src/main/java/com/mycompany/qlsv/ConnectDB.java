package com.mycompany.qlsv;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectDB {
    public static Connection getConnection() {
        Connection conn = null;

        try {
            String url = "jdbc:sqlserver://localhost:1433;"
        + "databaseName=QLSINHVIEN;"
        + "encrypt=true;"
        + "trustServerCertificate=true";

            String user = "sa";
            String password = "123456";

            conn = DriverManager.getConnection(url, user, password);

            System.out.println("Ket noi SQL Server thanh cong!");

        } catch (Exception e) {
            System.out.println("Loi: " + e.getMessage());
        }

        return conn;
    }
}
