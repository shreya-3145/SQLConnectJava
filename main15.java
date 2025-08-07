import java.sql.*;

public class main15{
	public static void main(String[] args){
	
		try{
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb1","root","");
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("select * from record1");
			
			System.out.println("ID\tName\t\tAge\tAddress");
			while(rs.next()){
				System.out.print(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getInt(3)+"\t"+rs.getString(4)+"\n");
			}

		}catch(ClassNotFoundException | SQLException e){
			System.out.println(e.toString());
		}

	}
}