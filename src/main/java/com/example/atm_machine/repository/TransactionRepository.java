package com.example.atm_machine.repository;


import com.example.atm_machine.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

        // Fetch last transactions for mini statement
        List<TransactionEntity> findTop5ByUserIdOrderByDateDesc(Long userId);
    }

