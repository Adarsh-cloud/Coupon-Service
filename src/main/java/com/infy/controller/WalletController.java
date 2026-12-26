package com.infy.controller;

import com.infy.DTO.walletDTO.AccountRequestDTO;
import com.infy.DTO.walletDTO.AccountResponseDTO;
import com.infy.exception.walletException.AccountNotFoundException;
import com.infy.exception.walletException.InsufficientBalanceException;
import com.infy.exception.walletException.InvalidATransferAmountException;
import com.infy.exception.walletException.SameSenderReceiverException;
import com.infy.service.wallet.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/wallet")
public class WalletController {

    AccountService accountService;

    @Autowired
    public WalletController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/transfer/{amount}")
    public ResponseEntity<AccountResponseDTO> transferFunds(@RequestBody AccountRequestDTO accountRequestDTO, @PathVariable Double amount){
        AccountResponseDTO accountResponseDTO = new AccountResponseDTO();
        try {
            accountResponseDTO = accountService.walletTransfer(accountRequestDTO, amount);
        }
        catch(AccountNotFoundException ex){
            accountResponseDTO.setStatus("FAILED");
            accountResponseDTO.setMessage(ex.getMessage());
            return new ResponseEntity<>(accountResponseDTO, HttpStatus.NOT_FOUND);
        }
        catch(SameSenderReceiverException | InvalidATransferAmountException | InsufficientBalanceException ex1){
            accountResponseDTO.setStatus("FAILED");
            accountResponseDTO.setMessage(ex1.getMessage());
            return new ResponseEntity<>(accountResponseDTO, HttpStatus.BAD_REQUEST);

        }
        catch (Exception ex4){
            accountResponseDTO.setStatus("Internal processing issue");
            accountResponseDTO.setMessage("Internal server error");
            return new ResponseEntity<>(accountResponseDTO, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return  new ResponseEntity<>(accountResponseDTO,HttpStatus.OK);
    }
}
