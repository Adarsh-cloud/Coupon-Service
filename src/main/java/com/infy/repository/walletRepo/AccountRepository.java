package com.infy.repository.walletRepo;

import com.infy.DTO.walletDTO.AccountDetail;

public interface AccountRepository {
    AccountDetail getAccountDetail(Integer accountNumber);
}
