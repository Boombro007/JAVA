import java.sql.*;
public class JDBC_Connection{
    public static String dburl = "jdbc:derby://localhost:1527/4F";
    public static Connection con = null;
    public static Statement stmt = null;
    public static ResultSet rs = null;
    public static void main(String []a){
        try{
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            con = DriverManager.getConnection(dburl);
            stmt = (Statement) con.createStatement();
            rs = stmt.executeQuery("Select * from table");

            while(rs.next()){
                System.out.println("Yes");
            }
            con.close();
        }
        catch(Exception sqlEcx){
            sqlEcx.printStackTrace();
        }
    }
}