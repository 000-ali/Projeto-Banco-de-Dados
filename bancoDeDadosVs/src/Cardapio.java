/**
 * Autor: Aline de Oliveira Tiburcio Souza
 * Projeto: Sistema de Cardápio
 * Objetivo: Realizar operações CRUD em duas tabelas relacionadas (categoria e itemcardapio)
 */



import java.math.BigDecimal;
import java.sql.*;
import java.sql.SQLException;
import java.util.Scanner;
public class Cardapio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3307/cardapio";
        String user = "root";
        String password = "";

        int opcao = 0;

        while(opcao != 14){

            System.out.println("\n------ MENU ------");
            System.out.println("1 - Incluir Dados - Tabela auxiliar (Categoria)");
            System.out.println("2 - Alterar Dados - Tabela auxiliar (Categoria)");
            System.out.println("3 - Excluir Dados - Tabela auxiliar (Categoria)");
            System.out.println("4 - Pesquisar Dados - Tabela auxiliar (Categoria)");
            System.out.println("5 - Mostrar Dados - Tabela auxiliar (Categoria)");
            System.out.println("6 - Incluir Dados - Tabela principal (itemCardapio)");
            System.out.println("7 - Alterar Dados - Tabela principal (itemCardapio)");
            System.out.println("8 - Excluir dados - Tabela principal (itemCardapio)");
            System.out.println("9 - Pesquisar Dados PK - Tabela principal (itemCardapio)");
            System.out.println("10 - Pesquisar Dados I - Tabela principal (itemCardapio)");
            System.out.println("11 - Pesquisar Dados II - Tabela principal (itemCardapio)");
            System.out.println("12 - Listar as informações conjugadas");
            System.out.println("13 - Mostrar Dados - Tabela auxiliar (itemcardapio)");
            System.out.println("14- Fim!");

            System.out.println("Digite a opção desejada: ");
            opcao = sc.nextInt();

            sc.nextLine();
            switch(opcao){

                //- Opção para inserir dados na tabela auxiliar (categoria)
                case 1:
                    try (Connection con = DriverManager.getConnection(url,user,password)) {
                        String sqlMostrar = "SELECT * FROM categoria";

                        // Prepara o comando

                        PreparedStatement stmt = con.prepareStatement(sqlMostrar);
                        ResultSet rs = stmt.executeQuery();

                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt("idCategoria") + " | Nome: " + rs.getString("nomeCategoria"));
                        }

                        System.out.println("\nInserindo dados na tabela auxiliar (categoria). ");
                        System.out.println("Categoria do produto: ");
                        String nomeCategoria = sc.nextLine();
                        // //
                        while (nomeCategoria.isEmpty()) {
                            System.out.println("Nome inválido! Digite novamente: ");
                            nomeCategoria = sc.nextLine().trim();
                        }

                        String sqlcategoria = "INSERT INTO categoria (nomeCategoria) VALUES (?)";
                        PreparedStatement stmtcategoria  = con.prepareStatement(sqlcategoria, Statement.RETURN_GENERATED_KEYS);
                        stmtcategoria.setString(1, nomeCategoria);
                        stmtcategoria.executeUpdate();

                        stmtcategoria.getGeneratedKeys();
                        int idCategoria = 0;
                        if (rs.next()){
                            idCategoria = rs.getInt(1);
                        }

                        stmtcategoria.close();
                    }catch(SQLException e){
                        System.out.println("ERRO: " + e.getMessage());
                    }
                    break;
                //- Opção para alterar dados da tabela auxiliar (categoria)
                case 2:
                    try (Connection con = DriverManager.getConnection(url,user, password)) {

                        System.out.println("\n--- Tabela Categorias ---");
                        String sqlMostrar = "SELECT * FROM categoria";
                        PreparedStatement stmt = con.prepareStatement(sqlMostrar);
                        ResultSet rs = stmt.executeQuery();

                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt("idCategoria") + " | Nome: " + rs.getString("nomeCategoria"));
                        }

                        stmt.close();

                        //
                        System.out.println("Alterando dados na tabela auxiliar (categoria).");
                        System.out.println("ID categoria: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Nova categoria: ");
                        String novaCategoria = sc.nextLine();

                        // //
                        while (novaCategoria.isEmpty()) {
                            System.out.println("Nome inválido! Digite novamente: ");
                            novaCategoria = sc.nextLine().trim();
                        }

                        String sql = "UPDATE categoria SET nomeCategoria = ? WHERE idCategoria = ?";
                        PreparedStatement stmtUpdate = con.prepareStatement(sql);

                        stmtUpdate.setString(1, novaCategoria);
                        stmtUpdate.setInt(2, id);

                        stmtUpdate.executeUpdate();
                        stmtUpdate.close();

                        System.out.println("Categoria atualizada!");
                    } catch (SQLException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                //- Opção para deletar dados da tabela auxiliar (categoria)
                case 3:
                    try(Connection con = DriverManager.getConnection(url, user, password)) {

                        System.out.println("\n--- Tabela Categorias---");
                        String sqlMostrar = "SELECT * FROM categoria";
                        PreparedStatement stmt = con.prepareStatement(sqlMostrar);
                        ResultSet rs = stmt.executeQuery();

                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt("idCategoria") +
                                    " | Nome: " + rs.getString("nomeCategoria"));
                        }
                        stmt.close();

                        //
                        System.out.println("Deletando dados na tabela auxiliar (categoria).");
                        System.out.println("Digite o ID da categoria que deseja deletar: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        // verifica se o ID informado existe
                        String sqlCheck = "SELECT * FROM categoria WHERE idCategoria = ?";
                        PreparedStatement ch = con.prepareStatement(sqlCheck);
                        ch.setInt(1, id);
                        ResultSet rsCheck = ch.executeQuery();

                        if (!rsCheck.next()) {
                            System.out.println("ID não encontrado!");
                            break;
                        }

                        //- Primeiro apaga a categoria (por causa da FK)??
                        String sqlcategoria = "DELETE FROM categoria WHERE idCategoria = ? ";
                        PreparedStatement stmtcategoria = con.prepareStatement(sqlcategoria);
                        stmtcategoria.setInt(1, id);
                        stmtcategoria.executeUpdate();

                        System.out.println("Categoria e item removido!");
                        stmtcategoria.close();

                    } catch (SQLException e ) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                    //- Pesquisando dados na tabela auxiliar (categoria)
                case 4:
                    try(Connection con = DriverManager.getConnection(url, user, password)) {

                        System.out.println("Pesquisando dados na tabela auxiliar (categoria).");
                        System.out.println("Digite o ID da categoria: ");
                        int idPesquisa = sc.nextInt();
                        sc.nextLine();

                        String sql = "SELECT * FROM categoria WHERE idCategoria = ? ";

                        PreparedStatement stmt = con.prepareStatement(sql);
                        stmt.setInt(1, idPesquisa);
                        ResultSet rs = stmt.executeQuery();
                        if (rs.next()) {
                            System.out.println("Categoria : " + rs.getString("nomeCategoria"));
                        } else {
                            System.out.println("Categoria não encontrada.");
                        }

                        stmt.close();
                    }catch (SQLException e){
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                    //- Mostrando dados da tabela auxiliar (categoria)
                case 5:
                    try(Connection con = DriverManager.getConnection(url, user, password)) {
                        System.out.println("Mostrando tabela Categoria.");
                        String sql = "SELECT * FROM categoria";
                        PreparedStatement stmt = con.prepareStatement(sql);
                        ResultSet rs = stmt.executeQuery();

                        System.out.println("\n---Categorias---");
                        while (rs.next()) {
                            int idCategoria= rs.getInt("idCategoria");
                            String nomeCategoria = rs.getString("nomeCategoria");

                            System.out.println("ID: " + idCategoria + " | Nome: " + nomeCategoria);
                        }
                        stmt.close();

                    }catch (SQLException e){
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                    //- Inserir dados na tabela principal
                case 6:
                    try(Connection con = DriverManager.getConnection(url, user, password)) {
                        System.out.println("\n--- Tabela Categorias ---");

                        String sqlMostrar = "SELECT * FROM categoria";
                        PreparedStatement stmt = con.prepareStatement(sqlMostrar);
                        ResultSet rs = stmt.executeQuery();

                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt("idCategoria") +
                                    " | Nome: " + rs.getString("nomeCategoria"));
                        }
                        stmt.close();
                        // //
                        System.out.println("Inserindo dados na tabela principal (itemCardapio).");
                        System.out.println("Nome do produto: ");
                        String nomeItem = sc.nextLine();

                        while (nomeItem.isEmpty()) {
                            System.out.println("Nome inválido! Digite novamente:");
                            nomeItem = sc.nextLine().trim();
                        }

                        System.out.println("Preço do item: ");
                        BigDecimal preco = sc.nextBigDecimal();
                        sc.nextLine();

                        while (preco.compareTo(BigDecimal.ZERO) <= 0) {
                            System.out.println("Preço inválido! Digite novamente:");
                            preco = sc.nextBigDecimal();
                        }

                        System.out.println("ID da categoria: ");
                        int idCategoria = sc.nextInt();
                        sc.nextLine();

                        String sqlValidar = "SELECT * FROM categoria WHERE idCategoria = ?";
                        PreparedStatement validar = con.prepareStatement(sqlValidar);
                        validar.setInt(1, idCategoria);
                        ResultSet ver = validar.executeQuery();

                        if (!ver.next()) {
                            System.out.println("Categoria não existe!");
                            break;
                        }

                        String sqlitemCardapio = "INSERT INTO itemcardapio (nomeItem, preco, idCategoria) VALUES (?,?,?)";
                        PreparedStatement stmtitemCardapio = con.prepareStatement(sqlitemCardapio);

                        stmtitemCardapio.setString(1, nomeItem);
                        stmtitemCardapio.setBigDecimal(2, preco);
                        stmtitemCardapio.setInt(3, idCategoria);

                        stmtitemCardapio.executeUpdate();

                        stmtitemCardapio.close();

                        System.out.println("Item inserido com sucesso!!");
                    }catch(SQLException e){
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                    //- Alterar dados na tabela principal
                    //- Necessario incluir o SELECT para fazer a pesquisa e depois fazer a alteração da tabela
                case 7:
                    try(Connection con = DriverManager.getConnection(url, user, password)) {
                        System.out.println("\n--- Itens do cardapio ---");

                        String sqlMostrar = "SELECT * FROM itemcardapio";
                        PreparedStatement stmt = con.prepareStatement(sqlMostrar);
                        ResultSet rs = stmt.executeQuery();

                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt("idItem") +
                                    " | Nome: " + rs.getString("nomeItem") +
                                    " | Preço: " + rs.getBigDecimal("preco") +
                                    " | Categoria: " + rs.getInt("idCategoria"));
                        }
                        stmt.close();

                        // //
                        System.out.println("Alterando dados na tabela principal (itemcardapio).");
                        System.out.println("Digite o ID item : ");
                        int idItem = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Item: ");
                        String novoItem = sc.nextLine();

                        String sqlCheck = "SELECT * FROM itemcardapio WHERE idItem = ?";
                        PreparedStatement stCheck = con.prepareStatement(sqlCheck);
                        stCheck.setInt(1, idItem);
                        ResultSet rsCheck = stCheck.executeQuery();

                        if (!rsCheck.next()) {
                            System.out.println("Item não encontrado!");
                            break;
                        }

                        System.out.println("Preço do item alterado: ");
                        BigDecimal novoPreco = sc.nextBigDecimal();
                        sc.nextLine();

                        while (novoPreco.compareTo(BigDecimal.ZERO) <= 0) {
                            System.out.println("Preço inválido! Digite novamente:");
                            novoPreco = sc.nextBigDecimal();
                        }

                        System.out.println("ID da categoria do item a ser alterado: ");
                        int idCategoria = sc.nextInt();
                        sc.nextLine();

                        String checkFk = "SELECT * FROM categoria WHERE idCategoria = ?";
                        PreparedStatement chk = con.prepareStatement(checkFk);
                        chk.setInt(1, idCategoria);
                        ResultSet rchk = chk.executeQuery();

                        if (!rchk.next()) {
                            System.out.println("Categoria não existe!");
                            break;
                        }

                        String sqlitemCardapio = "UPDATE itemcardapio SET nomeItem = ?, preco = ?, IdCategoria = ? WHERE idItem = ? ";
                        PreparedStatement stmtitem = con.prepareStatement(sqlitemCardapio);

                        stmtitem.setString(1, novoItem);
                        stmtitem.setBigDecimal(2, novoPreco);
                        stmtitem.setInt(3, idCategoria);
                        stmtitem.setInt(4, idItem);

                        stmtitem.executeUpdate();
                        stmtitem.close();

                        System.out.println("Item atualizado!");
                    }catch (SQLException e){
                        System.out.println("Erro : " + e.getMessage());
                    }
                    break;
                    //- Excluir dados da tabela principal
                    // - Aqui sera necessario fazer a pesquisa e mostrar a tabela para poder ser feito a exclusão (fazer o Select nessa tabela)
                case 8:
                    try(Connection con = DriverManager.getConnection(url, user,password)){

                        System.out.println("\n--- Itens cadastrados ---");
                        String sqlMostrar = "SELECT * FROM itemcardapio";
                        PreparedStatement stmt = con.prepareStatement(sqlMostrar);
                        ResultSet rs = stmt.executeQuery();

                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt("idItem") +
                                    " | Nome: " + rs.getString("nomeItem") +
                                    " | Preço: " + rs.getBigDecimal("preco") +
                                    " | Categoria: " + rs.getInt("idCategoria"));
                        }

                        stmt.close();
                        // //
                        System.out.println("Id do item que deseja deletar: ");
                        int idItem = sc.nextInt();
                        sc.nextLine();

                        String sqlCheck = "SELECT * FROM itemcardapio WHERE idItem = ?";
                        PreparedStatement check = con.prepareStatement(sqlCheck);
                        check.setInt(1, idItem);
                        ResultSet rsCheck = check.executeQuery();

                        if (!rsCheck.next()) {
                            System.out.println("Item não encontrado!");
                            break;
                        }

                        String sqlidItem = "DELETE FROM itemcardapio WHERE idItem = ? ";
                        PreparedStatement stmtitemCardapio = con.prepareStatement(sqlidItem);
                        stmtitemCardapio.setInt(1,idItem);
                        stmtitemCardapio.executeUpdate();

                        System.out.println("Item removido!");
                    }catch (SQLException e){
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 9:
                    // - Pesquisar dados PK- Pesquisar Dados I e Pesquisar Dados II
                    try(Connection con = DriverManager.getConnection(url, user, password)){
                        System.out.println("Digite a PK que deseja pesquisar (itemCardapio): ");
                        int chavePK = sc.nextInt();
                        sc.nextLine();

                        String sql = "SELECT * FROM itemcardapio WHERE idItem = ? ";
                        PreparedStatement stmt = con.prepareStatement(sql);
                        stmt.setInt(1, chavePK);
                        ResultSet rs = stmt.executeQuery();

                        if (rs.next()) {
                            System.out.println("\nItem encontrado:");
                            System.out.println("Nome: " + rs.getString("nomeItem"));
                            System.out.println("Preço: " + rs.getBigDecimal("preco"));
                            System.out.println("Categoria ID: " + rs.getInt("idCategoria"));
                        } else {
                            System.out.println("Nenhum item encontrado!");
                        }

                    }catch (SQLException e){
                        System.out.println("Erro: " + e.getMessage());
                    }

                    //Pesquisar dados I na tabela principal
                case 10:

                    // //
                    try (Connection con = DriverManager.getConnection(url, user, password)) {
                        System.out.print("Digite parte do nome do item para pesquisar: ");
                        String palavraChave = sc.nextLine();

                        while (palavraChave.isEmpty()) {
                            System.out.println("Entrada inválida! Digite novamente:");
                            palavraChave = sc.nextLine().trim();
                        }

                        String sql = "SELECT * FROM itemcardapio WHERE nomeItem LIKE ?";
                        PreparedStatement stmt = con.prepareStatement(sql);
                        stmt.setString(1, "%" + palavraChave + "%");
                        ResultSet rs = stmt.executeQuery();

                        System.out.println("\n--- Resultado da pesquisa ---");
                        boolean encontrou = false;
                        while (rs.next()) {
                            encontrou = true;
                            System.out.println("ID: " + rs.getInt("idItem") +
                                    " | Nome: " + rs.getString("nomeItem") +
                                    " | Preço: " + rs.getBigDecimal("preco") +
                                    " | Categoria: " + rs.getInt("idCategoria"));
                        }
                        if (!encontrou) {
                            System.out.println("Nenhum item encontrado.");
                        }
                        stmt.close();

                    } catch (SQLException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                    // Pesquisar dados na tabela auxiliar
                case 11:
                    try (Connection con = DriverManager.getConnection(url, user, password)) {
                        System.out.print("Digite parte do nome da categoria para pesquisar: ");
                        String palavraChave = sc.nextLine();

                        while (palavraChave.isEmpty()) {
                            System.out.println("Entrada inválida! Digite novamente:");
                            palavraChave = sc.nextLine().trim();
                        }

                        String sql = "SELECT * FROM categoria WHERE nomeCategoria LIKE ?";
                        PreparedStatement stmt = con.prepareStatement(sql);
                        stmt.setString(1, "%" + palavraChave + "%");
                        ResultSet rs = stmt.executeQuery();
                        System.out.println("\n--- Resultado da pesquisa de categoria ---");
                        boolean encontrou = false;

                        while (rs.next()) {
                            encontrou = true;
                            System.out.println("ID: " + rs.getInt("idCategoria") +
                                    " | Nome: " + rs.getString("nomeCategoria"));
                        }
                        if (!encontrou) {
                            System.out.println("Nenhuma categoria encontrada.");
                        }
                        stmt.close();

                    } catch (SQLException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                    //Mostrando as tabelas com join
                case 12:
                    try (Connection con = DriverManager.getConnection(url, user, password)) {

                        System.out.println("\n--- Itens com suas categorias ---");
                        String sql = "SELECT itemcardapio.idItem, itemcardapio.nomeItem, itemcardapio.preco, " +
                                "categoria.nomeCategoria " +
                                "FROM itemcardapio " +
                                "INNER JOIN categoria ON itemcardapio.idCategoria = categoria.idCategoria";

                        PreparedStatement stmt = con.prepareStatement(sql);
                        ResultSet rs = stmt.executeQuery();

                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt("idItem") +
                                    " | Nome: " + rs.getString("nomeItem") +
                                    " | Preço: " + rs.getBigDecimal("preco") +
                                    " | Categoria: " + rs.getString("nomeCategoria"));
                        }

                        stmt.close();

                    } catch (SQLException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                case 13:
                    try(Connection con = DriverManager.getConnection(url, user, password)) {
                        System.out.println("Mostrando tabela itemcardapio.");
                        String sql = "SELECT * FROM itemcardapio";
                        PreparedStatement stmt = con.prepareStatement(sql);
                        ResultSet rs = stmt.executeQuery();

                        System.out.println("\n---Item Cardapio---");
                        while (rs.next()) {
                            int idItem= rs.getInt("idItem");
                            String nomeItem = rs.getString("nomeItem");
                            int preco = rs.getInt("preco");
                            int idCategoria = rs.getInt("idCategoria");

                            System.out.println("ID: " + idItem + " | Item : " + nomeItem + " | Preço : " + preco + " | Categoria : " + idCategoria);
                        }
                        stmt.close();

                    }catch (SQLException e){
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;

                case 14:
                    System.out.println("Encerrando! ");

                    break;
            }
        }
    }
}
