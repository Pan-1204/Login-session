package com.example.lab8.Entity;

import lombok.Data;
import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
@Data
public class Account {

    @Id
    @Column(name = "username")
    private String username;

    private String password;
    private String role;
}

