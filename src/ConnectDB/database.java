package ConnectDB;

import java.sql.Connection;
import java.sql.DriverManager;

public class database {

    private static database instance;
    private Connection con;

    private database() {}

    public static database getInstance() {
        if (instance == null) {
            instance = new database();
        }
        return instance;
    }

    public void connect() throws Exception {
        if (con != null && !con.isClosed()) return;

        String url = "jdbc:sqlserver://localhost:1433;"
                + "databaseName=QLKhachSanLuxury;"
                + "encrypt=true;trustServerCertificate=true;";
        String user = "sa";
        String pass = "sapassword"; //

        con = DriverManager.getConnection(url, user, pass);
    }

    public Connection getConnection() {
        return con;
    }
}