# Banka Hesap Yönetimi (v1)

## Amaç

Bu projede Java ile konsol tabanlı bir banka hesap yönetim sistemi inşa edeceksin. Üç sınıf yazarak **encapsulation**, **static alanlar**, **array yönetimi** ve **kullanıcı etkileşimi** konularını pekiştireceksin. Tahmini süre: **4–6 saat**.

---

## Öğrenme Hedefleri

- `private` alanları getter/metod aracılığıyla kontrollü biçimde açmak (encapsulation)
- `static` alan ve sabitleri (`static final`) doğru kullanmak
- String karşılaştırmasında `.equals()` ile `==` arasındaki farkı kavramak
- Sabit boyutlu dizi (`Array`) ile koleksiyon yönetimi yapmak
- `Scanner` ile konsol I/O yazmak
- Constructor'da basit doğrulama (guard clause) uygulamak

---

## Başlamadan Önce

- **Java 17 veya üzeri** kurulu olmalı. Kontrol: `java -version`
- IDE olarak IntelliJ IDEA (Community Edition ücretsiz) veya VS Code + Java Extension Pack kullan.
- Projeyi açmak için sadece `src/` klasörünü IDE'de bir Java projesi olarak aç — Maven/Gradle gerekmez.
- Derleme ve çalıştırma (terminal'den):
  ```
  cd starter/src
  javac *.java
  java Main
  ```

---

## Adım Adım Görevler

### 1. Account Sınıfını Tamamla (`src/Account.java`)

`Account.java` dosyasını aç. Her `// TODO` yorumunu sırayla çöz.

1. **Constructor doğrulaması** (TODO 1–3): `accountNumber`, `ownerName` ve `pin` boş olamaz; `initialBalance` sıfırdan küçük olamaz. Hatalı durumda `System.err.println(...)` ile mesaj yaz ve `return` ile çık. Doğru girişlerde alanları ata ve `totalAccountsCreated`'ı artır.

2. **`deposit` metodu** (TODO 4–7): Negatif/sıfır miktarı reddet. Geçerliyse `balance`'ı artır, `totalTransactionCount`'u artır, başarı mesajı yaz.

3. **`withdraw` metodu** (TODO 8–13): Önce PIN kontrol et, sonra miktarı doğrula, sonra `MIN_BALANCE` sınırını kontrol et. Her başarısızlıkta `false` döndür. Başarılıysa bakiyeyi düşür, sayacı artır, `true` döndür.

4. **`getBalance` metodu** (TODO 14–15): Yanlış PIN'de `-1` döndür; doğruysa `balance` döndür.

5. **`changePin` metodu** (TODO 16–19): Eski PIN eşleşmeli, yeni PIN boş olmamalı. Başarılıysa `pin` alanını güncelle, `true` döndür.

6. **`getAccountNumber` getter** (TODO 20): `accountNumber` döndür.

7. **`toString` override** (TODO 21): `accountNumber`, `ownerName` ve `balance` içeren okunabilir bir satır döndür. **PIN kesinlikle gösterilmemelidir.**

**Best Practice İpuçları:**

- String karşılaştırmasında her zaman `.equals()` kullan — `==` referans karşılaştırır, içerik değil!
- `@Override` annotation'ını `toString()` üzerinde bırak — IDE, yanlış bir imza yazdığında seni uyarır.
- `MIN_BALANCE` sabitini magic number olarak `0` yazmak yerine `Account.MIN_BALANCE` ile kullan; ileride değeri değiştirmek kolaylaşır.
- Her metod tek bir iş yapsın: doğrulama ayrı, iş mantığı ayrı düşün.

---

### 2. Bank Sınıfını Tamamla (`src/Bank.java`)

1. **`addAccount`** (TODO 1–4): `account` null'sa veya dizi doluysa reddet. Geçerliyse `accounts[size] = account` ata, `size`'ı artır, mesaj yaz.

2. **`findByNumber`** (TODO 5–6): `0`'dan `size`'a kadar döngü kur. Her hesabın `getAccountNumber()` sonucunu `.equals()` ile karşılaştır. Eşleşirse döndür; bulamazsan `null` döndür.

3. **`listAll`** (TODO 7–8): `size == 0` ise bilgi mesajı yaz. Değilse döngüyle her hesabı `System.out.println` ile yazdır (`toString()` otomatik çağrılır).

**Best Practice İpuçları:**

- `findByNumber` içinde `accountNumber` parametresi `null` gelebilir — `.equals()` çağırmadan önce bunu da kontrol edebilirsin.
- Dizinin gerçek kapasitesi (`accounts.length`) ile içindeki eleman sayısı (`size`) farklı kavramlardır; karıştırma.

---

### 3. Main Menüsünü Yaz (`src/Main.java`)

`Main.java` iskelet halinde: `Bank` nesnesi, `Scanner`, iki demo hesap ve `while(true)` döngüsü hazır. Menü seçeneklerini implement et (TODO 1–7):

1. **Seçim 1 — Hesap Listele**: `bank.listAll()` çağır.
2. **Seçim 2 — Para Yatır**: Hesap numarasını ve miktarı oku, `findByNumber` ile hesabı bul, `deposit` çağır.
3. **Seçim 3 — Para Çek**: Hesap numarasını, miktarı ve PIN'i oku, `withdraw` çağır.
4. **Seçim 4 — Bakiye Sorgula**: Hesap numarasını ve PIN'i oku, `getBalance` çağır. `-1` dönerse "Hatalı PIN" yaz.
5. **Seçim 5 — PIN Değiştir**: Eski ve yeni PIN'i oku, `changePin` çağır.
6. **Seçim 6 — Yeni Hesap**: Tüm bilgileri oku, `Account` nesnesi oluştur, `bank.addAccount` ile ekle.
7. **Geçersiz seçim**: Kullanıcıya bilgi ver.

**Best Practice İpuçları:**

- `scanner.nextInt()` sonrasında `scanner.nextLine()` ile satır sonunu temizle; aksi hâlde bir sonraki String okuması boş gelir.
- `bank.findByNumber(...)` `null` döndürebilir; her kullanımda null kontrol yap.
- `scanner.close()` çağrısını döngüden sonra, programın en sonuna koy.

---

## Örnek Çalışma

```
=== Banka Hesap Yönetim Sistemi ===

--- Menü ---
1. Hesap Listele
2. Para Yatır
3. Para Çek
4. Bakiye Sorgula
5. PIN Değiştir
6. Yeni Hesap Oluştur
0. Çıkış
Seçiminiz: 1

Hesap[TR001 | Ali Veli | 1000.0 TL]
Hesap[TR002 | Ayşe Kaya | 2500.0 TL]

--- Menü ---
...
Seçiminiz: 2
Hesap numarası: TR001
Miktar: 500
500.0 TL yatırıldı.

--- Menü ---
...
Seçiminiz: 3
Hesap numarası: TR001
Miktar: 200
PIN: 9999
Hatalı PIN.

--- Menü ---
...
Seçiminiz: 0
Çıkılıyor...

=== Oturum İstatistikleri ===
Toplam oluşturulan hesap sayısı : 2
Toplam işlem sayısı             : 1
```

---

## Test Senaryoları (Kendini test et)

1. TR001 hesabına 500 TL yatır → bakiyenin 1500 TL olduğunu doğrula.
2. TR002 hesabından yanlış PIN ile 100 TL çekmeye çalış → işlemin reddedildiğini gör.
3. TR002 hesabından doğru PIN ile bakiyeden fazla para çekmeye çalış → "Yetersiz bakiye" mesajını gör.
4. Yeni bir hesap oluştur (TR003), ardından `bank.listAll()` ile listelendiğini doğrula.
5. Programı kapat → `totalAccountsCreated` ve `totalTransactionCount` değerlerinin doğru göründüğünü kontrol et.

---

## Bonus (Opsiyonel)

- **Para transferi**: İki hesap numarası alan `transfer(String fromNumber, String toNumber, double amount, String pin)` metodunu `Bank` sınıfına ekle.
- **İşlem geçmişi**: `Account` içinde son 10 işlemi tutan sabit boyutlu bir `String[]` tut ve her deposit/withdraw'da buraya yaz.
- **PIN uzunluk doğrulaması**: `changePin` metodunda yeni PIN tam 4 karakter olmazsa reddet.

---

## Kapsam Dışı (Bunları yapma)

- Inheritance / abstract class — H14'te öğreneceksin.
- Collections / ArrayList — H15'te öğreneceksin.
- Exception handling / try-catch — H17'de Spring Error Handling ile öğreneceksin.
- Database / dosya yazma — H18'de öğreneceksin.

---

## Testleri Çalıştırma (Kendini doğrula!)

Projede **24 JUnit testi** var (Account: 17, Bank: 7). Testler `tests/` klasöründe.

### Mac / Linux
```bash
chmod +x run-tests.sh
./run-tests.sh
```
İlk çalıştırmada JUnit JAR'ı (~6 MB) `lib/` klasörüne indirilir, sonraki çalıştırmalarda atlanır.

### Windows (PowerShell)
```powershell
.\run-tests.ps1
```

### IDE içinden (önerilen)
- **IntelliJ IDEA:** `tests/AccountTest.java` dosyasını aç → sınıf adının solundaki ▶ butonuna bas. (IntelliJ ilk açılışta JUnit'i tanır ve yapılandırmayı önerir.)
- **VS Code:** "Extension Pack for Java" + "Java Test Runner" kur → testler için Run/Debug butonları görünür.

**Başlangıçta tüm testler KIRMIZI** olacak (TODO'lar boş). Sırayla TODO'ları tamamladıkça yeşile dönecekler. Hedef: **24/24 yeşil**.

---

## ✅ Skorun Nasıl Kaydolur (Panelde Tik)

Bu projede **"Tamamladım" butonu yok** — skorun otomatik kaydedilir:

1. **Öğrenci numaranı yaz:** `student_id.txt` dosyasını aç, içindeki `123456`'yı sil, **Kaizu'daki kendi öğrenci numaranı** yaz, kaydet.
2. **Testleri çalıştır:** `./run-tests.sh` (Windows: `.\run-tests.ps1`).
3. Test çalıştırıcı, kaç testi geçtiğini hesaplar ve skorunu **otomatik Kaizu'ya gönderir**. Çıktının sonunda şunu görürsün:
   ```
   ✅ Skorun (100/100) Kaizu'ya kaydedildi. Panelde tik birazdan görünür.
   ```
4. Tüm testler geçtiğinde (100/100) panelde **yeşil tik** gelir.

> **Önemli:** Skor, testleri **`run-tests.sh` ile** çalıştırınca gönderilir. IDE içinde tek tek test çalıştırmak geliştirme içindir, tik göndermez — tik için `run-tests.sh`'i bir kez çalıştır.
>
> Testler senin bilgisayarında çalışır; skorun gerçek test sonucundan gelir.

---

## Çözüm

Takılırsan **proje sayfasındaki "Çözümü Göster" butonuna** bas. Çözüm proje verildikten **3 gün sonra** otomatik açılır. Ama önce **en az 1 saat kendin uğraş** — `tests/` klasöründeki testleri ipucu olarak kullan, hata mesajları çözüme yönlendiriyor.

Tam çalışan implementasyonu görmek istersen (çözüm açıldığında): `Code2Work/fs-bank-account-solution` reposunda her dosya için açıklamalı tam kod var.
