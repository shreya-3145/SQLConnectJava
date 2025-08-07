import java.sql.*;

public class Connect_mySql{
	public static void main(String[] args){

		try{
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/db","root","");
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("select*from record");

			System.out.println("ID\tName\t\t\tAge\tAddress");
			while(rs.next()){
				System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t\t"+rs.getInt(3)+"\t"+rs.getString(4));
			}

		}catch(ClassNotFoundException | SQLException e){
			System.out.println(e.toString());
		}

	}
}