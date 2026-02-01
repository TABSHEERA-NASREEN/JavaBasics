package jdbc;


import java.sql.*;

class Student {
    int id;
    String name;
}

class StudentDAO {
    Connection conn = null;
    public void connect() throws SQLException, ClassNotFoundException {
        String url = "jdbc:mysql://localhost:3306/demo";
        String user = "root";
        String password = "root";
        Class.forName("com.mysql.jdbc.Driver");
        conn = DriverManager.getConnection(url,user,password);
    }
    public Student getStudent(int id) throws ClassNotFoundException {
        try {
            String query = "select name from student where id="+id;
            Student s= new Student();
            s.id=id;
            connect();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query);
            rs.next();
            String name = rs.getString(1);
            s.name=name;
            return s;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void addStudent(Student s) throws ClassNotFoundException {
        String query = "insert into student values(?,?)";
        try {
            connect();
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setInt(1,s.id);
            pst.setString(2,s.name);
            pst.executeUpdate();
        } catch (Exception e) {
            System.out.println(e);
        }

    }
}
public class DaoDemo {
    public static void main(String[] args) throws ClassNotFoundException {
        StudentDAO dao = new StudentDAO();
        Student s1= dao.getStudent(5);
        System.out.println(s1.name);
        Student s2= new Student();
        s2.name="Naziya";
        s2.id=10;
        dao.addStudent(s2);
    }
}
