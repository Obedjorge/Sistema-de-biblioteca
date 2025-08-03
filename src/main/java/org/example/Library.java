package org.example;

import org.example.Objects.Admin;
import org.example.Objects.Book;
import org.example.Objects.User;
import org.example.bd.Connection;
import org.example.bd.DAO;

import javax.swing.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Library {

        public static void menuInicial() {
            System.out.println("\n--- MENU INICIAL ---");
            System.out.println("1. Entrar (Login)");
            System.out.println("2. Criar Conta");
            System.out.println("3. Sair");
        }

        public static void mostrarMenuLoginCadastro() {
            try {
                System.out.println("Escolha uma opção:");
                String opcao = new Scanner(System.in).nextLine();


                switch(opcao) {

                    case "1":
                        login();
                        break;
                    case "2":
                        cadastro();
                        break;
                    case "3":
                        System.out.println("Saindo...");
                        break;
                    case "admin" :
                    case "ADIMIN":
                        adiminLogin();
                        break;
                    default:
                        System.out.println("Opção inválida!");
                        menuInicial();
                        mostrarMenuLoginCadastro();

                }


            }catch (Exception e){
                System.out.println("digito invalido");
                menuInicial();
                mostrarMenuLoginCadastro();

            }


        }

      public static void adiminLogin(){
          System.out.println("\n--- LOGIN Admin ---");
          System.out.print("Digite seu e-mail: ");
          String email = new Scanner(System.in).nextLine().trim();
          System.out.print("Digite sua senha: ");
          String senha = new Scanner(System.in).nextLine().trim();
          // Aqui, você pode verificar se o login é válido

          Admin admin = new Admin(email,senha);

          try {
              DAO dao = new DAO();
              ResultSet rs =dao.logInAdimin(admin);


              if (rs.next()) {
                  System.out.println("Login realizado com sucesso!");
                  JOptionPane.showMessageDialog(null, "Login realizado com sucesso!");


                  String resp = null;
                  while (!Objects.equals(resp, "5")) {
                      admin.menu();
                      resp = new Scanner(System.in).nextLine();
                      switch (resp) {
                          case "1":
                              List<Book> books = dao.getAllBooks();

                              if (books.isEmpty()) {
                                  JOptionPane.showMessageDialog(null, "no books");

                              } else {
                                  for (Book book : dao.getAllBooks()) {
                                      System.out.println("id: " + book.getId() + "" +
                                              "| Titulo : " + book.getTitle() + "" +
                                              "| Catagoria : " + book.getCategory() + "" +
                                              "| Edição : " + book.getEdition() + " " +
                                              "| Numero de  páginas : " + book.getNumberOfPages() + "Pg" +
                                              "|Preço : " + book.getPrice() +
                                              " | Estado: " + (book.getQuantity() > 0 ? "disponível" : "indisponível"));
                                  }

                              }

                              System.out.println("done");
                              break;
                          case "2":

                              String resp2 = null;
                              while (!Objects.equals(resp2, "3")) {

                                  admin.menuCount();
                                  resp2 = new Scanner(System.in).nextLine().trim();

                                  switch (resp2) {
                                      case "1":
                                          System.out.println("\n--- MENU USUÁRIO COMUM ---");
                                          System.out.println("\nGerir conta\n");

                                          System.out.println("Digite seu id: ");
                                          int id1 = new Scanner(System.in).nextInt();

                                          System.out.println("Digite sua nova senha:");
                                          String newPassword = new Scanner(System.in).nextLine().trim();
                                          admin.setPassword(newPassword);

                                          System.out.println("Digite seu novo email:");
                                          String newEmail = new Scanner(System.in).nextLine().trim();
                                          dao.upDateAdimin(id1, newEmail, newPassword);

                                          admin = dao.getAdminByID(id1);


                                          break;
                                      case "2":

                                          Admin admin1 = dao.getAdminInfo(admin.getEmail(), admin.getPassword());

                                          if (admin1 != null) {
                                              System.out.println("\n============ Meus dados ========================\n");
                                              System.out.println("Nome: " + admin1.getName());
                                              System.out.println("Email: " + admin1.getEmail());
                                              System.out.println("Palavra passe: " + admin1.getPassword());
                                              System.out.println("Id: " + admin1.getAdminId());
                                          } else {
                                              System.out.println("\nEmail ou senha incorretos. Tente novamente.");
                                          }


                                          break;
                                      case "3":
                                          System.out.println("saindo");
                                          break;
                                      default:
                                          System.out.println("digito invalido");
                                  }
                              }
                              break;
                          case "3":

                              String resp3 = null;
                              while (!Objects.equals(resp3, "4")) {
                                  admin.bookCManager();
                                  resp3 = new Scanner(System.in).nextLine().trim();

                                  switch (resp3){

                                      case "1":
                                          Scanner scanner = new Scanner(System.in);
                                          Book book = new Book();

                                          System.out.println("Digite o título do livro:");
                                          book.setTitle(scanner.nextLine().trim());

                                          System.out.println("Digite o nome do autor:");
                                          book.setAuthor(scanner.nextLine().trim());

                                          System.out.println("Digite o preço do livro:");
                                          book.setPrice(Double.parseDouble(scanner.nextLine().trim()));

                                          System.out.println("Digite a edição (ex: 1ª, 2ª):");
                                          book.setEdition(scanner.nextLine().trim());

                                          System.out.println("Digite o número de páginas:");
                                          book.setNumberOfPages(Integer.parseInt(scanner.nextLine().trim()));

                                          System.out.println("Digite o idioma (ex: Português):");
                                          book.setLanguage(scanner.nextLine().trim());

                                          System.out.println("Digite a categoria (ex: Romance, Fantasia):");
                                          book.setCategory(scanner.nextLine().trim());

                                          System.out.println("Digite a quantidade em estoque:");
                                          book.setQuantity(Integer.parseInt(scanner.nextLine().trim()));

                                          System.out.println("Digite o conteúdo do campo fulltext (ex: uma página do livro):");
                                          book.setFullText(scanner.nextLine().trim());

                                          // Chama o método para inserir no banco
                                          dao.AddBook(book);
                                          scanner.close();

                                          break;
                                      case "2":
                                          System.out.println("Digite o ID do livro que deseja deletar:");
                                          int id = new Scanner(System.in).nextInt();
                                          dao.deleteBookByID(id);

                                          break;
                                      case "3":


                                          System.out.println("Digite o ID do livro:");
                                          int idBook =  new Scanner(System.in).nextInt();

                                          System.out.println("Digite a nova quantidade:");
                                          int novaQuantidade =  new Scanner(System.in).nextInt();


                                          dao.updateBookQuantity(idBook, novaQuantidade);

                                          break;
                                      case "4":
                                          System.out.println("saindo ....");
                                          break;
                                      default:
                                          System.out.println("digito invalido, tente novamente");

                                  }
                              }


                              break;
                          case "4":
                              String resp4 = null;
                              while (!Objects.equals(resp4, "3")){
                                  admin.bookCManager();
                                  resp4 = new Scanner(System.in).nextLine().trim();

                                  switch (resp4){

                                      case "1":
                                          List<User> usuarios = dao.getAllUsers();

                                          if (usuarios.isEmpty()) {
                                              System.out.println("Nenhum usuário encontrado.");
                                          } else {
                                              System.out.println("===== Lista de Usuários =====");
                                              for (User user : usuarios) {
                                                  System.out.println("ID: " + user.getIdUser());
                                                  System.out.println("Nome: " + user.getName());
                                                  System.out.println("Email: " + user.getEmail());
                                                  System.out.println("Senha: " + user.getPassword());
                                                  System.out.println("Contacto: " + user.getContact());
                                                  System.out.println("Crédito: " + user.getCredit() + " Kzs");
                                                  System.out.println("-----------------------------");
                                              }
                                          }
                                          break;
                                      case "2":
                                          System.out.println("Digite o ID do usuário que deseja banir:");
                                          int id = new Scanner(System.in).nextInt();
                                          dao.banirUsuario(id);

                                          break;
                                      case "3":
                                          System.out.println("saindo ....");

                                          break;
                                      default:
                                          System.out.println("digito invalido, tente novamente");


                                  }


                              }



                              break;
                          case "5":
                              System.out.println("saindo...");
                              break;
                          default:
                              System.out.println("digito invalido, tente novamente");

                      }

                  }


              }else {
                  JOptionPane.showMessageDialog(null,"não exixte");
              }
          } catch (SQLException e) {

              JOptionPane.showMessageDialog(null, e.getMessage());

          }
      }

        public static void login() {
            System.out.println("\n--- LOGIN ---");
            System.out.print("Digite seu e-mail: ");
            String email = new Scanner(System.in).nextLine();
            System.out.print("Digite sua senha: ");
            String senha = new Scanner(System.in).nextLine();
            // Aqui, você pode verificar se o login é válido
            System.out.println("cool");


            User user = new User(email,senha);

            try {
                DAO dao = new DAO();
                ResultSet rs =dao.logInUser(user);

                if (rs.next()){
                    System.out.println("Login realizado com sucesso!");
                    JOptionPane.showMessageDialog(null,"Login realizado com sucesso!");
                    String resp = null;
                while (!Objects.equals(resp, "5")){
                    user.menu();
                    System.out.println("digite sau opção");
                     resp = new Scanner(System.in).nextLine();

                    switch (resp) {
                        case "1":
                            try {
                                List<Book> books = dao.getAllBooks();

                                if (books.isEmpty()) {
                                    JOptionPane.showMessageDialog(null, "no books");

                                } else {
                                    for (Book book : dao.getAllBooks()) {
                                        System.out.println("id: " + book.getId() + "" +
                                                "| Titulo : " + book.getTitle() + "" +
                                                "| Catagoria : " + book.getCategory() + "" +
                                                "| Edição : " + book.getEdition() + " " +
                                                "| Numero de  páginas : " + book.getNumberOfPages() +"Pg"+
                                                "|Preço : "+book.getPrice()+
                                                " | Estado: " + (book.getQuantity() > 0 ? "disponível" : "indisponível"));
                                    }

                                }

                                System.out.println("done");
                            } catch (Exception e) {

                            }

                            break;
                        case "2":
                            user = dao.getUserInfo(user.getEmail(), user.getPassword());
                            System.out.println("Digite o id do livro");
                            int id = new Scanner(System.in).nextInt();
                            Book book = dao.getBookByID(id);
                            if (book == null) {
                                System.out.println("Livro não encontrado");
                            }
                            if (book.getQuantity() > 0) {
                                book.setQuantity(book.getQuantity() - 1);
                                System.out.println("done");
                                dao.upDateUserCredit(user.getIdUser(), user.getCredit() - book.getPrice());
                                dao.upDateBook(book);
                                dao.SetRequest(user.getIdUser(), book.getId());
                            } else {
                                System.out.println("livro indisponivel");
                            }


                            break;
                        case "3":
                            String resp2 = null;
                            while (!Objects.equals(resp2, "5")){
                            user.menuCount();
                            resp2 = new Scanner(System.in).nextLine();

                            switch (resp2){
                                case "1":


                                    System.out.println("\n--- MENU USUÁRIO COMUM ---");
                                    System.out.println("\nGerir conta\n");

                                    System.out.println("Digite seu id: ");
                                    int id1 = new Scanner(System.in).nextInt();

                                    System.out.println("Digite sua nova senha:");
                                    String newPassword = new Scanner(System.in).nextLine().trim();
                                    user.setPassword(newPassword);

                                    System.out.println("Digite seu novo email:");
                                    String newEmail = new Scanner(System.in).nextLine().trim();
                                    dao.upDateUser(id1,newEmail,newPassword);
                                    user = dao.getUserByID(id1);


                                    break;
                                case "2":
                                    user = dao.getUserInfo(user.getEmail(), user.getPassword());
                                    List<Book> books = dao.getBookRequested(user.getIdUser());
                                    System.out.println(user.getIdUser());

                                    if (books.isEmpty()) {
                                        JOptionPane.showMessageDialog(null, "no books");

                                    } else {
                                        for (Book book1 : dao.getBookRequested(user.getIdUser())) {
                                            System.out.println(
                                                    "| ID :"+book1.getId()+
                                                    "| Titulo : " + book1.getTitle() + "" +
                                                    "| Catagoria : " + book1.getCategory() + "" +
                                                    "| Edição : " + book1.getEdition() + " " +
                                                    "| Numero de  páginas : " + book1.getNumberOfPages() +"Pg"+
                                                    "| Data de requesição : "+book1.getDataRequisicao());
                                        }

                                    }

                                    break;
                                case "3":
                                    break;
                                case "4":
                                    System.out.println(user.getEmail()+" "+user.getPassword());

                                    User user1 = dao.getUserInfo(user.getEmail().trim(), user.getPassword().trim());

                                    if (user1 != null) {
                                        System.out.println("\n============ Meus dados ========================\n");
                                        System.out.println("Nome: " + user1.getName());
                                        System.out.println("Email: " + user1.getEmail());
                                        System.out.println("Palavra passe: " + user1.getPassword());
                                        System.out.println("Crédito: " + user1.getCredit() + " Kzs");
                                    } else {
                                        System.out.println("\nEmail ou senha incorretos. Tente novamente.");
                                    }


                                    break;
                                case "5":
                                    System.out.println("done");
                                    break;
                                default:
                                    System.out.println("digito invalido, tente novamente");
                            }

                            }
                            break;
                        case "4":
                            user = dao.getUserInfo(user.getEmail(), user.getPassword());
                            List<Book> books = dao.getBookRequested(user.getIdUser());
                            System.out.println(user.getIdUser());

                            if (books.isEmpty()) {
                                JOptionPane.showMessageDialog(null, "no books");

                            } else {
                                for (Book book1 : dao.getBookRequested(user.getIdUser())) {
                                    System.out.println(
                                            "| ID :"+book1.getId()+
                                                    "| Titulo : " + book1.getTitle() + "" +
                                                    "| Catagoria : " + book1.getCategory() + "" +
                                                    "| Edição : " + book1.getEdition() + " " +
                                                    "| Numero de  páginas : " + book1.getNumberOfPages() +"Pg"+
                                                    "| Data de requesição : "+book1.getDataRequisicao());
                                }

                            }

                            System.out.println("\nDigite o id do livro : ");
                            int idBook = new Scanner(System.in).nextInt();
                            Book book1 = DAO.getBookByID(idBook);

                            if (book1 != null) {
                                System.out.println(book1.getFullText());
                            }
                            System.out.println("digito invalido");


                            break;

                        case "5":
                            System.out.println("Saindo...");
                            break;
                        default:
                            User user1 = user;
                            user1.menu();
                     }
                    }


                }else {
                    JOptionPane.showMessageDialog(null,"não exixte");
                    System.out.println("try again");
                    login();
                }

            } catch (SQLException e) {

                JOptionPane.showMessageDialog(null, e.getMessage());

            }


        }

        public static void cadastro() {

            System.out.println("\n--- CRIAR CONTA ---");
            System.out.print("Digite seu nome: ");
            String nome = new Scanner(System.in).nextLine();
            System.out.print("Digite seu e-mail: ");
            String email = new Scanner(System.in).nextLine();
            System.out.print("Digite sua senha: ");
            String senha = new Scanner(System.in).nextLine();
            System.out.print("Digite seu contacto: ");
            int contact = new Scanner(System.in).nextInt();


            User user = new User(nome,email,senha,contact);
            DAO dao = new DAO();
            dao.registerUser(user);
            

            System.out.println("Conta de usuário criada com sucesso!");
            menuInicial();

        }



}
