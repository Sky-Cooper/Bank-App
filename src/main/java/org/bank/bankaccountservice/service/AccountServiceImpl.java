package org.bank.bankaccountservice.service;

import lombok.RequiredArgsConstructor;
import org.bank.bankaccountservice.dto.BankRequestDto;
import org.bank.bankaccountservice.dto.BankResponseDto;
import org.bank.bankaccountservice.entities.BankAccount;
import org.bank.bankaccountservice.mappers.AccountMapper;
import org.bank.bankaccountservice.repositories.BankAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
     private final   BankAccountRepository bankAccountRepository;
     private final AccountMapper accountMapper;
    @Override
    public BankResponseDto addAccount(BankRequestDto bankRequestDto) {
        BankAccount bankAccount = accountMapper.fromBankRequest(bankRequestDto);
        BankAccount savedBankAccount = bankAccountRepository.save(bankAccount);

        return accountMapper.fromBankAccount(savedBankAccount);
    }

    @Override
    public BankResponseDto updateAccount(String id, BankRequestDto bankRequestDto) {
        BankAccount bankAccount = accountMapper.fromBankRequest(bankRequestDto);
        BankAccount savedBankAccount = bankAccountRepository.save(bankAccount);

        return accountMapper.fromBankAccount(savedBankAccount);
    }
}
