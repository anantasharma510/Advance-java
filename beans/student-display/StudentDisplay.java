import java.sql.*;

public class StudentDisplay {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college", "root", "password");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from student");

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getInt(3)
                );
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
