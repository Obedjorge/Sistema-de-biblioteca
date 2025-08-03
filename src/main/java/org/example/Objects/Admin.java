package org.example.Objects;

public class Admin extends Person {
    private int idAdmin;
    private String password;

    public Admin(String email, String senha) {
        super();
        setEmail(email);
        setPassword(senha);
    }

    public Admin() {

    }

    public Admin(String nome, String email, String senha, int id) {
        super();
        this.password = senha;
        setName(nome);
        setEmail(email);
        this.idAdmin = id;

    }


    public void addBook(){

    }
    public void removeBook(){

    }

    public void addUser(){

    }
    public void removeUser(){

    }
    public void editUserData(User user){


    }

    public void editBookData(Book book){

    }

    public void menu() {
        System.out.println("\n--- MENU ADMIN ---");
        System.out.println("1. Explorar Livros");
        System.out.println("2. Gerenciar Conta");
        System.out.println("3. Gerenciar Livros");
        System.out.println("4. Gerenciar Usuários");
        System.out.println("5. Sair");
    }

    public void bookCManager() {
        System.out.println("\n--- MENU ADMIN ---");
        System.out.println("1. Ver todos usuarios");
        System.out.println("2. Banir usuario");
        System.out.println("3. Sair");
    }
    public void userManager() {
        System.out.println("\n--- MENU ADMIN ---");
        System.out.println("1. Adicionar livro");
        System.out.println("2. Eliminar livro");
        System.out.println("3. editar livro");
        System.out.println("4. Sair");
    }
    public void menuCount(){
        System.out.println("\n--- MENU USUÁRIO COMUM ---");
        System.out.println("\nGerir conta");
        System.out.println("1. Alterar dados de conta");
        System.out.println("2. Ver dados de conta");
        System.out.println("3. Sair");

    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setIdAdmin(int id) {
        this.idAdmin = id;
    }

    public int getAdminId() {
        return this.idAdmin;
    }
}
