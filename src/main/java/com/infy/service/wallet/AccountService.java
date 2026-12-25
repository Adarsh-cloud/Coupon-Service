package com.infy.service.wallet;

import com.infy.DTO.walletDTO.AccountRequestDTO;
import com.infy.DTO.walletDTO.AccountResponseDTO;

public interface AccountService {
    AccountResponseDTO walletTransfer(AccountRequestDTO accountRequestDTO,Double transferAmount);
}
