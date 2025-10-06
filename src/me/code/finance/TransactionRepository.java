package me.code.finance;

// Lagring, oavsett om det är till fil, till database eller cache, brukar hanteras i "repositories"
public class TransactionRepository {

    public void save() {}
    public void delete() {}
    public void get() {}
    public void update() {}
    public void search() {}

    // Om man vill dela upp ansvar mer, kan man göra det i egna klasser, exempelvis:
    // - SaveTransactionRepository
    // - DeleteTransactionRepository
    // - UpdateTransactionRepository
    // - ReadTransactionRepository
    //
    // Anledningen till att man inte gör det, är på grund av att det blir för många klasser
    // att hantera. Även om det tekniskt sätt är bättre för ansvarsfördelning, är det mycket
    // svårt och jobbigt att hantera på andra ställen
}
