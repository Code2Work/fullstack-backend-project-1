/**
 * Banka sınıfı: Birden fazla hesabı bir dizi (array) içinde yönetir.
 * Maksimum 100 hesap tutabilir.
 */
public class Bank {

    // Hesapları tutan dizi. Sabit boyutlu — ArrayList henüz öğrenilmedi.
    private Account[] accounts = new Account[100];

    // Dizide kaç hesap olduğunu tutan sayaç.
    private int size = 0;

    // -------------------------------------------------------------------------
    // Public metodlar
    // -------------------------------------------------------------------------

    /**
     * Bankaya yeni bir hesap ekler.
     *
     * @param account Eklenecek hesap (null olmamalı)
     */
    public void addAccount(Account account) {
        // TODO 1: account null ise System.err'e hata yaz ve metoddan çık.
        // TODO 2: size >= accounts.length ise "Dizi dolu" yaz ve metoddan çık.
        // TODO 3: accounts[size] = account ata ve size'ı 1 artır.
        // TODO 4: "Hesap eklendi: " + account bilgisini System.out'a yaz.
    }

    /**
     * Hesap numarasına göre hesabı bulur ve döndürür.
     *
     * @param accountNumber Aranacak hesap numarası
     * @return Bulunan hesap nesnesi; bulunamazsa null
     */
    public Account findByNumber(String accountNumber) {
        // TODO 5: accounts dizisini 0'dan size'a kadar döngüyle gez.
        //   - Her hesabın getAccountNumber() metodunu kullan.
        //   - accountNumber ile karşılaştırırken .equals() kullan (== değil!).
        //   - Eşleşen hesabı döndür.
        // TODO 6: Döngü bittiğinde hesap bulunamadıysa null döndür.
        return null; // TODO: bu satırı güncelle
    }

    /**
     * Bankadaki tüm hesapları konsola listeler.
     * Hiç hesap yoksa bilgi mesajı yazar.
     */
    public void listAll() {
        // TODO 7: size == 0 ise "Kayıtlı hesap yok." yaz ve metoddan çık.
        // TODO 8: 0'dan size'a kadar döngüyle her hesabı System.out.println ile yazdır.
        //   (Account.toString() otomatik çağrılır.)
    }
}
