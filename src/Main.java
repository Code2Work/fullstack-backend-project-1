/**
 * Demo: Account ve Bank sınıflarının nasıl kullanıldığını gösterir.
 *
 * Bu dosya HAZIR verildi — değiştirmene gerek yok. Account.java ve Bank.java'daki
 * TODO'ları tamamladıktan sonra bu programı çalıştır; sınıflarının çalıştığını gör.
 * (Sabit değerlerle çalışır; konsoldan giriş istemez.)
 */
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Birkaç hesap oluştur ve bankaya ekle
        Account ali = new Account("TR001", "Ali Veli", "1234", 1000.0);
        Account ayse = new Account("TR002", "Ayşe Kaya", "5678", 2500.0);
        bank.addAccount(ali);
        bank.addAccount(ayse);

        System.out.println("=== Banka Hesap Yönetim Sistemi (Demo) ===\n");

        System.out.println("Açılan hesaplar:");
        bank.listAll();

        System.out.println("\nTR001'e 500 TL yatırılıyor...");
        ali.deposit(500.0);
        System.out.println("TR001 güncel bakiye: " + ali.getBalance("1234"));

        System.out.println("\nTR002'den 1000 TL çekiliyor...");
        ayse.withdraw(1000.0, "5678");
        System.out.println("TR002 güncel bakiye: " + ayse.getBalance("5678"));

        System.out.println("\nTR002'den yanlış PIN ile çekme denemesi:");
        ayse.withdraw(100.0, "0000");

        System.out.println("\nNumarayla hesap arama (TR001): " + bank.findByNumber("TR001"));

        System.out.println("\n=== İstatistikler ===");
        System.out.println("Toplam açılan hesap : " + Account.totalAccountsCreated);
        System.out.println("Toplam işlem sayısı : " + Account.totalTransactionCount);
    }
}
