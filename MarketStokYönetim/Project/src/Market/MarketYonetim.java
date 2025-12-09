package Market;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class MarketYonetim {
   
    BagliSinif anaStokListesi = new BagliSinif();
    UrunAgaci fiyatAgaci = new UrunAgaci();      
    SatisGecmisiStack satisGecmisi = new SatisGecmisiStack();
    SiparisKuyrugu siparisKuyrugu = new SiparisKuyrugu();    
   
    Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        MarketYonetim market = new MarketYonetim();
       
        // ÖNCE ESKİ VERİLERİ YÜKLE
        boolean veriVar = DosyaIslemleri.verileriYukle(market.anaStokListesi, market.fiyatAgaci);
       
        if (!veriVar) {
            System.out.println(">> Sistem boş, varsayılan veriler yükleniyor...");
            market.varsayilanUrunleriYukle();
        }
       
        market.menuCalistir();
    }

    public void menuCalistir() {
        int secim = -1;
        while (secim != 0) {
            System.out.println("\n=========================================");
            System.out.println("   MARKET YÖNETİM PANELİ ");
            System.out.println("=========================================");
            System.out.println("1.  Yeni Ürün Ekle (Son/Baş/Araya)");
            System.out.println("2.  Satış Yap");
            System.out.println("3.  Ürün Sil (Barkod/Baş/Son)");
            System.out.println("4.  Ürün Ara (Barkod/İsim)");
            System.out.println("5.  Stok Durumunu Listele");
            System.out.println("6.  Fiyata Göre Sıralı (Ağaç)");
            System.out.println("7.  SKT Temizliği Yap");
            System.out.println("8.  Raporları Göster (Stack & Queue)");
            System.out.println("9.  Son Satışı İptal Et");
            System.out.println("10. Ürün Güncelle (Fiyat/Stok)");
            System.out.println("0.  Kaydet ve Çıkış");
            System.out.print("Seçiminiz: ");
           
            try {
                secim = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("HATA: Sayı giriniz!");
                scanner.nextLine();
                continue;
            }

            switch (secim) {
                case 1:
                    manuelUrunEklemeEkrani();
                    break;
                case 2:
                    System.out.print("Satılacak Ürün Barkodu: ");
                    String satBarkod = scanner.nextLine();
                    System.out.print("Adet: ");
                    int adet = scanner.nextInt();
                    satisYap(satBarkod, adet);
                    break;
                case 3:
                    silmeMenusu();
                    break;
                case 4:
                    aramaMenusu();
                    break;
                case 5:
                    anaStokListesi.stokGoster();
                    break;
                case 6:
                    fiyatAgaci.fiyataGoreSiraliYazdir();
                    break;
                case 7:
                    System.out.print("Simülasyon Tarihi (Örn: 20251215): ");
                    int tarih = scanner.nextInt();
                    skKontrolVeTemizle(tarih);
                    break;
                case 8:
                    satisGecmisi.gunSonuRaporu();
                    siparisKuyrugu.siparisleriTamamla();
                    break;
                case 9:
                    satisIptalEt();
                    break;
                case 10:
                    urunGuncellemeEkrani();
                    break;
                case 0:
                    System.out.println(">> Çıkış yapılıyor...");
                    DosyaIslemleri.verileriKaydet(anaStokListesi);
                    break;
                default:
                    System.out.println("Geçersiz seçim!");
            }
        }
    }

  
    public void manuelUrunEklemeEkrani() {
        try {
            System.out.println("\n--- YENİ ÜRÜN BİLGİLERİ ---");
            System.out.print("Barkod: "); String barkod = scanner.nextLine();
           
            // 1. KISITLAMA: BARKOD KONTROLÜ
            if (anaStokListesi.urunBul(barkod) != null) {
                System.out.println("HATA: Bu barkod zaten kayıtlı! İşlem iptal edildi.");
                return;
            }
           
            System.out.print("Ad: "); String ad = scanner.nextLine();
            System.out.print("Kategori: "); String kat = scanner.nextLine();
            System.out.print("Fiyat: "); double fiyat = scanner.nextDouble();
            System.out.print("Miktar: "); int miktar = scanner.nextInt();
            System.out.print("SKT (YYYYAAGG): "); int skt = scanner.nextInt();
           
            // 2. KISITLAMA: NEGATİF DEĞER
            if (fiyat < 0 || miktar < 0) {
                System.out.println("HATA: Negatif değer girilemez! İşlem iptal edildi.");
                return;
            }

            // 3. KISITLAMA: TARİH KONTROLÜ (EKLENDİ)
            // Tarih uzunluk kontrolü
            if (String.valueOf(skt).length() != 8) {
                System.out.println("HATA: Tarih formatı yanlış! (Örn: 20251230 olmalı)");
                return;
            }

            LocalDate bugun = LocalDate.now();
            int bugunInt = Integer.parseInt(bugun.format(DateTimeFormatter.ofPattern("yyyyMMdd")));
           
            if (skt < bugunInt) {
                System.out.println("HATA: Tarihi geçmiş ürün eklenemez! (Bugün: " + bugunInt + ")");
                return;
            }

            //EKLEME KISMI
            System.out.println("Yer: [1]Sona [2]Başa [3]Araya");
            int yer = scanner.nextInt();
           
            Urun yeni = new Urun(barkod, ad, kat, fiyat, miktar, skt);
           
            if (yer == 2) {
                anaStokListesi.basaEkle(yeni);
                System.out.println(">> Ürün BAŞA eklendi.");
            }
            else if (yer == 3) {
                System.out.print("Sıra: ");
                int i = scanner.nextInt();
                anaStokListesi.arayaEkle(yeni, i);
                System.out.println(">> Ürün " + i + ". sıraya eklendi.");
            }
            else {
                anaStokListesi.sonaEkle(yeni);
                System.out.println(">> Ürün SONA eklendi.");
            }
           
            fiyatAgaci.ekle(yeni);
            DosyaIslemleri.gunlugeYaz("EKLENDİ: " + ad);
            DosyaIslemleri.verileriKaydet(anaStokListesi);
           
        } catch(Exception e) {
            System.out.println("HATA: Yanlış giriş yaptınız! (Sayı yerine harf vb.)");
            scanner.nextLine();
        }
    }

    public void aramaMenusu() {
        System.out.println("\n--- ARAMA YÖNTEMİ SEÇİNİZ ---");
        System.out.println("1. Barkod İle Ara");
        System.out.println("2. İsim İle Ara");
        System.out.print("Seçim: ");
        int araSecim = scanner.nextInt();
        scanner.nextLine();

        if (araSecim == 1) {
            System.out.print("Aranacak Barkod: ");
            String barkod = scanner.nextLine();
            Urun sonuc = anaStokListesi.urunBul(barkod);
           
            if (sonuc != null) {
                System.out.println("\n>> BULUNDU:");
                System.out.println("   Ad: " + sonuc.ad + " | Fiyat: " + sonuc.fiyat + " | Stok: " + sonuc.miktar + " | Raf: " + sonuc.kategori);
            } else {
                System.out.println(">> SONUÇ: Bu barkoda ait ürün yok.");
            }
        }
        else if (araSecim == 2) {
            System.out.print("Aranacak Ürün Adı: ");
            String ad = scanner.nextLine();
            isimleAramaYap(ad);
        } else {
            System.out.println("Geçersiz seçim.");
        }
    }

    public void silmeMenusu() {
        System.out.println("\n--- SİLME YÖNTEMİ SEÇİNİZ ---");
        System.out.println("1. Barkod İle Sil (Normal)");
        System.out.println("2. Baştan Sil");
        System.out.println("3. Sondan Sil");
        System.out.print("Seçim: ");
        int silSecim = scanner.nextInt();
        scanner.nextLine();

        if (silSecim == 1) {
            System.out.print("Silinecek Barkod: ");
            String silBarkod = scanner.nextLine();
            Urun silinecek = anaStokListesi.urunBul(silBarkod);
            if (silinecek != null) {
                anaStokListesi.barkodIleSil(silBarkod);
                System.out.println(">> SİLİNDİ: " + silinecek.ad);
                DosyaIslemleri.gunlugeYaz("SİLİNDİ (Barkod): " + silinecek.ad);
            } else System.out.println("HATA: Ürün bulunamadı.");
        }
        else if (silSecim == 2) {
            if (anaStokListesi.bas != null) {
                String ad = anaStokListesi.bas.ad;
                anaStokListesi.bastanSil();
                System.out.println(">> BAŞTAKİ SİLİNDİ: " + ad);
                DosyaIslemleri.gunlugeYaz("SİLİNDİ (Baştan): " + ad);
            } else System.out.println("Liste boş.");
        }
        else if (silSecim == 3) {
            if (anaStokListesi.son != null) {
                String ad = anaStokListesi.son.ad;
                anaStokListesi.sondanSil();
                System.out.println(">> SONDAKİ SİLİNDİ: " + ad);
                DosyaIslemleri.gunlugeYaz("SİLİNDİ (Sondan): " + ad);
            } else System.out.println("Liste boş.");
        }
        DosyaIslemleri.verileriKaydet(anaStokListesi);
    }

    public void satisIptalEt() {
        Urun iptalEdilenSatis = satisGecmisi.pop();
        if (iptalEdilenSatis != null) {
            Urun asilUrun = anaStokListesi.urunBul(iptalEdilenSatis.barkod);
            if (asilUrun != null) {
                asilUrun.miktar += iptalEdilenSatis.miktar;
                System.out.println(">> İŞLEM GERİ ALINDI: " + asilUrun.ad + " stoğuna " + iptalEdilenSatis.miktar + " adet eklendi.");
                DosyaIslemleri.gunlugeYaz("İPTAL (UNDO): " + asilUrun.ad + " satışı geri alındı.");
                DosyaIslemleri.verileriKaydet(anaStokListesi);
            } else System.out.println("HATA: Ürün stokta yok.");
        } else System.out.println(">> Geri alınacak işlem yok.");
    }

    public void urunGuncellemeEkrani() {
        System.out.print("Güncellenecek Barkod: ");
        String barkod = scanner.nextLine();
        Urun urun = anaStokListesi.urunBul(barkod);
       
        if (urun == null) { System.out.println("HATA: Ürün bulunamadı!"); return; }
       
        System.out.println("Ürün: " + urun.ad + " | Fiyat: " + urun.fiyat + " | Stok: " + urun.miktar);
        System.out.println("1. Fiyat Güncelle");
        System.out.println("2. Stok Güncelle");
        System.out.print("Seçim: ");
        int secim = scanner.nextInt();
       
        if (secim == 1) {
            System.out.print("Yeni Fiyat: ");
            double yeniFiyat = scanner.nextDouble();
            anaStokListesi.fiyatGuncelle(barkod, yeniFiyat);
            DosyaIslemleri.gunlugeYaz("GÜNCELLEME: " + urun.ad + " fiyatı " + yeniFiyat + " oldu.");
        } else if (secim == 2) {
            System.out.print("Yeni Stok: ");
            int yeniMiktar = scanner.nextInt();
            anaStokListesi.miktarGuncelle(barkod, yeniMiktar);
            DosyaIslemleri.gunlugeYaz("GÜNCELLEME: " + urun.ad + " stoğu " + yeniMiktar + " oldu.");
        }
        DosyaIslemleri.verileriKaydet(anaStokListesi);
    }

    public void varsayilanUrunleriYukle() {
        urunEkle("101", "Süt", "Gıda", 25.0, 50, 20260601);
        urunEkle("102", "Ekmek", "Gıda", 10.0, 100, 20260101);
        urunEkle("107", "Yaş Pasta", "Gıda", 150.0, 5, 20251210);
        urunEkle("104", "Pil", "Teknoloji", 75, 120, 20291210);
        urunEkle("105", "Diş Fırçası", "Temizlik", 150.0, 27, 20260810);
        urunEkle("106", "Sıvı Sabun", "Temizlik", 50, 20, 20261203);
        urunEkle("108", "Sıvı Yağ", "Gıda", 350.0, 5, 20281210);
        urunEkle("109", "Kuru Fasulye", "Gıda", 150.0, 10, 20301210);
    }

    public void urunEkle(String barkod, String ad, String kat, double fiyat, int miktar, int skt) {
        if (anaStokListesi.urunBul(barkod) != null) return;
        Urun yeni = new Urun(barkod, ad, kat, fiyat, miktar, skt);
        anaStokListesi.sonaEkle(yeni);
        fiyatAgaci.ekle(yeni);        
        System.out.println("BAŞARILI: " + ad + " eklendi.");
        DosyaIslemleri.gunlugeYaz("EKLENDİ: " + ad);
        DosyaIslemleri.verileriKaydet(anaStokListesi);
    }

    public void satisYap(String barkod, int adet) {
        Urun bulunan = anaStokListesi.urunBul(barkod);
        if (bulunan != null && bulunan.miktar >= adet) {
            bulunan.miktar -= adet;
            System.out.println("Satış Başarılı: " + bulunan.ad);
            Urun satilanKopya = new Urun(bulunan.barkod, bulunan.ad, bulunan.kategori, bulunan.fiyat, adet, bulunan.skt);
            satisGecmisi.satisEkle(satilanKopya);
            DosyaIslemleri.gunlugeYaz("SATIŞ: " + bulunan.ad + " (" + adet + " adet)");
            if (bulunan.miktar < 5) {
                siparisKuyrugu.siparisOlustur(bulunan);
                DosyaIslemleri.gunlugeYaz("UYARI: " + bulunan.ad + " stoğu azaldı.");
            }
            DosyaIslemleri.verileriKaydet(anaStokListesi);
        } else {
            System.out.println("HATA: Stok yetersiz veya ürün yok!");
        }
    }
   
   
   
    public void skKontrolVeTemizle(int bugunTarih) {
        System.out.println("\n--- SKT Temizliği (" + bugunTarih + ") ---");
        Urun tmp = anaStokListesi.bas;
        boolean silinen = false;
        while(tmp != null) {
            if(tmp.skt < bugunTarih) {
                System.out.println("İMHA EDİLİYOR: " + tmp.ad);
                anaStokListesi.barkodIleSil(tmp.barkod);
                DosyaIslemleri.gunlugeYaz("SİLİNDİ (SKT): " + tmp.ad);
                silinen = true;
            }
            tmp = tmp.ileri;
        }
        if(silinen) DosyaIslemleri.verileriKaydet(anaStokListesi);
        else System.out.println("Tarihi geçmiş ürün bulunamadı.");
    }
   
    public void isimleAramaYap(String urunAdi) {
        System.out.println(">> Aranıyor: '" + urunAdi + "'");
        Urun sonuc = anaStokListesi.adIleUrunBul(urunAdi);
        if (sonuc != null) {
            System.out.println("   BULUNDU -> Barkod: " + sonuc.barkod + " | Ad: " + sonuc.ad + " | Stok: " + sonuc.miktar);
        } else {
            System.out.println("   SONUÇ: Ürün bulunamadı.");
        }
    }
}