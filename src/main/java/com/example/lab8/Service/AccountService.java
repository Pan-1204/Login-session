package com.example.lab8.Service;


import com.example.lab8.Entity.Account;
import com.example.lab8.Repo.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Autowired
    AccountRepository repo;

    public Account login(String username, String password) {
        return repo.findById(username)
                .filter(acc -> acc.getPassword().equals(password))
                .orElse(null);
    }
}
