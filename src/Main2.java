import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main2 {
    public static void main(String[] args) throws Exception{
        /*
        import packages
        load and register
        create connection
        prepare statement
        execute statement
        handle result
         */
        Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jai" , "jaianmol" , "0000");
        System.out.println("hurrah");

    }
}
