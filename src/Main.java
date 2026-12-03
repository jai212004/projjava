import org.postgresql.jdbc.PgConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) throws Exception{
        String url = "jdbc:postgresql://localhost:5432/jai";
        String uname = "jaianmol";
        String pass = "0000";
        String query = "select * from test";
        /*
        import packages
        load and register
        create connection
        create statement
        execute statement
        process result
        close
         */
        Class.forName("org.postgresql.Driver");
        Connection connection = DriverManager.getConnection(url , uname , pass);
        System.out.println("established");
        Statement statement = connection.createStatement();
        ResultSet res = statement.executeQuery(query);
        while (res.next()){
            System.out.println(res.getString(1) + " -> " + res.getString(2));
        }
        connection.close();
    }
}