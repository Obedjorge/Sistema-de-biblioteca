package org.example.Objects;

public class Person  {
    private String name;
    private int age;
    private String dateOfBirth;
    private int contact;
    private String email;
    private String homeAddress;


    public void setContact(int contact) {
        if (!String.valueOf(contact).matches("\\d{9}") && contact < 900000000){
            System.out.println("CONTACTO INVALIDO");
        }
        this.contact = contact;
    }

    public int getContact() {
        return contact;
    }

    public void setDateOfBirth(String dateOfBirth) {
        if (dateOfBirth == null || dateOfBirth.trim().isEmpty()) {
            System.out.println("DATA INVALIDA");
            throw new IllegalArgumentException("DATA INVALIDA");
        }
        this.dateOfBirth = dateOfBirth.trim();
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            System.out.println("E-mail INVALIDA");
            throw new IllegalArgumentException("E-mail INVALIDA");
        }
        this.email = email.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setHomeAddress(String homeAddress) {
        if (homeAddress == null || homeAddress.trim().isEmpty()) {
            System.out.println("ENDEREÇO INVALIDA");
            throw new IllegalArgumentException("Endereço INVALIDA");
        }
        this.homeAddress = homeAddress.trim();
    }

    public String getHomeAddress() {
        return homeAddress;
    }

    public void setName(String name) {

        this.name = name;
    }

    public void setAge(int age) {
        if (age <= 0 ) {
            System.out.println("IDADE INVALIDA");
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }
}
