import java.sql.*;

public class PreparedStatementDemo {

    private static final String url = "jdbc:mysql://localhost:3306/mydb";
    private static final String username = "root";
    private static final String password = "password";

    public static void main(String[] args) {

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            Connection connection = DriverManager.getConnection(url, username, password);
            String query = "INSERT INTO students(name, age, marks) VALUES(?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, "Ankitha");
            preparedStatement.setInt(2, 25);
            preparedStatement.setDouble(3, 84.7);

            int insertedRows = preparedStatement.executeUpdate();

            if(insertedRows > 0){
                System.out.println("Row inserted successfully");
            }
            else{
                System.out.println("Row Not inserted");
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
