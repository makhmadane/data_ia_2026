import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Database db = new Database();
        Connection connection =db.getConnection();

        String sql = "insert into assurance (numero, nom, montant) " +
                "values (?,?,?)";

        try {
           PreparedStatement result = connection.prepareStatement(sql);
           result.setString(1,"ZZ45AD");
           result.setString(2,"AWA DIOP");
           result.setInt(3,1000000);
           result.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

}