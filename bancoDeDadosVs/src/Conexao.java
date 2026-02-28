import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Conexao {
    public static Connection conectar(){
        Connection conexao = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            conexao = DriverManager.getConnection("jdbc:mysql://localhost:3307/cardapio", "root", "");
            System.out.println("Conexão bem-sucedida!");
        }
        catch (ClassNotFoundException e){
            System.out.println("Erro: Driver JDBC não encontrado. ");
        }
        catch (SQLException e){
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
        return conexao;
    }

    public static void main(String[] args){
        conectar();
    }
}
