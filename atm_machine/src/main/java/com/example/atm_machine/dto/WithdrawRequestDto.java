package com.example.atm_machine.dto;

import lombok.Data;

@Data
    public class WithdrawRequestDto{

        private double amount;


    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
