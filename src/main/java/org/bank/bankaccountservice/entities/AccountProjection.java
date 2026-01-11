package org.bank.bankaccountservice.entities;

import org.bank.bankaccountservice.enums.AccountType;
import org.springframework.data.rest.core.config.Projection;

import javax.lang.model.util.Types;
import java.lang.reflect.Type;

@Projection(types = BankAccount.class,name = "P1")
public interface AccountProjection {
    public String getId();
    public AccountType getAccountType();
}
