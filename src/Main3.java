import java.sql.*;

public class Main3 {
    public static void main(String[] args) throws Exception{
        /*
        import packages
        load and register
        create connection
        create statement
        execute statement
        handle and process result
        close connection
         */
        Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jai" , "jaianmol" , "0000");
        Statement statement = con.createStatement();
        String query = "insert into alpha (vid , name , age) values (? , ? , ?)";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setString(1 , "819");
        preparedStatement.setString(2 , "yash");
        preparedStatement.setInt(3, 23);
        preparedStatement.executeUpdate();
        ResultSet res = statement.executeQuery("Select * from alpha");
        while (res.next()){
            System.out.println(res.getString(1) + " -> " + res.getString(2) + " -> " + res.getString(3));
        }
    }
}
