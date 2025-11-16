package com.example.jdbc;

import java.sql.*;

public class JdbcMetaExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/empresa?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "root123";

        // Si prefieres usar root:
        // String user = "root"; String password = "root123";

        // 1) Conexión: Conéctate a la base de datos 'empresa' (DriverManager.getConnection)
        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            // 5) DatabaseMetaData: Obtener e imprimir nombre del producto,
            //    versión del motor y driver JDBC (conn.getMetaData())
            DatabaseMetaData dbMeta = conn.getMetaData();
            System.out.println("Database product name: " + dbMeta.getDatabaseProductName());
            System.out.println("Database product version: " + dbMeta.getDatabaseProductVersion());
            System.out.println("JDBC driver name: " + dbMeta.getDriverName());
            System.out.println("JDBC driver version: " + dbMeta.getDriverVersion());
            System.out.println("--------------------------------------------------");

            String sql = "SELECT * FROM empleados";

            // 2) Consulta: Ejecutar "SELECT * FROM empleados" (Statement / executeQuery)
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                // 4) ResultSetMetaData: Obtener e imprimir número de columnas,
                //    nombre y tipo de cada columna (rs.getMetaData())
                ResultSetMetaData rsMeta = rs.getMetaData();
                int columnCount = rsMeta.getColumnCount();
                System.out.println("Número de columnas: " + columnCount);

                for (int i = 1; i <= columnCount; i++) {
                    System.out.printf("Columna %d: nombre=%s, tipo=%s, clase=%s%n",
                            i,
                            rsMeta.getColumnName(i),
                            rsMeta.getColumnTypeName(i),
                            rsMeta.getColumnClassName(i));
                }
                System.out.println("--------------------------------------------------");

                // 3) Mostrar filas: Iterar el ResultSet e imprimir los datos de todos los empleados (while (rs.next()))
                System.out.println("Filas de la tabla empleados:");

                while (rs.next()) {
                    StringBuilder row = new StringBuilder();
                    for (int i = 1; i <= columnCount; i++) {
                        Object value = rs.getObject(i);
                        row.append(rsMeta.getColumnName(i)).append("=").append(value);
                        if (i < columnCount) row.append(", ");
                    }
                    System.out.println(row.toString());
                }
            }

        } catch (SQLException e) {
            System.err.println("Error de conexión o SQL:");
            e.printStackTrace();
        }
    }
}
