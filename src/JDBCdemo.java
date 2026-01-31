import java.sql.*;

public class JDBCdemo {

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
            Statement statement = connection.createStatement();
            String query1 = "select * FROM students";
            //String query = String.format("INSERT INTO students(name, age, marks) VALUES('%s', %d, %f)","Prathamesh",22,97.2);
            //String query1 = String.format("UPDATE students SET age=%d WHERE id = %d", 21, 2);

            //int insertedRows = statement.executeUpdate(query1);

//            if(insertedRows > 0){
//                System.out.println("Row inserted successfully");
//            }
//            else{
//                System.out.println("Row Not inserted");
//            }

            String query = "DELETE FROM students WHERE id = 2";
            int insertedRows1 = statement.executeUpdate(query);
            ResultSet resultSet = statement.executeQuery(query1);


            while(resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                double marks = resultSet.getDouble("marks");
                System.out.println("ID :"+id);
                System.out.println("Name :"+name);
                System.out.println("Age :"+age);
                System.out.println("Marks :"+marks);
            }


            if(insertedRows1 > 0){
                System.out.println("Row Deleted successfully");
            }
            else{
                System.out.println("Cant Delete the row");
            }
        }
        catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
