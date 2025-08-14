package de.banking.dto;

public class AccountDto {
    private Long id;
    private String kontoinhaber;
    private double kontostand;

    public AccountDto() {}

    public AccountDto(Long id, String kontoinhaber, double kontostand) {
        this.id = id;
        this.kontoinhaber = kontoinhaber;
        this.kontostand = kontostand;
    }

    // Getter und Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getKontoinhaber() { return kontoinhaber; }
    public void setKontoinhaber(String kontoinhaber) { this.kontoinhaber = kontoinhaber; }

    public double getKontostand() { return kontostand; }
    public void setKontostand(double kontostand) { this.kontostand = kontostand; }

    @Override
    public String toString() {
        return "AccountDto{" +
                "id=" + id +
                ", kontoinhaber='" + kontoinhaber + '\'' +
                ", kontostand=" + kontostand +
                '}';
    }
}