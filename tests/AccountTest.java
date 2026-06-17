import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Account sınıfı testleri")
class AccountTest {

    private Account account;

    @BeforeEach
    void setUp() {
        // Her testten önce sayaçları sıfırla — testler birbirinden bağımsız olmalı
        Account.totalAccountsCreated = 0;
        Account.totalTransactionCount = 0;
        account = new Account("TR001", "Ali Veli", "1234", 1000.0);
    }

    @Test
    @DisplayName("Constructor: geçerli parametrelerle totalAccountsCreated 1 olur")
    void constructor_validParams_incrementsCounter() {
        assertEquals(1, Account.totalAccountsCreated);
    }

    @Test
    @DisplayName("Constructor: null accountNumber sayacı artırmaz")
    void constructor_nullAccountNumber_doesNotIncrement() {
        Account.totalAccountsCreated = 0;
        new Account(null, "X", "1234", 100);
        assertEquals(0, Account.totalAccountsCreated);
    }

    @Test
    @DisplayName("Constructor: boş ownerName sayacı artırmaz")
    void constructor_emptyOwnerName_doesNotIncrement() {
        Account.totalAccountsCreated = 0;
        new Account("TR002", "", "1234", 100);
        assertEquals(0, Account.totalAccountsCreated);
    }

    @Test
    @DisplayName("Constructor: negatif bakiye sayacı artırmaz")
    void constructor_negativeBalance_doesNotIncrement() {
        Account.totalAccountsCreated = 0;
        new Account("TR003", "Y", "1234", -50.0);
        assertEquals(0, Account.totalAccountsCreated);
    }

    @Test
    @DisplayName("deposit: pozitif miktar bakiyeyi artırır ve sayacı çalıştırır")
    void deposit_positiveAmount_updatesBalance() {
        account.deposit(500.0);
        assertEquals(1500.0, account.getBalance("1234"));
        assertEquals(1, Account.totalTransactionCount);
    }

    @Test
    @DisplayName("deposit: sıfır veya negatif miktar bakiyeyi değiştirmez")
    void deposit_nonPositiveAmount_isIgnored() {
        account.deposit(0);
        account.deposit(-100);
        assertEquals(1000.0, account.getBalance("1234"));
        assertEquals(0, Account.totalTransactionCount);
    }

    @Test
    @DisplayName("withdraw: doğru PIN ve yeterli bakiye → başarılı")
    void withdraw_correctPinSufficientBalance_succeeds() {
        boolean ok = account.withdraw(300.0, "1234");
        assertTrue(ok);
        assertEquals(700.0, account.getBalance("1234"));
        assertEquals(1, Account.totalTransactionCount);
    }

    @Test
    @DisplayName("withdraw: yanlış PIN → false, bakiye değişmez")
    void withdraw_wrongPin_fails() {
        boolean ok = account.withdraw(300.0, "9999");
        assertFalse(ok);
        assertEquals(1000.0, account.getBalance("1234"));
    }

    @Test
    @DisplayName("withdraw: yetersiz bakiye → false, bakiye değişmez")
    void withdraw_insufficientBalance_fails() {
        boolean ok = account.withdraw(5000.0, "1234");
        assertFalse(ok);
        assertEquals(1000.0, account.getBalance("1234"));
    }

    @Test
    @DisplayName("withdraw: sıfır miktar reddedilir")
    void withdraw_zeroAmount_fails() {
        assertFalse(account.withdraw(0, "1234"));
        assertEquals(1000.0, account.getBalance("1234"));
    }

    @Test
    @DisplayName("getBalance: yanlış PIN ile -1 döner")
    void getBalance_wrongPin_returnsNegativeOne() {
        assertEquals(-1, account.getBalance("0000"));
    }

    @Test
    @DisplayName("changePin: eski PIN doğru ve yeni PIN boş değilse günceller")
    void changePin_validInputs_changesPin() {
        boolean ok = account.changePin("1234", "5678");
        assertTrue(ok);
        assertEquals(1000.0, account.getBalance("5678"));
        assertEquals(-1, account.getBalance("1234"));
    }

    @Test
    @DisplayName("changePin: eski PIN yanlışsa güncellemez")
    void changePin_wrongOldPin_fails() {
        assertFalse(account.changePin("0000", "5678"));
        assertEquals(1000.0, account.getBalance("1234"));
    }

    @Test
    @DisplayName("changePin: yeni PIN boş ise güncellemez")
    void changePin_emptyNewPin_fails() {
        assertFalse(account.changePin("1234", ""));
        assertEquals(1000.0, account.getBalance("1234"));
    }

    @Test
    @DisplayName("getAccountNumber: hesap numarasını döner")
    void getAccountNumber_returnsAccountNumber() {
        assertEquals("TR001", account.getAccountNumber());
    }

    @Test
    @DisplayName("toString: accountNumber, ownerName, balance içerir — PIN içermez")
    void toString_containsKeyInfoExceptPin() {
        String s = account.toString();
        assertNotNull(s);
        assertTrue(s.contains("TR001"), "Hesap no geçmeli");
        assertTrue(s.contains("Ali Veli"), "Sahibi geçmeli");
        assertTrue(s.contains("1000"), "Bakiye geçmeli");
        assertFalse(s.contains("1234"), "PIN gösterilmemeli! Güvenlik.");
    }

    @Test
    @DisplayName("static totalTransactionCount tüm işlemleri sayar")
    void staticCounter_tracksAllTransactions() {
        account.deposit(100);
        account.withdraw(50, "1234");
        account.deposit(200);
        assertEquals(3, Account.totalTransactionCount);
    }
}
