package com.infy.repository.walletRepo;

import com.infy.DTO.walletDTO.AccountDetail;
import com.infy.exception.walletException.AccountNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
@Slf4j
public class AccountRepositoryImpl implements AccountRepository {
    private static final Map<Integer , AccountDetail> map =
            new HashMap<>(
                    Map.of(2345, new AccountDetail(2345,"Adarsh",1000.0),
                    4567,new AccountDetail(4567,"dhruv",25000.0),
                    8383,new AccountDetail(8383,"Anil",8000.0)));

    @Override
    public AccountDetail getAccountDetail(Integer accountNumber) {
        log.info("Fetching account Details of account with account Number :: {} ",accountNumber);
        if(map.containsKey(accountNumber)){
            return map.get(accountNumber);
        }
        else{
            log.warn("Account with account number {} not found ",accountNumber);
            throw new AccountNotFoundException("Account with account number "+accountNumber+" not found");
        }

    }
}
