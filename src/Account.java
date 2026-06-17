/**
 * Bir banka hesabını temsil eden sınıf.
 * Encapsulation ilkesine göre tüm alanlar private olmalıdır.
 */
public class Account {

    // -------------------------------------------------------------------------
    // STATIC (sınıf düzeyinde) alanlar
    // -------------------------------------------------------------------------

    /** Şimdiye kadar oluşturulan toplam hesap sayısı. */
    public static int totalAccountsCreated = 0;

    /** Tüm hesaplarda gerçekleştirilen toplam işlem (deposit + withdraw) sayısı. */
    public static int totalTransactionCount = 0;

    /** Hesap bakiyesinin düşebileceği minimum değer. */
    public static final double MIN_BALANCE = 0;

    // -------------------------------------------------------------------------
    // Instance alanlar — TÜMÜ private olmalı (encapsulation)
    // -------------------------------------------------------------------------

    private String accountNumber;
    private String ownerName;
    private double balance;
    private String pin;

    // -------------------------------------------------------------------------
    // Constructor
    // -------------------------------------------------------------------------

    /**
     * Yeni bir hesap oluşturur.
     *
     * @param accountNumber Hesap numarası (boş olamaz)
     * @param ownerName     Hesap sahibinin adı (boş olamaz)
     * @param pin           4 haneli PIN (boş olamaz)
     * @param initialBalance Başlangıç bakiyesi (0 veya pozitif olmalı)
     */
    public Account(String accountNumber, String ownerName, String pin, double initialBalance) {
        // TODO 1: Parametreleri doğrula (guard clause — exception kullanma, henüz öğrenilmedi).
        //   - accountNumber null veya boş ise System.err'e hata yaz ve return et.
        //   - ownerName null veya boş ise System.err'e hata yaz ve return et.
        //   - pin null veya boş ise System.err'e hata yaz ve return et.
        //   - initialBalance < MIN_BALANCE ise System.err'e hata yaz ve return et.

        // TODO 2: Parametreleri ilgili instance alanlara ata.

        // TODO 3: totalAccountsCreated değerini 1 artır.
    }

    // -------------------------------------------------------------------------
    // Public metodlar
    // -------------------------------------------------------------------------

    /**
     * Hesaba para yatırır.
     *
     * @param amount Yatırılacak miktar (pozitif olmalı)
     */
    public void deposit(double amount) {
        // TODO 4: amount <= 0 ise System.err'e hata yaz ve metoddan çık.
        // TODO 5: balance'ı amount kadar artır.
        // TODO 6: totalTransactionCount değerini 1 artır.
        // TODO 7: İşlem başarılı mesajını System.out'a yaz (örn: "200.0 TL yatırıldı.").
    }

    /**
     * Hesaptan para çeker. İşlem öncesinde PIN doğrulaması yapılır.
     *
     * @param amount      Çekilecek miktar (pozitif olmalı)
     * @param enteredPin  Kullanıcının girdiği PIN
     * @return İşlem başarılıysa true, başarısızsa false
     */
    public boolean withdraw(double amount, String enteredPin) {
        // TODO 8: PIN doğrulaması yap. Yanlışsa System.err'e yaz ve false döndür.
        //   Dikkat: String karşılaştırmasında == değil .equals() kullan!
        // TODO 9: amount <= 0 ise System.err'e yaz ve false döndür.
        // TODO 10: (balance - amount) < MIN_BALANCE ise "Yetersiz bakiye" yaz ve false döndür.
        // TODO 11: balance'ı amount kadar azalt.
        // TODO 12: totalTransactionCount değerini 1 artır.
        // TODO 13: İşlem başarılı mesajını yaz ve true döndür.
        return false; // TODO: bu satırı kaldır, gerçek return yaz
    }

    /**
     * Hesap bakiyesini döndürür. PIN doğrulaması yapılır.
     *
     * @param enteredPin Kullanıcının girdiği PIN
     * @return Bakiye, PIN yanlışsa -1
     */
    public double getBalance(String enteredPin) {
        // TODO 14: PIN doğrulaması yap. Yanlışsa System.err'e yaz ve -1 döndür.
        // TODO 15: Doğruysa balance değerini döndür.
        return -1; // TODO: bu satırı güncelle
    }

    /**
     * PIN'i değiştirir.
     *
     * @param oldPin Mevcut PIN
     * @param newPin Yeni PIN (boş olamaz)
     * @return Değişiklik başarılıysa true, başarısızsa false
     */
    public boolean changePin(String oldPin, String newPin) {
        // TODO 16: oldPin mevcut pin ile eşleşmiyorsa System.err'e yaz ve false döndür.
        // TODO 17: newPin null veya boş ise System.err'e yaz ve false döndür.
        // TODO 18: pin alanını newPin ile güncelle.
        // TODO 19: Başarı mesajı yaz ve true döndür.
        return false; // TODO: bu satırı güncelle
    }

    /**
     * Hesap numarasını döndürür.
     * Bank.findByNumber() bu metodu kullanır.
     *
     * @return Hesap numarası
     */
    public String getAccountNumber() {
        // TODO 20: accountNumber'ı döndür.
        return null; // TODO: bu satırı güncelle
    }

    /**
     * Hesabın okunabilir string temsilini döndürür.
     * Örn: "Hesap[TR001 | Ali Veli | 1500.0 TL]"
     * Güvenlik: PIN bu metotta GÖRÜNTÜLENMEMELİDİR.
     */
    @Override
    public String toString() {
        // TODO 21: accountNumber, ownerName ve balance'ı içeren, PIN içermeyen bir
        //          String oluştur ve döndür.
        return ""; // TODO: bu satırı güncelle
    }
}
