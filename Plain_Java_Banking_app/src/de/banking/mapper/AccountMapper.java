package de.banking.mapper;

import de.banking.dto.AccountDto;
import de.banking.entity.Account;

/**
 * Statische Hilfsklasse zum Konvertieren zwischen AccountDto und Account.
 */
public class AccountMapper {

    /**
     * Wandelt ein AccountDto in eine Account-Entität um.
     */
    public static Account mapToAccount(AccountDto accountDto) {
        return new Account(
                accountDto.getId(),
                accountDto.getKontoinhaber(),
                accountDto.getKontostand()
        );
    }

    /**
     * Wandelt eine Account-Entität in ein AccountDto um.
     */
    public static AccountDto mapToAccountDto(Account account) {
        return new AccountDto(
                account.getId(),
                account.getKontoinhaber(),
                account.getKontostand()
        );
    }
}