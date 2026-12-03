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
        Statement st = con.createStatement();
        ResultSet res = st.executeQuery("select * from alpha");
        while (res.next()){
            System.out.println(res.getString(1) + " -> " + res.getString(2) + " -> " + res.getString(3));
        }
//        Statement stat = con.createStatement();
//        stat.executeUpdate("insert into alpha (vid , name , age) values ('123','jai',123)");
//        System.out.println("k");
        con.close();
    }
}
