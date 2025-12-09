package Market;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;


public class MarketFX extends Application {

    private MarketYonetim market;
    private Stage primaryStage;
    
    // Tüm düğmeler için ortak genişlik
    private static final double BUTTON_WIDTH = 180; // Genişliği artırarak deneyebilirsiniz

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        market = new MarketYonetim();
        
        System.out.println("<<Sistem başlatılıyor...");
        boolean veriVar = DosyaIslemleri.verileriYukle(market.anaStokListesi, market.fiyatAgaci);
        if (!veriVar) {
            System.out.println("<<Varsayılan veriler yükleniyor...");
            market.varsayilanUrunleriYukle();
        }
        System.out.println("Sistem hazır.");


        primaryStage.setTitle("Market Yönetim Sistemi");

        
        VBox root = new VBox(10); 
        root.setPadding(new Insets(15));
        root.setAlignment(Pos.CENTER); 
        root.setPrefWidth(BUTTON_WIDTH*3); 
        
       
        // Düğmelerin Oluşturulması ve Boyutlandırılması
       

        
        HBox row1 = new HBox(10);
        row1.setAlignment(Pos.CENTER);
        Button btnUrunEkle = new Button("Yeni Ürün Ekle");
        btnUrunEkle.setPrefWidth(BUTTON_WIDTH); // Genişlik ayarı
        Button btnSatisYap = new Button("Satış Yap");
        btnSatisYap.setPrefWidth(BUTTON_WIDTH);
        Button btnUrunSil = new Button("Ürün Sil");
        btnUrunSil.setPrefWidth(BUTTON_WIDTH);
        row1.getChildren().addAll(btnUrunEkle, btnSatisYap, btnUrunSil);

       
        HBox row2 = new HBox(10);
        row2.setAlignment(Pos.CENTER);
        Button btnUrunAra = new Button("Ürün Ara");
        btnUrunAra.setPrefWidth(BUTTON_WIDTH);
        Button btnStokListele = new Button("Stok Durumunu Listele");
        btnStokListele.setPrefWidth(BUTTON_WIDTH);
        Button btnFiyataGoreSirala = new Button("Fiyata Göre Sırala (Ağaç)");
        btnFiyataGoreSirala.setPrefWidth(BUTTON_WIDTH);
        row2.getChildren().addAll(btnUrunAra, btnStokListele, btnFiyataGoreSirala);

       
        HBox row3 = new HBox(10);
        row3.setAlignment(Pos.CENTER);
        Button btnSKTTemizle = new Button("SKT Temizliği Yap");
        btnSKTTemizle.setPrefWidth(BUTTON_WIDTH);
        Button btnRaporlariGoster = new Button("Raporları Göster");
        btnRaporlariGoster.setPrefWidth(BUTTON_WIDTH);
        Button btnSatisIptal = new Button("Son Satışı İptal Et");
        btnSatisIptal.setPrefWidth(BUTTON_WIDTH);
        row3.getChildren().addAll(btnSKTTemizle, btnRaporlariGoster, btnSatisIptal);
        
      
        HBox row4 = new HBox(10);
        row4.setAlignment(Pos.CENTER);
        Button btnUrunGuncelle = new Button("Ürün Güncelle");
        btnUrunGuncelle.setPrefWidth(BUTTON_WIDTH);
        Button btnCikis = new Button("Kaydet ve Çıkış");
        btnCikis.setPrefWidth(BUTTON_WIDTH);
        row4.getChildren().addAll(btnUrunGuncelle, btnCikis); 

        root.getChildren().addAll(new Label("   MARKET STOK YÖNETİMİ \n               EGE NEGİR \n     AHMET UTKU KARACA"), row1, row2, row3, row4);
  
        
        // BUTONLAR 
       

        btnUrunEkle.setOnAction(ilet-> urunEklePopup());
        btnSatisYap.setOnAction(ilet-> satisYapPopup());
        btnUrunSil.setOnAction(ilet -> urunSilPopup());
        btnUrunAra.setOnAction(ilet -> urunAraPopup());
        btnStokListele.setOnAction(ilet -> stokListelePopup());
        btnFiyataGoreSirala.setOnAction(ilet -> fiyataGoreSiraliListelePopup());
        btnSKTTemizle.setOnAction(ilet -> sktTemizligiPopup());
        btnRaporlariGoster.setOnAction(ilet -> raporlariGosterPopup());
        btnSatisIptal.setOnAction(ilet -> satisIptalEt());
        btnUrunGuncelle.setOnAction(ilet -> urunGuncellePopup()); // Yeni yer
        btnCikis.setOnAction(ilet -> {
            DosyaIslemleri.verileriKaydet(market.anaStokListesi);
            primaryStage.close();
        });


        
        Scene scene = new Scene(root);
        String cssPath = getClass().getResource("dark_mode.css").toExternalForm();
        scene.getStylesheets().add(cssPath);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    

    // main metodu
    public static void main(String[] args) {
        launch(args);
    }
    private void applyCss(Scene scene) {
        try {
            String cssPath = getClass().getResource("dark_mode.css").toExternalForm();
            scene.getStylesheets().add(cssPath);
        } catch (Exception e) {
            System.out.println("CSS yükleme hatası: " + e.getMessage());
        }
    }
    
    
    
    
    /**popuplar
     * 1. Yeni Ürün Ekleme Popup u
     */
    private void urunEklePopup() {
        final Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.initOwner(primaryStage);
        popup.setTitle("Yeni Ürün Ekle");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        TextField tfBarkod = new TextField();
        TextField tfAd = new TextField();
        TextField tfKategori = new TextField();
        TextField tfFiyat = new TextField();
        TextField tfMiktar = new TextField();
        TextField tfSKT = new TextField();

        grid.add(new Label("Barkod:"), 0, 0); grid.add(tfBarkod, 1, 0);
        grid.add(new Label("Ad:"), 0, 1); grid.add(tfAd, 1, 1);
        grid.add(new Label("Kategori:"), 0, 2); grid.add(tfKategori, 1, 2);
        grid.add(new Label("Fiyat:"), 0, 3); grid.add(tfFiyat, 1, 3);
        grid.add(new Label("Miktar:"), 0, 4); grid.add(tfMiktar, 1, 4);
        grid.add(new Label("SKT (YYYYAAGG):"), 0, 5); grid.add(tfSKT, 1, 5);

        Button btnBasaEkle = new Button("Başa Ekle");
        Button btnSonaEkle = new Button("Sona Ekle");
        Button btnArayaEkle = new Button("Araya Ekle");
        TextField tfIndeks = new TextField();
        tfIndeks.setPromptText("Sıra");

        HBox eklemeTipiKutusu = new HBox(10, btnBasaEkle, btnSonaEkle, btnArayaEkle, tfIndeks);
        eklemeTipiKutusu.setAlignment(Pos.CENTER);
        grid.add(eklemeTipiKutusu, 0, 6, 2, 1); 

        // ekleme işlemi burada 
        btnBasaEkle.setOnAction(e -> urunEkle(popup, tfBarkod, tfAd, tfKategori, tfFiyat, tfMiktar, tfSKT, 2, 0));
        btnSonaEkle.setOnAction(e -> urunEkle(popup, tfBarkod, tfAd, tfKategori, tfFiyat, tfMiktar, tfSKT, 1, 0));
        btnArayaEkle.setOnAction(e -> {
            try {
                int indeks = Integer.parseInt(tfIndeks.getText());
                urunEkle(popup, tfBarkod, tfAd, tfKategori, tfFiyat, tfMiktar, tfSKT, 3, indeks);
            } catch (NumberFormatException ex) {
                showAlert(AlertType.ERROR, "Hata", "Sıra (indeks) sayı olmalıdır.");
            }
        });

        Scene dialogScene = new Scene(grid);
        applyCss(dialogScene);
        popup.setScene(dialogScene);
        popup.show();
    }
    
    private void urunEkle(Stage popup, TextField tfBarkod, TextField tfAd, TextField tfKategori, 
                          TextField tfFiyat, TextField tfMiktar, TextField tfSKT, int yer, int indeks) {
        try {
            String barkod = tfBarkod.getText();
            String ad = tfAd.getText();
            String kategori = tfKategori.getText();
            double fiyat = Double.parseDouble(tfFiyat.getText());
            int miktar = Integer.parseInt(tfMiktar.getText());
            int skt = Integer.parseInt(tfSKT.getText());

            if (market.anaStokListesi.urunBul(barkod) != null) {
                showAlert(AlertType.ERROR, "Hata", "Bu barkod zaten kayıtlı!");
                return;
            }

            Urun yeni = new Urun(barkod, ad, kategori, fiyat, miktar, skt);

            if (yer == 2) market.anaStokListesi.basaEkle(yeni);
            else if (yer == 3) market.anaStokListesi.arayaEkle(yeni, indeks);
            else market.anaStokListesi.sonaEkle(yeni);
            
            market.fiyatAgaci.ekle(yeni);
            DosyaIslemleri.gunlugeYaz("EKLENDİ (FX): " + ad);
            DosyaIslemleri.verileriKaydet(market.anaStokListesi);

            showAlert(AlertType.INFORMATION, "Başarılı", yeni.ad + " ürünü başarıyla eklendi.");
            popup.close();

        } catch (NumberFormatException ex) {
            showAlert(AlertType.ERROR, "Hata", "Fiyat, Miktar ve SKT alanları sayı olmalıdır.");
        } catch (Exception ex) {
            showAlert(AlertType.ERROR, "Hata", "Bir hata oluştu: " + ex.getMessage());
        }
    }


    /**
     * Satış Yap Popup u
     */
    private void satisYapPopup() {
        final Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.initOwner(primaryStage);
        popup.setTitle("Satış Yap");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));

        TextField tfBarkod = new TextField();
        tfBarkod.setPromptText("Ürün Barkodu");
        TextField tfAdet = new TextField();
        tfAdet.setPromptText("Adet");
        
        Button btnSatis = new Button("Satışı Gerçekleştir");
        
        btnSatis.setOnAction(e -> {
            try {
                String barkod = tfBarkod.getText();
                int adet = Integer.parseInt(tfAdet.getText());

                Urun bulunan = market.anaStokListesi.urunBul(barkod);
                if (bulunan != null) {
                    if (bulunan.miktar >= adet) {
                        // İşlem: Satış Yap
                        market.satisYap(barkod, adet); 
                        
                        String mesaj = "Satış Başarılı: " + bulunan.ad + " (" + adet + " adet). Kalan stok: " + bulunan.miktar;
                        if (bulunan.miktar < 5) {
                            mesaj += "\nUYARI: Stok azaldı! Otomatik sipariş kuyruğuna eklendi.";
                        }
                        showAlert(AlertType.INFORMATION, "Başarılı", mesaj);
                        popup.close();
                    } else {
                        showAlert(AlertType.ERROR, "Hata", bulunan.ad + " için stok yetersiz! Mevcut: " + bulunan.miktar);
                    }
                } else {
                    showAlert(AlertType.ERROR, "Hata", "Ürün bulunamadı!");
                }

            } catch (NumberFormatException ex) {
                showAlert(AlertType.ERROR, "Hata", "Adet sayı olmalıdır.");
            } catch (Exception ex) {
                showAlert(AlertType.ERROR, "Hata", "Bir hata oluştu: " + ex.getMessage());
            }
        });

        layout.getChildren().addAll(new Label("Satılacak Ürün Barkodu:"), tfBarkod, new Label("Adet:"), tfAdet, btnSatis);
        Scene dialogScene = new Scene(layout);
        applyCss(dialogScene);
        popup.setScene(dialogScene);
        popup.show();
    }

    /**
     * Ürün Sil Popuğ u 
     */
    private void urunSilPopup() {
        final Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.initOwner(primaryStage);
        popup.setTitle("Ürün Silme İşlemleri");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));
        
        TextField tfBarkod = new TextField();
        tfBarkod.setPromptText("Silinecek Ürün Barkodu");
        
        Button btnBarkodSil = new Button("Barkod İle Sil");
        Button btnBastanSil = new Button("Baştan Sil");
        Button btnSondanSil = new Button("Sondan Sil");

        // Barkod ile silme
        btnBarkodSil.setOnAction(e -> {
            String barkod = tfBarkod.getText();
            if (barkod.isEmpty()) { showAlert(AlertType.ERROR, "Hata", "Barkod boş olamaz."); return; }
            Urun silinecek = market.anaStokListesi.urunBul(barkod);
            if (silinecek != null) {
                market.anaStokListesi.barkodIleSil(barkod);
                showAlert(AlertType.INFORMATION, "Başarılı", "SİLİNDİ: " + silinecek.ad);
                DosyaIslemleri.gunlugeYaz("SİLİNDİ (FX Barkod): " + silinecek.ad);
                DosyaIslemleri.verileriKaydet(market.anaStokListesi);
                popup.close();
            } else {
                showAlert(AlertType.ERROR, "Hata", "Ürün bulunamadı.");
            }
        });

        // Baştan silme
        btnBastanSil.setOnAction(e -> {
            if (market.anaStokListesi.bas != null) {
                String ad = market.anaStokListesi.bas.ad;
                market.anaStokListesi.bastanSil();
                showAlert(AlertType.INFORMATION, "Başarılı", "BAŞTAKİ SİLİNDİ: " + ad);
                DosyaIslemleri.gunlugeYaz("SİLİNDİ (FX Baştan): " + ad);
                DosyaIslemleri.verileriKaydet(market.anaStokListesi);
                popup.close();
            } else {
                showAlert(AlertType.WARNING, "Uyarı", "Liste boş.");
            }
        });

        // Sondan silme
        btnSondanSil.setOnAction(e -> {
            if (market.anaStokListesi.son != null) {
                String ad = market.anaStokListesi.son.ad;
                market.anaStokListesi.sondanSil();
                showAlert(AlertType.INFORMATION, "Başarılı", "SONDAKİ SİLİNDİ: " + ad);
                DosyaIslemleri.gunlugeYaz("SİLİNDİ (FX Sondan): " + ad);
                DosyaIslemleri.verileriKaydet(market.anaStokListesi);
                popup.close();
            } else {
                showAlert(AlertType.WARNING, "Uyarı", "Liste boş.");
            }
        });

        layout.getChildren().addAll(new Label("Barkod ile Sil:"), tfBarkod, btnBarkodSil, new Label(""), btnBastanSil, btnSondanSil);
        Scene dialogScene = new Scene(layout);
        applyCss(dialogScene);
        popup.setScene(dialogScene);
        popup.show();
    }


    /**
     * Ürün Ara Popup u 
     */
    private void urunAraPopup() {
        final Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.initOwner(primaryStage);
        popup.setTitle("Ürün Ara");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));

        TextField tfAramaMetni = new TextField();
        tfAramaMetni.setPromptText("Barkod veya Ürün Adı");
        TextArea taSonuc = new TextArea();
        taSonuc.setEditable(false);
        taSonuc.setPrefHeight(100);

        Button btnBarkodAra = new Button("Barkod İle Ara");
        Button btnIsimAra = new Button("İsim İle Ara");

        btnBarkodAra.setOnAction(e -> {
            String barkod = tfAramaMetni.getText();
            Urun sonuc = market.anaStokListesi.urunBul(barkod);
            taSonuc.setText(formatUrunSonucu(sonuc, "Barkod"));
        });

        btnIsimAra.setOnAction(e -> {
            String ad = tfAramaMetni.getText();
            Urun sonuc = market.anaStokListesi.adIleUrunBul(ad);
            taSonuc.setText(formatUrunSonucu(sonuc, "İsim"));
        });

        HBox aramaButonlari = new HBox(10, btnBarkodAra, btnIsimAra);
        aramaButonlari.setAlignment(Pos.CENTER);
        
        layout.getChildren().addAll(new Label("Arama Metni:"), tfAramaMetni, aramaButonlari, new Label("Sonuç:"), taSonuc);
        Scene dialogScene = new Scene(layout);
        applyCss(dialogScene);
        popup.setScene(dialogScene);
        popup.show();
    }
    
  
    private String formatUrunSonucu(Urun urun, String aramaTipi) {
        if (urun != null) {
            return ">> BULUNDU (" + aramaTipi + ")\n" +
                   " Barkod: " + urun.barkod + "\n" +
                   " Ad: " + urun.ad + "\n" +
                   " Fiyat: " + urun.fiyat + " TL\n" +
                   " Stok: " + urun.miktar + "\n" +
                   " SKT: " + urun.skt + "\n" +
                   " Kategori: " + urun.kategori;
        } else {
            return ">> SONUÇ: Bu " + aramaTipi + " ile eşleşen ürün yok.";
        }
    }


    /**
     * Stok Durumunu Listele Popup u
     */
    private void stokListelePopup() {
        final Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.initOwner(primaryStage);
        popup.setTitle("Stok Durumu Listesi");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));
        
        TextArea taListe = new TextArea();
        taListe.setEditable(false);
        taListe.setPrefSize(600, 400);

        StringBuilder sb = new StringBuilder();
        sb.append("----------------- TÜM STOK LİSTESİ -----------------\n");
        Urun tmp = market.anaStokListesi.bas;
        while (tmp != null) {
            sb.append(tmp.barkod).append(" | ").append(tmp.ad)
              .append(" | ").append(tmp.kategori)
              .append(" | Fiyat: ").append(tmp.fiyat)
              .append(" | Miktar: ").append(tmp.miktar)
              .append(" | SKT: ").append(tmp.skt).append("\n");
            tmp = tmp.ileri;
        }
        sb.append("----------------------------------------------------\n");
        taListe.setText(sb.toString());

        layout.getChildren().addAll(new Label("Mevcut Stok Durumu (Bağlı Liste Sırası):"), taListe);
        Scene dialogScene = new Scene(layout);
        applyCss(dialogScene);
        popup.setScene(dialogScene);
        popup.show();
    }
    
    /**
     * Fiyata Göre Sıralı (Ağaç) Listeleme Popup u 
     */
    private void fiyataGoreSiraliListelePopup() {
        final Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.initOwner(primaryStage);
        popup.setTitle("Fiyata Göre Sıralı Liste");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));
        
        TextArea taListe = new TextArea();
        taListe.setEditable(false);
        taListe.setPrefSize(400, 400);

        // In-Order dolaşımı simüle etmek için yeni bir metot kullanacağız.
        // UrunAgaci sınıfındaki inOrder metodu konsola yazdığı için burada 
        // farklı bir yaklaşım uyguluyoruz.
        StringBuilder sb = new StringBuilder();
        sb.append("--- Fiyata Göre Sıralı Ürün Listesi (BST) ---\n");
        inOrderFX(market.fiyatAgaci.kok, sb); // Özel FX in-Order metodu
        sb.append("---------------------------------------------\n");
        
        taListe.setText(sb.toString());

        layout.getChildren().addAll(new Label("Ürünler Fiyata Göre Küçükten Büyüğe Sıralı:"), taListe);
        Scene dialogScene = new Scene(layout);
        applyCss(dialogScene);
        popup.setScene(dialogScene);
        popup.show();
    }
    
    // Yardımcı: In-Order dolaşımını StringBuilder'a yazan FX uyumlu metot
    private void inOrderFX(UrunAgaci.Node node, StringBuilder sb) {
        if (node != null) {
            inOrderFX(node.sol, sb);
            sb.append(node.data.ad).append(" - Fiyat: ").append(node.data.fiyat).append(" TL\n");
            inOrderFX(node.sag, sb);
        }
    }


    /**
     * SKT Temizliği Yap Popup 
     */
    private void sktTemizligiPopup() {
        final Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.initOwner(primaryStage);
        popup.setTitle("SKT Kontrolü ve Temizliği");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));

        TextField tfTarih = new TextField();
        tfTarih.setPromptText("Simülasyon Tarihi (YYYYAAGG, Örn: 20251215)");
        
        Button btnTemizle = new Button("Temizliği Başlat");
        TextArea taSonuc = new TextArea();
        taSonuc.setEditable(false);
        taSonuc.setPrefHeight(150);

        btnTemizle.setOnAction(e -> {
            try {
                int bugunTarih = Integer.parseInt(tfTarih.getText());
                
              
                StringBuilder sb = new StringBuilder();
                sb.append("--- SKT Temizliği (").append(bugunTarih).append(") ---\n");
                
                Urun tmp = market.anaStokListesi.bas;
                boolean silinen = false;
                
                while(tmp != null) {
                    Urun next = tmp.ileri; 
                    if(tmp.skt < bugunTarih) {
                        sb.append("İMHA EDİLİYOR: ").append(tmp.ad).append("\n");
                        market.anaStokListesi.barkodIleSil(tmp.barkod); // Silme
                        DosyaIslemleri.gunlugeYaz("SİLİNDİ (FX SKT): " + tmp.ad);
                        silinen = true;
                    }
                    tmp = next;
                }
                
                if(silinen) {
                    DosyaIslemleri.verileriKaydet(market.anaStokListesi);
                    sb.append("Tarihi geçmiş ürünler başarıyla temizlendi ve veritabanı güncellendi.");
                } else {
                    sb.append("Tarihi geçmiş ürün bulunamadı.");
                }
                
                taSonuc.setText(sb.toString());
            } catch (NumberFormatException ex) {
                showAlert(AlertType.ERROR, "Hata", "Simülasyon tarihi YYYYAAGG formatında sayı olmalıdır.");
            }
        });

        layout.getChildren().addAll(new Label("Simülasyon Tarihi:"), tfTarih, btnTemizle, new Label("Sonuçlar:"), taSonuc);
        Scene dialogScene = new Scene(layout);
        applyCss(dialogScene);
        popup.setScene(dialogScene);
        popup.show();
    }


    /**
     * Raporları Göster Popup 
     */
    private void raporlariGosterPopup() {
        final Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.initOwner(primaryStage);
        popup.setTitle("Raporlar (Stack & Queue)");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));

        TextArea taRapor = new TextArea();
        taRapor.setEditable(false);
        taRapor.setPrefSize(400, 300);

        StringBuilder sb = new StringBuilder();
        
        // Stack Raporu (Satış Geçmişi)
        sb.append("--- Günlük Satış Geçmişi (Stack - En son satılan başta) ---\n");
        Urun tmpSatis = market.satisGecmisi.ust;
        if (tmpSatis == null) {
             sb.append("Bugün hiç satış yapılmadı.\n");
        }
        while(tmpSatis != null) {
            sb.append("- ").append(tmpSatis.ad).append(" (").append(tmpSatis.miktar).append(" adet - ").append(tmpSatis.fiyat).append(" TL)\n");
            tmpSatis = tmpSatis.ileri;
        }
        sb.append("----------------------------------------------------------\n\n");
        
        // Queue Raporu (Siparişler) - Bu kısımda siparişleri işleme konur.
        sb.append("--- Tedarik Siparişleri İşleniyor (Queue) ---\n");
        while (market.siparisKuyrugu.bas != null) {
            sb.append("Sipariş Verildi: ").append(market.siparisKuyrugu.bas.ad)
              .append(" (Kategori: ").append(market.siparisKuyrugu.bas.kategori).append(")\n");
            market.siparisKuyrugu.bas = market.siparisKuyrugu.bas.ileri;
            if (market.siparisKuyrugu.bas == null) market.siparisKuyrugu.son = null;
        }
        sb.append("Tüm eksik stok siparişleri tamamlandı.");
        
        taRapor.setText(sb.toString());

        layout.getChildren().addAll(taRapor, new Label("Not: Siparişler işleme konulmuştur."));
        Scene dialogScene = new Scene(layout);
        applyCss(dialogScene);
        popup.setScene(dialogScene);
        popup.show();
    }


    /**
     * Son Satışı İptal Etme İşlemi
     */
    private void satisIptalEt() {
        Urun iptalEdilenSatis = market.satisGecmisi.pop();
        if (iptalEdilenSatis != null) {
            Urun asilUrun = market.anaStokListesi.urunBul(iptalEdilenSatis.barkod);
            if (asilUrun != null) {
                asilUrun.miktar += iptalEdilenSatis.miktar; 
                showAlert(AlertType.INFORMATION, "İşlem Geri Alındı", 
                          "İŞLEM GERİ ALINDI: " + asilUrun.ad + " stoğuna " + iptalEdilenSatis.miktar + " adet eklendi.");
                DosyaIslemleri.gunlugeYaz("İPTAL (FX UNDO): " + asilUrun.ad + " satışı geri alındı.");
                DosyaIslemleri.verileriKaydet(market.anaStokListesi);
            } else {
                 showAlert(AlertType.ERROR, "Hata", "İptal edilen ürün stokta yoktu, sadece satış geçmişinden silindi.");
            }
        } else {
            showAlert(AlertType.WARNING, "Uyarı", "Geri alınacak işlem yok.");
            
        }
    }


    /**
     * Ürün Güncelleme Popup
     */
    private void urunGuncellePopup() {
        final Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.initOwner(primaryStage);
        popup.setTitle("Ürün Güncelle");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));

        TextField tfBarkod = new TextField();
        tfBarkod.setPromptText("Güncellenecek Ürün Barkodu");
        
        Button btnBarkodKontrol = new Button("Ürünü Bul");
        
        // Ürün Bulma ve Kontrol
        btnBarkodKontrol.setOnAction(e -> {
            String barkod = tfBarkod.getText();
            Urun urun = market.anaStokListesi.urunBul(barkod);

            if (urun == null) {
                showAlert(AlertType.ERROR, "Hata", "Ürün bulunamadı!");
                return;
            }

            // İkinci Popup veya alanları gösterme
            guncellemeDetayPopup(urun);
            popup.close();
        });

        layout.getChildren().addAll(new Label("Güncellenecek Ürünün Barkodu:"), tfBarkod, btnBarkodKontrol);
        Scene dialogScene = new Scene(layout);
        applyCss(dialogScene);
        popup.setScene(dialogScene);
        popup.show();
    }

    // Yardımcı: Güncelleme detaylarını gösteren ikinci Popup
    private void guncellemeDetayPopup(Urun urun) {
        final Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.initOwner(primaryStage);
        popup.setTitle( urun.ad + " Güncelleme");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));
        
        Label lblBilgi = new Label("Ürün: " + urun.ad + " | Fiyat: " + urun.fiyat + " | Stok: " + urun.miktar);
        
        Button btnFiyatGuncelle = new Button("Fiyat Güncelle");
        Button btnStokGuncelle = new Button("Stok Güncelle");
        
        TextField tfYeniDeger = new TextField();
        tfYeniDeger.setPromptText("Yeni Değer");

        // Fiyat Güncelleme İşlemi
        btnFiyatGuncelle.setOnAction(e -> {
            try {
                double yeniFiyat = Double.parseDouble(tfYeniDeger.getText());
                market.anaStokListesi.fiyatGuncelle(urun.barkod, yeniFiyat);
                DosyaIslemleri.gunlugeYaz("GÜNCELLEME (FX): " + urun.ad + " fiyatı " + yeniFiyat + " oldu.");
                DosyaIslemleri.verileriKaydet(market.anaStokListesi);
                showAlert(AlertType.INFORMATION, "Başarılı", urun.ad + " fiyatı güncellendi.");
                popup.close();
            } catch (NumberFormatException ex) {
                showAlert(AlertType.ERROR, "Hata", "Yeni fiyat sayı olmalıdır.");
            }
        });

        // Stok Güncelleme İşlemi
        btnStokGuncelle.setOnAction(e -> {
            try {
                int yeniMiktar = Integer.parseInt(tfYeniDeger.getText());
                market.anaStokListesi.miktarGuncelle(urun.barkod, yeniMiktar);
                DosyaIslemleri.gunlugeYaz("GÜNCELLEME (FX): " + urun.ad + " stoğu " + yeniMiktar + " oldu.");
                DosyaIslemleri.verileriKaydet(market.anaStokListesi);
                showAlert(AlertType.INFORMATION, "Başarılı", urun.ad + " stoğu güncellendi.");
                popup.close();
            } catch (NumberFormatException ex) {
                showAlert(AlertType.ERROR, "Hata", "Yeni stok miktarı tam sayı olmalıdır.");
            }
        });
        
        HBox butonKutusu = new HBox(10, btnFiyatGuncelle, btnStokGuncelle);

        layout.getChildren().addAll(lblBilgi, new Label("Yeni Değer Giriniz:"), tfYeniDeger, butonKutusu);
        Scene dialogScene = new Scene(layout);
        applyCss(dialogScene);
        popup.setScene(dialogScene);
        popup.show();
    }


    /**
     * Yardımcı Metot: JavaFX uyarı mesajı göstermek için
     */
    private void showAlert(AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}