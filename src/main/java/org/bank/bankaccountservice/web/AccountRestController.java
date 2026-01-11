package org.bank.bankaccountservice.web;

import lombok.RequiredArgsConstructor;
import org.bank.bankaccountservice.dto.BankRequestDto;
import org.bank.bankaccountservice.dto.BankResponseDto;
import org.bank.bankaccountservice.entities.BankAccount;
import org.bank.bankaccountservice.repositories.BankAccountRepository;
import org.bank.bankaccountservice.service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AccountRestController {
    public final BankAccountRepository bankAccountRepository;
    public final AccountService accountService;

    @GetMapping("/bankAccounts")
    public List<BankAccount> bankAccounts(){
        return bankAccountRepository.findAll();
    }
    @GetMapping("/bankAccounts/{id}")
    public BankAccount bankAccounts(@PathVariable String id){
        return bankAccountRepository.findById(id)
                .orElseThrow(()->new RuntimeException(String.format("Bank account with id %s not found", id)));
    }
    @PostMapping("/bankAccounts")
    public BankResponseDto saveAccount (@RequestBody BankRequestDto bankAccountDto) {
        return accountService.addAccount(bankAccountDto);
    }
    @PutMapping("/bankAccounts/{id}")
    public BankAccount update (@PathVariable String id, @RequestBody BankAccount bankAccount) {
        BankAccount account = bankAccountRepository.findById(id).orElseThrow();
        if (bankAccount.getBalance()!=null) account.setBalance (bankAccount.getBalance()); // On met if pour ne pas écraser les valeurs qui ne sont pas modifier
        if (bankAccount.getCreatedAt()!=null) account.setCreatedAt(new Date());
        if (bankAccount.getType()!=null) account.setType(bankAccount.getType());
        if (bankAccount.getCurrency()!=null) account.setCurrency (bankAccount.getCurrency());
        return bankAccountRepository.save(account);
    }
    @DeleteMapping("/bankAccounts/{id}")
    public void deleteAccount(@PathVariable String id) {
        bankAccountRepository.deleteById(id);
    }

}
