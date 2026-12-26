package com.infy.controller;

import com.infy.DTO.walletDTO.AccountRequestDTO;
import com.infy.DTO.walletDTO.AccountResponseDTO;
import com.infy.service.wallet.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/wallet")
public class GlobalWalletController {
    AccountService accountService;

    @Autowired
    public GlobalWalletController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/transfer/{amount}")
    public ResponseEntity<AccountResponseDTO> transferFunds(@RequestBody AccountRequestDTO accountRequestDTO, @PathVariable Double amount){
        AccountResponseDTO accountResponseDTO = new AccountResponseDTO();
        accountResponseDTO = accountService.walletTransfer(accountRequestDTO, amount);
        return  new ResponseEntity<>(accountResponseDTO,HttpStatus.OK);
    }
}
