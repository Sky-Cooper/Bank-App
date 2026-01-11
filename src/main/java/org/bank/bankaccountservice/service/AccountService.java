package org.bank.bankaccountservice.service;

import org.bank.bankaccountservice.dto.BankRequestDto;
import org.bank.bankaccountservice.dto.BankResponseDto;

public interface AccountService {
    public BankResponseDto addAccount(BankRequestDto bankRequestDto);

    BankResponseDto updateAccount(String id, BankRequestDto bankRequestDto);
}
