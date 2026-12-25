package com.infy.DTO.walletDTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AccountDetail{
    Integer accountNumber;
    String accountName;
    Double balance;
}
