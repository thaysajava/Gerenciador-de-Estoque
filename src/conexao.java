import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexao{
    private static final String url = ConfiguracaoDB.url;
    private static final String user = ConfiguracaoDB.user;
    private static final String password = ConfiguracaoDB.password;

    private static Connection con;
    public static Connection getConexao(){


        try {
            if (con == null){
                con = DriverManager.getConnection(url, user, password);
                return con;
            }else{
                return con;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}