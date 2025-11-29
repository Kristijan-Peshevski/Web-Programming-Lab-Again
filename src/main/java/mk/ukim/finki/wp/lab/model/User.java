package mk.ukim.finki.wp.lab.model;

import jakarta.persistence.*;

@Entity
@Table(name = "shop_users") // 'user' is often a reserved keyword in DBs
public class User {
    @Id
    private String username;
    private String password;
    private String name;
    private String surname;

    public User() {}

    public User(String username, String password, String name, String surname) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.surname = surname;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getName() { return name; }
}