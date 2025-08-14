// src/test/banking/service/AccountServiceTest.java
package test;

import de.banking.dto.AccountDto;
import de.banking.repository.AccountRepository;
import de.banking.service.impl.AccountServiceImpl;



import java.util.List;



public class AccountServiceTest {

    private AccountServiceImpl accountService;
    private AccountRepository accountRepository;

    @BeforeEach
    void setUp() {
        accountRepository = new AccountRepository();
        accountService = new AccountServiceImpl(accountRepository);
    }

    @Test
    void testKontoErstellen() {
        // Given
        AccountDto dto = new AccountDto(null, "Anna Meyer", 500.0);

        // When
        AccountDto erstelltesKonto = accountService.kontoErstellen(dto);

        // Then
        assertNotNull(erstelltesKonto.getId());
        assertEquals("Anna Meyer", erstelltesKonto.getKontoinhaber());
        assertEquals(500.0, erstelltesKonto.getKontostand());
    }

    @Test
    void testKontoNachIdHolen() {
        // Given
        AccountDto dto = new AccountDto(null, "Max Schulz", 300.0);
        AccountDto erstelltes = accountService.kontoErstellen(dto);

        // When
        AccountDto abgerufen = accountService.kontoHolen(erstelltes.getId());

        // Then
        assertEquals(erstelltes.getId(), abgerufen.getId());
        assertEquals("Max Schulz", abgerufen.getKontoinhaber());
        assertEquals(300.0, abgerufen.getKontostand());
    }

    @Test
    void testEinzahlen() {
        // Given
        AccountDto dto = new AccountDto(null, "Lena Becker", 200.0);
        AccountDto erstelltes = accountService.kontoErstellen(dto);

        // When
        AccountDto nachEinzahlung = accountService.einzahlen(erstelltes.getId(), 100.0);

        // Then
        assertEquals(300.0, nachEinzahlung.getKontostand());
    }

    @Test
    void testAbheben() {
        // Given
        AccountDto dto = new AccountDto(null, "Tom Wagner", 400.0);
        AccountDto erstelltes = accountService.kontoErstellen(dto);

        // When
        AccountDto nachAuszahlung = accountService.abheben(erstelltes.getId(), 150.0);

        // Then
        assertEquals(250.0, nachAuszahlung.getKontostand());
    }

    @Test
    void testAbhebenMitUnzureichendemKontostand() {
        // Given
        AccountDto dto = new AccountDto(null, "Sarah Klein", 100.0);
        AccountDto erstelltes = accountService.kontoErstellen(dto);

        // Then
        assertThrows(RuntimeException.class, () -> {
            accountService.abheben(erstelltes.getId(), 150.0);
        }, "Unzureichender Kontostand sollte Exception auslösen");
    }

    @Test
    void testAlleKonten() {
        // Given
        accountService.kontoErstellen(new AccountDto(null, "User 1", 100.0));
        accountService.kontoErstellen(new AccountDto(null, "User 2", 200.0));

        // When
        List<AccountDto> konten = accountService.alleKonten();

        // Then
        assertEquals(2, konten.size());
    }

    @Test
    void testKontoLoeschen() {
        // Given
        AccountDto dto = new AccountDto(null, "Deleted User", 50.0);
        AccountDto erstelltes = accountService.kontoErstellen(dto);

        // When
        accountService.kontoLoeschen(erstelltes.getId());

        // Then
        assertThrows(RuntimeException.class, () -> {
            accountService.kontoHolen(erstelltes.getId());
        });
    }

    @Test
    void testKontoLoeschenNichtVorhanden() {
        // Then
        assertThrows(RuntimeException.class, () -> {
            accountService.kontoLoeschen(999L);
        }, "Löschen eines nicht vorhandenen Kontos sollte Fehler werfen");
    }
}