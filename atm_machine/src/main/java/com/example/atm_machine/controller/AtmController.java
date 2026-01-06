package com.example.atm_machine.controller;


import com.example.atm_machine.dto.ApiResponseDto;
import com.example.atm_machine.dto.DepositRequestDto;
import com.example.atm_machine.dto.LoginRequestDto;
import com.example.atm_machine.dto.WithdrawRequestDto;
import com.example.atm_machine.entity.UserEntity;
import com.example.atm_machine.service.interfacee.AtmService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/atm")
@RequiredArgsConstructor
public class AtmController {

    private final AtmService atmService;


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto dto) {
        UserEntity user = atmService.login(dto.getCardNumber(), dto.getPin());
        return ResponseEntity.ok(new ApiResponseDto("Login Successful", user.getId()));
    }


    @GetMapping("/balance/{userId}")
    public ResponseEntity<?> balance(@PathVariable Integer userId) {
        double balance = atmService.checkBalance(userId);
        return ResponseEntity.ok(new ApiResponseDto("Balance fetched", balance));
    }


    @PostMapping("/withdraw/{userId}")
    public ResponseEntity<?> withdraw(@PathVariable Integer userId,
                                                   @RequestBody WithdrawRequestDto dto) {
        atmService.withdraw(userId, dto.getAmount());
        return ResponseEntity.ok(new ApiResponseDto("Withdrawal successful", null));
    }


    @GetMapping("/mini-statement/{userId}")
    public ResponseEntity<?> miniStatement(@PathVariable Long userId) {
        return ResponseEntity.ok(
                new ApiResponseDto("Last 5 transactions",
                        atmService.getMiniStatement(userId))
        );
    }

    @PostMapping("/deposit/{userId}")
    public ResponseEntity<?> deposit(
            @PathVariable Integer userId,
            @RequestBody DepositRequestDto dto) {

        atmService.deposit(userId, dto.getAmount());

        return ResponseEntity.ok(
                new ApiResponseDto("Amount deposited successfully", null)
        );
    }

}

