package de.banking.repository;

import de.banking.entity.Account;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Simuliert eine Datenbank mit einem HashMap-basierten Speicher.
 * Verwaltet alle Konten im Arbeitsspeicher.
 */
public class AccountRepository {
    private final Map<Long, Account> konten = new HashMap<>();
    private Long naechsteId = 1L;

    /**
     * Speichert ein Konto und weist eine ID zu, falls keine vorhanden ist.
     */
    public Account speichere(Account account) {
        if (account.getId() == null) {
            account.setId(naechsteId++);
        }
        konten.put(account.getId(), account);
        return account;
    }

    /**
     * Sucht ein Konto anhand der ID.
     */
    public Optional<Account> findeNachId(Long id) {
        return Optional.ofNullable(konten.get(id));
    }

    /**
     * Gibt alle gespeicherten Konten zurück.
     */
    public Collection<Account> alleKonten() {
        return konten.values();
    }

    /**
     * Löscht ein Konto anhand der ID.
     */
    public void loescheNachId(Long id) {
        konten.remove(id);
    }
}