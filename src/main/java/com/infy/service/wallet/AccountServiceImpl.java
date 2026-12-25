package com.infy.service.wallet;

import com.infy.DTO.walletDTO.AccountDetail;
import com.infy.DTO.walletDTO.AccountRequestDTO;
import com.infy.DTO.walletDTO.AccountResponseDTO;
import com.infy.exception.walletException.AccountNotFoundException;
import com.infy.exception.walletException.InsufficientBalanceException;
import com.infy.exception.walletException.InvalidATransferAmountException;
import com.infy.exception.walletException.SameSenderReceiverException;
import com.infy.repository.walletRepo.AccountRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AccountServiceImpl implements AccountService {
    private AccountRepository accountRepository;

    @Autowired
    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountResponseDTO walletTransfer(AccountRequestDTO accountRequestDTO,Double transferAmount) {

        AccountResponseDTO accountResponseDTO = new AccountResponseDTO();
        AccountDetail senderAccount = accountRequestDTO.getSenderAccount();
        AccountDetail receiverAccount = accountRequestDTO.getReceiverAccount();
        if(senderAccount==null||receiverAccount==null){
            log.error("Sender and receiver accounts are null");
            if(senderAccount==null) {
                throw new AccountNotFoundException("Sender account is null");
            }
            else{
                throw new AccountNotFoundException("Receiver account is null");
            }

        }
        senderAccount=accountRepository.getAccountDetail(senderAccount.getAccountNumber());
        receiverAccount=accountRepository.getAccountDetail(receiverAccount.getAccountNumber());
        accountResponseDTO.setSenderAccount(senderAccount);
        accountResponseDTO.setReceiverAccount(receiverAccount);


        if(senderAccount.getAccountNumber().equals(receiverAccount.getAccountNumber())){

            throw new SameSenderReceiverException("Sender and receiver are same");
        }

        if(transferAmount==null||transferAmount<=0){
            throw new InvalidATransferAmountException("transfer amount is Invalid");
        }

        if(senderAccount.getBalance()-transferAmount<=0){
            throw new InsufficientBalanceException("sender account balance is insufficient");
        }

        senderAccount.setBalance(senderAccount.getBalance()-transferAmount);
        receiverAccount.setBalance(receiverAccount.getBalance()+transferAmount);
        accountResponseDTO.setSenderAccount(senderAccount);
        accountResponseDTO.setReceiverAccount(receiverAccount);
        accountResponseDTO.setStatus("Complete");
        accountResponseDTO.setMessage("Transfer completed successfully");

        return accountResponseDTO;
    }
}
