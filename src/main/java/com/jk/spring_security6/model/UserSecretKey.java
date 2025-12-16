package com.jk.spring_security6.model;


import jakarta.persistence.*;

@Entity
@Table(name = "secret_key")
public class UserSecretKey {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String username;
    private String key;

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getKey() {
        return key;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setKey(String key) {
        this.key = key;
    }

    @Override
    public String toString() {
        return "UserSecretKey{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", key='" + key + '\'' +
                '}';
    }
}
