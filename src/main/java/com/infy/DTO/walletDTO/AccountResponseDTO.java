package com.infy.DTO.walletDTO;

import lombok.Data;

@Data
public class AccountResponseDTO {
    private AccountDetail senderAccount;
    private AccountDetail receiverAccount;
    String message;
    String status;
}
