package de.banking;


import de.banking.dto.AccountDto;
import de.banking.repository.AccountRepository;
import de.banking.service.AccountService;
import de.banking.service.impl.AccountServiceImpl;

/**
 * Hauptklasse der Anwendung.
 * Demonstriert die Nutzung der Banking-Funktionen.
 */
public class BankingApp {
    public static void main(String[] args) {
        // Abhängigkeiten manuell erstellen
        AccountRepository repository = new AccountRepository();
        AccountService service = new AccountServiceImpl(repository);

        // 1. Konto erstellen
        AccountDto neuesKonto = new AccountDto(null, "Anna Schmidt", 1000.0);
        AccountDto erstelltesKonto = service.kontoErstellen(neuesKonto);
        System.out.println("✅ Konto erstellt: " + erstelltesKonto);

        // 2. Konto abrufen
        AccountDto abgerufenesKonto = service.kontoNachIdHolen(1L);
        System.out.println("🔍 Konto gefunden: " + abgerufenesKonto);

        // 3. Einzahlen
        AccountDto nachEinzahlung = service.einzahlen(1L, 500.0);
        System.out.println("💰 Nach Einzahlung: " + nachEinzahlung);

        // 4. Abheben
        AccountDto nachAuszahlung = service.abheben(1L, 200.0);
        System.out.println("💸 Nach Auszahlung: " + nachAuszahlung);

        // 5. Alle Konten anzeigen
        System.out.println("📋 Alle Konten:");
        service.alleKontenHolen().forEach(System.out::println);

        // 6. Konto löschen
        service.kontoLoeschen(1L);
        System.out.println("🗑️ Konto mit ID 1 wurde gelöscht.");

        // 7. Versuch, gelöschtes Konto abzurufen
        try {
            service.kontoNachIdHolen(1L);
        } catch (RuntimeException e) {
            System.out.println("❌ Fehler: " + e.getMessage());
        }
    }
}