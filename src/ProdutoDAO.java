import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ProdutoDAO {
    public void inserir(Produto p){
        String sql = "INSERT INTO produtos (nome, quantidade, preco) VALUES (?, ?, ?)";

        PreparedStatement ps = null;
        try {
            ps = conexao.getConexao().prepareStatement(sql);
            ps.setString(1, p.getNome());
            ps.setInt(2, p.getQuantidade());
            ps.setDouble(3, p.getPreco());

            ps.execute();



        } catch (SQLException e) {
            e.printStackTrace();
        }


    }
    public void listar(){
        String sql = "SELECT * FROM produtos";

        try(
                Statement stmt = conexao.getConexao().createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- LISTA DE PRODUTOS ---");
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                " | Nome: " + rs.getString("nome") +
                                " | Qtd: " + rs.getInt("quantidade") +
                                " | Preço: R$ " + rs.getDouble("preco")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void atualizar(Produto p){
        String sql = "UPDATE produtos SET nome=?, quantidade=?, preco=? WHERE id=?";

        try(
                PreparedStatement stmt = conexao.getConexao().prepareStatement(sql)){

                stmt.setString(1,p.getNome());
                stmt.setInt(2,p.getQuantidade());
                stmt.setDouble(3,p.getPreco());
                stmt.setInt(4,p.getId());

                if(stmt.executeUpdate() > 0){
                    System.out.println("Produto atualizado");
                }else{
                    System.out.println("Produto não encontrado");

                }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void remover(int id){
        String sql = "DELETE FROM produtos WHERE id=?";

        try(
                PreparedStatement stmt = conexao.getConexao().prepareStatement(sql)){

                stmt.setInt(1, id);

                if(stmt.executeUpdate() > 0){
                    System.out.println("Produto removido");
                }else{
                    System.out.println("Produto não encontrado");

                }
        }catch(SQLException e){
            e.printStackTrace();
        }


    }
    public void removerUmaUnidade(int id) {
        String sqlSelect = "SELECT quantidade FROM produtos WHERE id = ?";
        String sqlUpdate = "UPDATE produtos SET quantidade = quantidade - 1 WHERE id = ?";
        String sqlDelete = "DELETE FROM produtos WHERE id = ?";

        try (
                PreparedStatement psSelect = conexao.getConexao().prepareStatement(sqlSelect)
        ) {
            psSelect.setInt(1, id);
            ResultSet rs = psSelect.executeQuery();

            if (rs.next()) {
                int quantidadeAtual = rs.getInt("quantidade");

                if (quantidadeAtual > 1) {
                    try (PreparedStatement psUpdate =
                                 conexao.getConexao().prepareStatement(sqlUpdate)) {

                        psUpdate.setInt(1, id);
                        psUpdate.executeUpdate();
                        System.out.println("1 unidade removida do produto.");
                    }

                } else if (quantidadeAtual == 1) {
                    try (PreparedStatement psDelete =
                                 conexao.getConexao().prepareStatement(sqlDelete)) {

                        psDelete.setInt(1, id);
                        psDelete.executeUpdate();
                        System.out.println("Produto removido do estoque.");
                    }
                }

            } else {
                System.out.println("Produto não encontrado.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }




}
