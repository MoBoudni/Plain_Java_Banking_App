package de.banking.service.impl;

import de.banking.dto.AccountDto;
import de.banking.entity.Account;
import de.banking.mapper.AccountMapper;
import de.banking.repository.AccountRepository;
import de.banking.service.AccountService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Konkrete Implementierung der AccountService-Schnittstelle.
 */
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto kontoErstellen(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account gespeichertesKonto = accountRepository.speichere(account);
        return AccountMapper.mapToAccountDto(gespeichertesKonto);
    }

    @Override
    public AccountDto kontoNachIdHolen(Long id) {
        Optional<Account> account = accountRepository.findeNachId(id);
        if (account.isEmpty()) {
            throw new RuntimeException("Konto existiert nicht");
        }
        return AccountMapper.mapToAccountDto(account.get());
    }

    @Override
    public AccountDto einzahlen(Long id, double betrag) {
        Account account = accountRepository.findeNachId(id)
                .orElseThrow(() -> new RuntimeException("Konto existiert nicht"));
        account.setKontostand(account.getKontostand() + betrag);
        Account gespeichertesKonto = accountRepository.speichere(account);
        return AccountMapper.mapToAccountDto(gespeichertesKonto);
    }

    @Override
    public AccountDto abheben(Long id, double betrag) {
        Account account = accountRepository.findeNachId(id)
                .orElseThrow(() -> new RuntimeException("Konto existiert nicht"));
        if (account.getKontostand() < betrag) {
            throw new RuntimeException("Unzureichender Kontostand");
        }
        account.setKontostand(account.getKontostand() - betrag);
        Account gespeichertesKonto = accountRepository.speichere(account);
        return AccountMapper.mapToAccountDto(gespeichertesKonto);
    }

    @Override
    public List<AccountDto> alleKontenHolen() {
        List<AccountDto> accountDtos = new ArrayList<>();
        for (Account account : accountRepository.alleKonten()) {
            accountDtos.add(AccountMapper.mapToAccountDto(account));
        }
        return accountDtos;
    }

    @Override
    public void kontoLoeschen(Long id) {
        if (!accountRepository.findeNachId(id).isPresent()) {
            throw new RuntimeException("Konto existiert nicht");
        }
        accountRepository.loescheNachId(id);
    }
}
