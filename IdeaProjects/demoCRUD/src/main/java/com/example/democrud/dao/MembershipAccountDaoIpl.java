package com.example.democrud.dao;

import org.springframework.stereotype.Repository;

@Repository
public class AccountDaoIpl implements AccountDao {
    @Override
    public void addAccount() {
        System.out.println(getClass() + ": DOING MY DB WORK: ADDING AN ACCOUNT");
    }

}
