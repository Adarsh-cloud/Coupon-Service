package com.infy.DTO.walletDTO;

import lombok.Data;

@Data
public class AccountRequestDTO {
    private AccountDetail senderAccount;
    private AccountDetail receiverAccount;
}
