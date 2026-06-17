import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Bank sınıfı testleri")
class BankTest {

    private Bank bank;

    @BeforeEach
    void setUp() {
        Account.totalAccountsCreated = 0;
        Account.totalTransactionCount = 0;
        bank = new Bank();
    }

    @Test
    @DisplayName("addAccount: tek hesabı ekler ve findByNumber ile bulunur")
    void addAccount_singleAccount_canBeFound() {
        Account a = new Account("TR777", "Test", "0000", 500);
        bank.addAccount(a);
        Account found = bank.findByNumber("TR777");
        assertNotNull(found);
        assertEquals("TR777", found.getAccountNumber());
    }

    @Test
    @DisplayName("addAccount: birden fazla hesap eklenir, hepsi bulunabilir")
    void addAccount_multipleAccounts_allFindable() {
        bank.addAccount(new Account("A1", "Ali", "1111", 100));
        bank.addAccount(new Account("A2", "Ayşe", "2222", 200));
        bank.addAccount(new Account("A3", "Ahmet", "3333", 300));
        assertNotNull(bank.findByNumber("A1"));
        assertNotNull(bank.findByNumber("A2"));
        assertNotNull(bank.findByNumber("A3"));
    }

    @Test
    @DisplayName("findByNumber: var olmayan hesap için null döner")
    void findByNumber_nonExisting_returnsNull() {
        bank.addAccount(new Account("A1", "Ali", "1111", 100));
        assertNull(bank.findByNumber("XYZ"));
    }

    @Test
    @DisplayName("findByNumber: boş bankada null döner")
    void findByNumber_emptyBank_returnsNull() {
        assertNull(bank.findByNumber("A1"));
    }

    @Test
    @DisplayName("addAccount: null hesap reddedilir (banka değişmez)")
    void addAccount_null_isRejected() {
        bank.addAccount(null);
        assertNull(bank.findByNumber("anything"));
    }

    @Test
    @DisplayName("Dolu banka: 101. hesabı eklemez, ilk 100 hesap erişilebilir")
    void addAccount_whenFull_doesNotAdd() {
        for (int i = 0; i < 100; i++) {
            bank.addAccount(new Account("A" + i, "Owner" + i, "0000", 0));
        }
        // İlk hesap hâlâ erişilebilir
        assertNotNull(bank.findByNumber("A0"));
        assertNotNull(bank.findByNumber("A99"));
        // 101. hesap eklenmez
        bank.addAccount(new Account("OVER", "X", "1111", 0));
        assertNull(bank.findByNumber("OVER"));
    }

    @Test
    @DisplayName("Bank hesaplar üzerinde işlem yapabilir (deposit/withdraw end-to-end)")
    void endToEnd_depositAndWithdraw() {
        bank.addAccount(new Account("TR100", "Test", "1234", 1000));
        Account a = bank.findByNumber("TR100");

        a.deposit(500);
        assertEquals(1500, a.getBalance("1234"));

        a.withdraw(300, "1234");
        assertEquals(1200, a.getBalance("1234"));
    }
}
