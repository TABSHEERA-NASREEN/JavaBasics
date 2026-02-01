package jdbc;
import java.sql.*;

import static java.lang.Class.forName;
//download the connector jar and in project module jars or you can add dependency in pom.xml
//load the driver for mysql we will use mysql driver i.e
// com.mysql.jdbc.driver

public class MysqlDemo {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/demo";
        String user = "root";
        String password = "root";
        Class.forName("com.mysql.jdbc.Driver");
        Connection conn = DriverManager.getConnection(url,user,password);
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("select name from student where id=3");
        while(rs.next()) {
            System.out.println("Name: "+rs.getString("name"));
        }
        ResultSet rs2 = st.executeQuery("select * from student");
        while(rs2.next()) {
            System.out.println("Id: "+rs2.getString(1)+ " Name: "+rs2.getString(2));
        }
        int count= st.executeUpdate("insert into student values(6,'Sony')");
        System.out.println("Nbr of row/s affected: "+count);
        int userid = 7;
        String name = "Ali";
        String query = "insert into student values ("+userid+",'"+name+"')";
        int c = st.executeUpdate(query);
        System.out.println("Nbr of row/s affected: "+c);
        //for a table with multiple columns above ways are not best way to do so
        String query2 = "insert into student values(?,?)";
        PreparedStatement pst = conn.prepareStatement(query2);
        pst.setInt(1,userid);
        pst.setString(2,name);
        int c2= pst.executeUpdate();
        System.out.println("Nbr of row/s affected: "+c2);
        st.close();
        conn.close();

    }
}
