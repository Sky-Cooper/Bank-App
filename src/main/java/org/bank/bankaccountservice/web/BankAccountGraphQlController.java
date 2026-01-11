package org.bank.bankaccountservice.web;

import lombok.RequiredArgsConstructor;
import org.bank.bankaccountservice.dto.BankRequestDto;
import org.bank.bankaccountservice.dto.BankResponseDto;
import org.bank.bankaccountservice.entities.BankAccount;
import org.bank.bankaccountservice.entities.Customer;
import org.bank.bankaccountservice.repositories.BankAccountRepository;

import org.bank.bankaccountservice.repositories.CustomerRepository;
import org.bank.bankaccountservice.service.AccountService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;


@Controller
@RequiredArgsConstructor
public class BankAccountGraphQlController {
    private final BankAccountRepository bankAccountRepository;
  private final AccountService accountService;
  private final CustomerRepository customerRepository;

    @QueryMapping
    public List<BankAccount> accountsList() {
        return bankAccountRepository.findAll();
    }
    @QueryMapping
    public BankAccount findById(@Argument("id") String id) {
        return bankAccountRepository.findById(id).orElseThrow(()->new RuntimeException("BankAccount"));
    }

    @MutationMapping
    public BankResponseDto addAccount(@Argument BankRequestDto bankAccount) {
        return accountService.addAccount(bankAccount);
    }

    @MutationMapping
    public BankResponseDto updateAccount(@Argument String id, @Argument BankRequestDto bankAccount) {
        return accountService.updateAccount(id,bankAccount);
    }

    @MutationMapping
    public Boolean deleteAccount(@Argument String id) {
        bankAccountRepository.deleteById(id);
        return true;
    }

    @QueryMapping
    public List<Customer> customers() {
        return customerRepository.findAll();
    }

}
record BankAccountDto(double balance, String type,String currency) {

}
