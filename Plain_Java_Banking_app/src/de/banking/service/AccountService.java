package de.banking.service;

import de.banking.dto.AccountDto;

import java.util.List;

/**
 * Definiert die Geschäftslogik für Bankkontenoperationen.
 */
public interface AccountService {
    AccountDto kontoErstellen(AccountDto accountDto);
    AccountDto kontoNachIdHolen(Long id);
    AccountDto einzahlen(Long id, double betrag);
    AccountDto abheben(Long id, double betrag);
    List<AccountDto> alleKontenHolen();
    void kontoLoeschen(Long id);
}