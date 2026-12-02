import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main2 {
    public static void main(String[] args) throws Exception{
        /*
        import packages
        prepare connection
        prepare statement
        execute statement
        handle result
         */
        Class.forName("org.postgresql.Driver");
        Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jai" , "jaianmol" , "0000");
        System.out.println("thoko");
        Statement st = connection.createStatement();
        ResultSet res = st.executeQuery("select * from test");
        while (res.next()){
            System.out.println(res.getString(1) + "->" + res.getString(2));
        }
    }
}
