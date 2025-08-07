import java.sql.*;

public class Main{
    public static void main(String[] args){
        try{
            Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","");
            System.out.println("Connected");

        }catch(ClassNotFoundException | SQLException e){
            System.out.println(e.toString());
        }
    }
}