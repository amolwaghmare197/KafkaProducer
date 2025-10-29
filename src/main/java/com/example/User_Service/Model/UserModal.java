package com.example.User_Service.Model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.util.List;


public class UserModal {

    private Long id;
    private String username;
    private String password; // Store hashed password (BCrypt)
    private String email;
    private boolean enabled;

    private List<BookModel> Books;

    private List<RatingModal> ratings;

    public UserModal() {
    }



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public UserModal(Long id, String username, String password, String email, boolean enabled, List<BookModel> books, List<RatingModal> ratings) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.enabled = enabled;
        Books = books;
        this.ratings = ratings;
    }

    public List<BookModel> getBooks() {
        return Books;
    }

    public void setBooks(List<BookModel> books) {
        Books = books;
    }

    public List<RatingModal> getRatings() {
        return ratings;
    }

    public void setRatings(List<RatingModal> ratings) {
        this.ratings = ratings;
    }

    @Override
    public String toString() {
        return "UserModal{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                ", enabled=" + enabled +
                ", Books=" + Books +
                ", ratings=" + ratings +
                '}';
    }
}
