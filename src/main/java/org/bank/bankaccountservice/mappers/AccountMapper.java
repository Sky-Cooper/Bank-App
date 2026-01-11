package org.bank.bankaccountservice.mappers;

import org.bank.bankaccountservice.dto.BankRequestDto;
import org.bank.bankaccountservice.dto.BankResponseDto;
import org.bank.bankaccountservice.entities.BankAccount;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {
    public BankResponseDto fromBankAccount(BankAccount bankAccount) {
        BankResponseDto bankResponseDto = new BankResponseDto();
        BeanUtils.copyProperties(bankAccount, bankResponseDto);
        return bankResponseDto;
    }

    public BankAccount fromBankRequest(BankRequestDto bankAccountRequest){
        BankAccount bankAccount = new BankAccount();
        BeanUtils.copyProperties(bankAccountRequest, bankAccount);
        return bankAccount;
    }
}
