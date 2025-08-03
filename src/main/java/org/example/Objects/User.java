package org.example.Objects;
public class User extends Person {
    private int idUser;
    private double credit = 0.0;
    private String password;

    public User(String nome, String email, String senha, int id, double credito) {
        super();
        this.password=senha;
        setCredit(credito);
        this.credit = credito;
        setName(nome);
        setEmail(email);
        this.idUser= id;

    }

    public User() {

    }


    public void setCredit(double credit) {
        this.credit = credit;
    }


    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public int getIdUser() {
        return idUser;
    }

    public User(String nome, String email, String senha, int contacto){
        setName(nome);
        setEmail(email);
        setContact(contacto);
        this.password = senha;
    }

    public User(String email, String password) {
        setEmail(email);
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public double getCredit() {

        return credit;
    }


    private void pay(double value){
        double rest = credit - value;

        if (rest < 0){
            System.out.println("CRÉDITO INSUFICIENTE!");
        }else{
            System.out.println("OPERAÇÃO BEM SUCEDIDA!");
            this.credit = rest;
        }
    }
    public void ler(){

    }

    public void menu() {
        System.out.println("\n--- MENU USUÁRIO COMUM ---");
        System.out.println("1. Explorar Livros");
        System.out.println("2. Requisitar Livro");
        System.out.println("3. Gerenciar Conta");
        System.out.println("4. Ler livro");
        System.out.println("5. Sair");
    }

    public void menuCount(){
        System.out.println("\n--- MENU USUÁRIO COMUM ---");
        System.out.println("\nGerir conta");
        System.out.println("1. Alterar dados de conta");
        System.out.println("2. Meus livros");
        System.out.println("3. Ver hitorico");
        System.out.println("4. Ver dados de conta");
        System.out.println("5. Sair");




    }



}
