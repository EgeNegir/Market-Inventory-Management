package Market;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DosyaIslemleri {

    private static final String HAREKET_DOSYASI = "market_hareketleri.txt"; // Loglar
    private static final String VERI_TABANI = "market_db.txt"; // Kayıtlı Veriler (CSV)

    // 1. HAREKET GÜNLÜĞÜ (Aynı kalıyor)
    public static void gunlugeYaz(String mesaj) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(HAREKET_DOSYASI, true))) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            writer.write("[" + dtf.format(LocalDateTime.now()) + "] " + mesaj);
            writer.newLine();
        } catch (IOException e) { System.out.println("Log hatası: " + e.getMessage()); }
    }

    // 2. VERİLERİ KAYDETME (Program kapanırken çalışacak)
   
    public static void verileriKaydet(BagliSinif liste) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(VERI_TABANI))) {
            Urun tmp = liste.bas;
            while (tmp != null) {
                // Format: Barkod,Ad,Kategori,Fiyat,Miktar,SKT
                writer.write(tmp.barkod + "," + tmp.ad + "," + tmp.kategori + "," +
                             tmp.fiyat + "," + tmp.miktar + "," + tmp.skt);
                writer.newLine();
                tmp = tmp.ileri;
            }
            System.out.println(">> Veritabanı güncellendi (" + VERI_TABANI + ")");
        } catch (IOException e) { System.out.println("Kaydetme hatası: " + e.getMessage()); }
    }

    // 3. VERİLERİ YÜKLEME (Program açılırken çalışacak)
    // Dosyayı okur ve listeyi/ağacı tekrar doldurur.
    public static boolean verileriYukle(BagliSinif liste, UrunAgaci agac) {
        File dosya = new File(VERI_TABANI);
        if (!dosya.exists()) return false; // Dosya yoksa yükleme yapma

        try (BufferedReader reader = new BufferedReader(new FileReader(dosya))) {
            String satir;
            boolean veriVar = false;
            while ((satir = reader.readLine()) != null) {
                String[] parca = satir.split(","); // Virgüllerden ayır
                if (parca.length == 6) {
                    Urun yeni = new Urun(parca[0], parca[1], parca[2],
                                         Double.parseDouble(parca[3]),
                                         Integer.parseInt(parca[4]),
                                         Integer.parseInt(parca[5]));
                   
                    liste.sonaEkle(yeni); // Listeye geri yükle
                    agac.ekle(yeni);      // Ağaca geri yükle
                    veriVar = true;
                }
            }
            if (veriVar) System.out.println(">> Eski veriler başarıyla yüklendi.");
            return veriVar;
        } catch (Exception e) {
            System.out.println("Yükleme hatası: " + e.getMessage());
            return false;
        }
    }
}