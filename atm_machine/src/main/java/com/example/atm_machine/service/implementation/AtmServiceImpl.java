package com.example.atm_machine.service.implementation;


import com.example.atm_machine.entity.TransactionEntity;
import com.example.atm_machine.entity.UserEntity;
import com.example.atm_machine.repository.TransactionRepository;
import com.example.atm_machine.repository.UserRepository;
import com.example.atm_machine.service.interfacee.AtmService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
    @RequiredArgsConstructor
    public class AtmServiceImpl implements AtmService {


        private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;


    @Override
    public List<TransactionEntity> getMiniStatement(Long userId) {
        return transactionRepository
                .findTop5ByUserIdOrderByDateDesc(userId);
    }

    @Override
    public void updateBalance(Integer userId, double amount) {
        if (amount <= 0) {
            throw new RuntimeException("Invalid deposit amount");
        }

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setBalance(user.getBalance() + amount);
        userRepository.save(user);

        TransactionEntity transaction = new TransactionEntity ();
        transaction.setType("DEPOSIT");
        transaction.setAmount(amount);
        transaction.setDate(LocalDateTime.now());
        transaction.setUser((UserEntity) user);

        transactionRepository.save(transaction);
    }

    @Override
    public UserEntity login(String cardNumber, String pin) {
        UserEntity user = userRepository.findByCardNumber(cardNumber)
                .orElseThrow(() -> new RuntimeException("Invalid Card"));


        if (!user.getPin().equals(pin)) {
            throw new RuntimeException("Invalid PIN");
        }
        return user;
    }


    @Override
    public double checkBalance(Integer userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found"))
                .getBalance();
    }


    @Override
    public void withdraw(Integer userId, double amount) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found"));


        if (user.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance");
        }


        user.setBalance(user.getBalance() - amount);
        userRepository.save(user);


        transactionRepository.save(new TransactionEntity(null, "WITHDRAW", amount, LocalDateTime.now(), (UserEntity) user));
    }


    @Override
    public void deposit(Integer userId, double amount) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found"));


        user.setBalance(user.getBalance() + amount);
        userRepository.save(user);

        transactionRepository.save(new TransactionEntity(null, "DEPOSIT", amount, LocalDateTime.now(), (UserEntity) user));
    }
}

