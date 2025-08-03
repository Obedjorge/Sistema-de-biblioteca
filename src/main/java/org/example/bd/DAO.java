package org.example.bd;

import org.example.Objects.Admin;
import org.example.Objects.Book;
import org.example.Objects.User;

import javax.swing.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAO {

    public void registerUser(User user){

        String sql = "insert into usuario (nome, senha, email, contacto) values (?,?,?,?)";

        PreparedStatement statement = null;

        try {
            statement = Connection.getConnection().prepareStatement(sql);
            statement.setString(1,user.getName());
            statement.setString(2,user.getPassword());
            statement.setString(3,user.getEmail());
            statement.setInt(4,user.getContact());

            statement.execute();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public ResultSet logInUser(User user) {
        String sql = "SELECT * FROM usuario WHERE email = ? AND senha = ?";

        try {
            PreparedStatement statement = Connection.getConnection().prepareStatement(sql);
            statement.setString(1, user.getEmail());
            statement.setString(2, user.getPassword());

            ResultSet rs = statement.executeQuery();

            // Verifica se encontrou o usuário
            if (rs.next()) {
                boolean isBanido = rs.getBoolean("banido");
                if (isBanido) {
                    JOptionPane.showMessageDialog(null, "Este usuário está banido.");
                    return null;
                }
                // Reposiciona o cursor para a primeira linha
                rs.beforeFirst();
                return rs;
            } else {
                JOptionPane.showMessageDialog(null, "Email ou senha inválidos.");
                return null;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro no login: " + e.getMessage());
            return null;
        }
    }


    public ResultSet logInAdimin(Admin admin){

        String sql = "select * from admins where email = ? and senha = ? ";

        PreparedStatement statement = null;
        try {
            statement = Connection.getConnection().prepareStatement(sql);
            statement.setString(1,admin.getEmail());
            statement.setString(2,admin.getPassword());
            ResultSet rs = statement.executeQuery();
            return rs;
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,e.getMessage());
            return null;
        }

    }
    public Admin getAdminByID(int id){
        String sql = "SELECT * FROM admins WHERE id = ?";
        PreparedStatement statement = null;
        try {
            statement = Connection.getConnection().prepareStatement(sql);
            statement.setInt(1,id);
            ResultSet rs = statement.executeQuery();

            if (rs.next()){
                Admin admin = new Admin();
                admin.setName(rs.getString("nome"));
                admin.setEmail(rs.getString("email"));
                admin.setIdAdmin(rs.getInt("id"));
                admin.setPassword(rs.getString("senha"));
                return admin;

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void upDateAdimin(int id, String email,String senha){
        String sql = "update admins set email = ? , senha = ? where id = ?";

        PreparedStatement statement = null;

        try {
            statement = Connection.conn.prepareStatement(sql);
            statement.setString(1,email);
            statement.setString(2,senha);
            statement.setInt(3,id);

            statement.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }


    }

    public Admin getAdminInfo(String email, String senha) {
        String sql = "SELECT id, senha, nome, email FROM admins WHERE email = ? AND senha = ?";
        PreparedStatement statement = null;
        ResultSet rs = null;

        try {
            statement = Connection.conn.prepareStatement(sql);
            statement.setString(1, email);
            statement.setString(2, senha);
            rs = statement.executeQuery();

            if (rs.next()) {
                return new Admin(
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("senha"),
                        rs.getInt("id")// Supondo que seu construtor aceite ID

                );
            }
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        return null; // Usuário não encontrado ou erro
    }


    public List<Book> getAllBooks(){
        List<Book> books = new ArrayList<>();

        String sql = "select id, title, author,price, edition, n_pages, `language`, category, quantity from library.book";

        PreparedStatement statement = null;

        try{
                statement = Connection.getConnection().prepareStatement(sql);
                ResultSet rs = statement.executeQuery();
                while (rs.next()){
                        int id = rs.getInt("id");
                        String title = rs.getString("title");
                        String author = rs.getString("author");
                        String edition = rs.getString("edition");
                        int n_pages = rs.getInt("n_pages");
                        String language = rs.getString("language");



                        Book book = new Book(id,title,author,n_pages,edition,language);
                        book.setCategory(rs.getString("category"));
                        book.setQuantity(rs.getInt("quantity"));
                        book.setPrice(rs.getDouble("price"));
                        books.add(book);
                }
        } catch (SQLException e) {
            e.printStackTrace();

        }
        return  books;
    }

    public void deleteBookByID(int id) {
        String sql = "DELETE FROM book WHERE id = ?";

        try (PreparedStatement statement = Connection.getConnection().prepareStatement(sql)) {
            statement.setInt(1, id);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Livro com ID " + id + " foi deletado com sucesso!");
            } else {
                System.out.println("Nenhum livro encontrado com o ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao deletar livro: " + e.getMessage());
        }
    }

    public void updateBookQuantity(int id, int novaQuantidade) {
        String sql = "UPDATE book SET quantity = ? WHERE id = ?";

        try (PreparedStatement statement = Connection.getConnection().prepareStatement(sql)) {
            statement.setInt(1, novaQuantidade);
            statement.setInt(2, id);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Quantidade atualizada com sucesso para o livro ID " + id + ".");
            } else {
                System.out.println("Nenhum livro encontrado com o ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar quantidade: " + e.getMessage());
        }
    }

    public void AddBook(Book book) {
        String sql = "INSERT INTO book (title, author, price, edition, n_pages, `language`, category, quantity, `fulltext`) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = Connection.getConnection().prepareStatement(sql)) {
            statement.setString(1, book.getTitle());
            statement.setString(2, book.getAuthor());
            statement.setDouble(3, book.getPrice());
            statement.setString(4, book.getEdition());
            statement.setInt(5, book.getNumberOfPages());
            statement.setString(6, book.getLanguage());
            statement.setString(7, book.getCategory());
            statement.setInt(8, book.getQuantity());
            statement.setString(9, book.getFullText());

            statement.executeUpdate();
            System.out.println("Livro adicionado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao adicionar livro: " + e.getMessage());
        }
    }

    public static Book getBookByID(int id){
        String sql = "SELECT * FROM book WHERE id = ?";
        PreparedStatement statement = null;
        try {
            statement = Connection.getConnection().prepareStatement(sql);
            statement.setInt(1,id);
            ResultSet rs = statement.executeQuery();

            if (rs.next()){
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setCategory(rs.getString("category"));
                book.setEdition(rs.getString("edition"));
                book.setNumberOfPages(rs.getInt("n_pages"));
                book.setQuantity(rs.getInt("quantity"));
                book.setPrice(rs.getDouble("price"));
                book.setFullText(rs.getString("fulltext"));
                return book;

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }



    public void  upDateBook(Book book){
        String sql = "UPDATE book SET quantity = ? WHERE id = ?";
        PreparedStatement statement = null;
        try {
            statement = Connection.conn.prepareStatement(sql);
            statement.setInt(2,book.getId());
            statement.setInt(1,book.getQuantity());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public User getUserInfo(String email, String senha) {
        String sql = "SELECT id, senha, nome, email, credito FROM usuario WHERE email = ? AND senha = ?";
        PreparedStatement statement = null;
        ResultSet rs = null;

        try {
            statement = Connection.conn.prepareStatement(sql);
            statement.setString(1, email);
            statement.setString(2, senha);
            rs = statement.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("senha"),
                        rs.getInt("id"), // Supondo que seu construtor aceite ID
                        rs.getDouble("credito")
                );
            }
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        return null; // Usuário não encontrado ou erro
    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT id, nome, email, senha, contacto, credito FROM usuario";

        try (PreparedStatement statement = Connection.getConnection().prepareStatement(sql)) {
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                User user = new User();
                user.setIdUser(rs.getInt("id"));
                user.setName(rs.getString("nome"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("senha"));
                user.setContact(rs.getInt("contacto"));
                user.setCredit(rs.getDouble("credito"));
                users.add(user);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar usuários: " + e.getMessage());
        }

        return users;
    }

    public void banirUsuario(int idUser) {
        String sql = "UPDATE usuario SET banido = TRUE WHERE id = ?";

        try (PreparedStatement statement = Connection.getConnection().prepareStatement(sql)) {
            statement.setInt(1, idUser);
            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Usuário com ID " + idUser + " foi banido com sucesso.");
            } else {
                System.out.println("Usuário com ID " + idUser + " não encontrado.");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao banir usuário: " + e.getMessage());
        }
    }

    public User getUserByID(int id){
        String sql = "SELECT * FROM usuario WHERE id = ?";
        PreparedStatement statement = null;
        try {
            statement = Connection.getConnection().prepareStatement(sql);
            statement.setInt(1,id);
            ResultSet rs = statement.executeQuery();

            if (rs.next()){
                User user = new User();
                user.setName(rs.getString("nome"));
                user.setEmail(rs.getString("email"));
                user.setIdUser(rs.getInt("id"));
                user.setPassword(rs.getString("senha"));
                user.setCredit(rs.getDouble("credito"));
                return user;

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void upDateUser(int id, String email,String senha){
        String sql = "update usuario set email = ? , senha = ? where id = ?";

        PreparedStatement statement = null;

        try {
            statement = Connection.conn.prepareStatement(sql);
            statement.setString(1,email);
            statement.setString(2,senha);
            statement.setInt(3,id);

            statement.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }


    }

    public void upDateUserCredit(int id, double newCredit){
        String sql = "update usuario set credito = ? where id = ?";
        PreparedStatement statement = null;

        try {
            statement = Connection.conn.prepareStatement(sql);
            statement.setInt(2,id);
            statement.setDouble(1,newCredit);
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("error "+e.getMessage());
        }
    }
    public void SetRequest(int idUser,int idBook ){
        String sql = "insert into booksRequested (idUser, idBook) values(?,?)";

        try {
            PreparedStatement statement = Connection.conn.prepareStatement(sql);
            statement.setInt(1,idUser);
            statement.setInt(2,idBook);
            statement.execute();
            statement.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    public List<Book> getBookRequested(int idUser){
        List<Book> books = new ArrayList<>();
        String sql2 = "select idBook, dateOfRequest from booksRequested where idUser = ?";

        try {
            PreparedStatement statement = Connection.conn.prepareStatement(sql2);
            statement.setInt(1,idUser);
            ResultSet rs = statement.executeQuery();


            while (rs.next()){
                Book book = getBookByID(rs.getInt("idBook"));
                if (book != null) {
                    book.setDataRequisicao(rs.getTimestamp("dateOfRequest"));
                }
                books.add(book);
                
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        
        return books;
    }

}
