package org.example.Objects;

import java.security.Timestamp;

public class Book {


    private String title;
    private String author;
    private String publisher;
    private int yearOfPublication;
    private String edition;
    private String ISBN;
    private int numberOfPages;
    private String language;
    private String category;
    private String fullText;
    private String halfText;
    private int id;
    int quantity;
    Double price = 0.0;
    private java.sql.Timestamp dataRequisicao;

    public java.sql.Timestamp getDataRequisicao() {
        return dataRequisicao;
    }

    public void setDataRequisicao(java.sql.Timestamp dateOfRequest) {
        this.dataRequisicao = dateOfRequest;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getPrice(){
        return this.price;
    }

    public Book(int id, String title, String author, int nPages, String edition, String language) {
        setAuthor(author);
        setEdition(edition);
        setLanguage(language);
        setTitle(title);
        setNumberOfPages(nPages);
        setId(id);
    }
    public Book(){

    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setId(int id) {
        this.id=id;
    }
    public int getId(){
        return this.id;
    }

    //haltText


    public void setHalfText(String halfText) {
        this.halfText = halfText;
    }

    public String getHalfText() {
        return halfText;
    }

    //fullText


    public void setFullText(String fullText) {
        this.fullText = fullText;
    }

    public String getFullText() {
        return fullText;
    }

    // title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser vazio.");
        }
        this.title = title.trim();
    }

    // author
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Autor não pode ser vazio.");
        }
        this.author = author.trim();
    }

    // publisher
    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        if (publisher == null || publisher.trim().isEmpty()) {
            throw new IllegalArgumentException("Editora não pode ser vazia.");
        }
        this.publisher = publisher.trim();
    }

    // yearOfPublication
    public int getYearOfPublication() {
        return yearOfPublication;
    }

    public void setYearOfPublication(int yearOfPublication) {
        int currentYear = java.time.Year.now().getValue();
        if (yearOfPublication < 1000 || yearOfPublication > currentYear) {
            throw new IllegalArgumentException("Ano de publicação inválido.");
        }
        this.yearOfPublication = yearOfPublication;
    }

    // edition
    public String getEdition() {
        return edition;
    }

    public void setEdition(String edition) {
        if (edition == null || edition.trim().isEmpty()) {
            throw new IllegalArgumentException("Edição não pode ser vazia.");
        }
        this.edition = edition.trim();
    }

    // ISBN
    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        if (ISBN == null || !ISBN.matches("\\d{10}|\\d{13}")) {
            throw new IllegalArgumentException("ISBN deve conter 10 ou 13 dígitos numéricos.");
        }
        this.ISBN = ISBN;
    }

    // numberOfPages
    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        if (numberOfPages <= 0) {
            throw new IllegalArgumentException("Número de páginas deve ser maior que zero.");
        }
        this.numberOfPages = numberOfPages;
    }

    // language
    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        if (language == null || language.trim().isEmpty()) {
            throw new IllegalArgumentException("Idioma não pode ser vazio.");
        }
        this.language = language.trim();
    }

    // category
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Categoria não pode ser vazia.");
        }
        this.category = category.trim();
    }
    public String displayBookInfo() {
        return " Livro: " + title + "\n" +
                "Autor: " + author + "\n" +
                "Editora: " + publisher + "\n" +
                "Ano: " + yearOfPublication + "\n" +
                "Edição: " + edition + "\n" +
                "ISBN: " + ISBN + "\n" +
                "Páginas: " + numberOfPages + "\n" +
                "Idioma: " + language + "\n" +
                "Categoria: " + category + "\n";
    }



}

