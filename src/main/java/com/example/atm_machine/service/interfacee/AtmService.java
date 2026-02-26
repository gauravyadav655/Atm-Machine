package com.example.atm_machine.service.interfacee;

import com.example.atm_machine.entity.TransactionEntity;
import com.example.atm_machine.entity.UserEntity;

import java.util.List;

public interface AtmService {

    UserEntity login(String cardNumber, String pin);
    double checkBalance(Integer userId);
    void withdraw(Integer userId, double amount);
    void deposit(Integer userId, double amount);
   List<TransactionEntity> getMiniStatement(Long userId);
   void updateBalance(Integer userId, double amount);
}
