package JDBC;
import java.sql.*;

public class Main {
    public static void main(String[] args)throws SQLException,ClassNotFoundException {
        // DB Url
        String url = "jdbc:mysql://localhost:3306/exam";
        // DB Credentials
        String username = "root";
        String password = "Ketan@1317";

        String retrieveQuery = "Select * from dept;"; // st.executeQuery()
//        String insertQuery  = "insert into dept values(69,'Computer Science','Rajpura');"; // st.executeUpdate()
//        String deleteQuery  = "delete from dept where id = 69;";
        String updateQuery  = "update dept set city = 'Longowal' where city = 'Delhi';";

        // Loading Drivers
        try{
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Drivers Loaded Successfully");

        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        // Establishing Connection
        try (Connection connection = DriverManager.getConnection(url,username,password)){
            System.out.println("Connected to database successsfuly");
            System.out.println(connection);
            // PERFORM DB OPERATIONS
            Statement st = connection.createStatement();
//            ResultSet rs = st.executeQuery(retrieveQuery);
            int rowsAffected = st.executeUpdate(updateQuery);
            System.out.println(rowsAffected + " Rows got affected");

//            while(rs.next()){
//                int id = rs.getInt("id");
//                String city = rs.getString("city");
//                String deptName = rs.getString("name");
//                System.out.println(id + " : " + deptName + " -> " + city);
//            }

//            rs.close();
            st.close();
            connection.close();
            System.out.println("Connection Closed Successfully");



        }
        catch (SQLException e){
            System.err.println("Connection Failed : " + e.getMessage());
        }

    }
}
