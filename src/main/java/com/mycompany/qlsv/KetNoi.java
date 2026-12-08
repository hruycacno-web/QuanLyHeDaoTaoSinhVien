package com.mycompany.qlsv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KetNoi {
    public static Connection getConnection() {
        String url = "jdbc:sqlserver://localhost:1433;"
                   + "databaseName=QLSINHVIEN;"
                   + "encrypt=true;"
                   + "trustServerCertificate=true;";

        String user = "sa";
        String password = "123456";

        try {
            Connection conn = DriverManager.getConnection(
                url, user, password
            );

            System.out.println("Kết nối SQL thành công!");
            return conn;

        } catch (SQLException e) {
            System.out.println("Kết nối thất bại!");
            e.printStackTrace();
            return null;
        }
    }
}
