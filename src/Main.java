import java.util.Scanner;

/**
 * Programın giriş noktası.
 * Konsol tabanlı banka menüsünü yönetir.
 */
public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);

        // Demo hesapları — başlangıç verisi (değiştirme)
        bank.addAccount(new Account("TR001", "Ali Veli", "1234", 1000.0));
        bank.addAccount(new Account("TR002", "Ayşe Kaya", "5678", 2500.0));

        System.out.println("=== Banka Hesap Yönetim Sistemi ===");

        while (true) {
            // Menüyü yazdır
            System.out.println("\n--- Menü ---");
            System.out.println("1. Hesap Listele");
            System.out.println("2. Para Yatır");
            System.out.println("3. Para Çek");
            System.out.println("4. Bakiye Sorgula");
            System.out.println("5. PIN Değiştir");
            System.out.println("6. Yeni Hesap Oluştur");
            System.out.println("0. Çıkış");
            System.out.print("Seçiminiz: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // newline temizle

            if (choice == 0) {
                System.out.println("Çıkılıyor...");
                break;
            }

            // TODO 1: choice == 1 ise bank.listAll() çağır.

            // TODO 2: choice == 2 ise:
            //   - "Hesap numarası: " yaz ve hesap numarasını oku.
            //   - bank.findByNumber(...) ile hesabı bul.
            //   - Hesap null ise "Hesap bulunamadı." yaz ve continue et.
            //   - "Miktar: " yaz ve miktarı oku (double).
            //   - account.deposit(miktar) çağır.

            // TODO 3: choice == 3 ise:
            //   - "Hesap numarası: " yaz ve hesap numarasını oku.
            //   - bank.findByNumber(...) ile hesabı bul.
            //   - Hesap null ise "Hesap bulunamadı." yaz ve continue et.
            //   - "Miktar: " yaz ve miktarı oku (double).
            //   - "PIN: " yaz ve PIN'i oku.
            //   - account.withdraw(miktar, pin) çağır.

            // TODO 4: choice == 4 ise:
            //   - "Hesap numarası: " yaz ve hesap numarasını oku.
            //   - bank.findByNumber(...) ile hesabı bul.
            //   - Hesap null ise "Hesap bulunamadı." yaz ve continue et.
            //   - "PIN: " yaz ve PIN'i oku.
            //   - double bakiye = account.getBalance(pin) çağır.
            //   - bakiye == -1 ise "Hatalı PIN." yaz; değilse "Bakiye: X TL" yaz.

            // TODO 5: choice == 5 ise:
            //   - "Hesap numarası: " yaz ve hesap numarasını oku.
            //   - bank.findByNumber(...) ile hesabı bul.
            //   - Hesap null ise "Hesap bulunamadı." yaz ve continue et.
            //   - "Mevcut PIN: " ve "Yeni PIN: " yaz, değerleri oku.
            //   - account.changePin(eskiPin, yeniPin) çağır.

            // TODO 6: choice == 6 ise:
            //   - "Hesap numarası: ", "Ad Soyad: ", "PIN: ", "Başlangıç bakiyesi: " bilgilerini oku.
            //   - new Account(...) oluştur ve bank.addAccount(...) ile ekle.

            // TODO 7: Yukarıdaki seçeneklerin hiçbiri değilse "Geçersiz seçim." yaz.
        }

        // İstatistikleri yazdır
        System.out.println("\n=== Oturum İstatistikleri ===");
        System.out.println("Toplam oluşturulan hesap sayısı : " + Account.totalAccountsCreated);
        System.out.println("Toplam işlem sayısı             : " + Account.totalTransactionCount);

        scanner.close();
    }
}
