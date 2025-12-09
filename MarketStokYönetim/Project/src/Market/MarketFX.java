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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class MarketFX extends Application {

    private MarketYonetim market;
    private Stage primaryStage;
    
    private static final double BUTTON_WIDTH = 180; 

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
        ImageView logoView = createLogo("logo.png", 150, 150);

        
        VBox root = new VBox(25); 
        root.setPadding(new Insets(40, 30, 40, 30));
        root.setAlignment(Pos.TOP_CENTER); 
        
        // Başlık Bölümü
        VBox headerText = new VBox(8);
        headerText.setAlignment(Pos.CENTER_LEFT); // Metinleri sola hizala
        Label titleLabel = new Label("MARKET STOK YÖNETİMİ");
        titleLabel.getStyleClass().add("title-label");
        Label subtitleLabel1 = new Label("EGE NEGİR");
        subtitleLabel1.getStyleClass().add("subtitle-label");
        Label subtitleLabel2 = new Label("AHMET UTKU KARACA");
        headerText.getChildren().addAll(titleLabel, subtitleLabel1, subtitleLabel2);
       
        
        
        HBox headerBox = new HBox(20); // Logo ile metin arasında 20 piksel boşluk
        headerBox.setAlignment(Pos.CENTER_LEFT); // HBox içindeki her şeyi sola ortala
        headerBox.setPadding(new Insets(0, 0, 20, 0));
        headerBox.getChildren().addAll(logoView, headerText); // Logo solda, metin sağda
        
        
        GridPane buttonGrid = new GridPane();//gridpane kullanıldı düğmelerin düzeninde
        buttonGrid.setHgap(15);
        buttonGrid.setVgap(15);
        buttonGrid.setAlignment(Pos.CENTER);
        
        // Düğmelerin Oluşturulması
        Button btnUrunEkle = createStyledButton("➕ Yeni Ürün Ekle", "primary");
        Button btnSatisYap = createStyledButton("💰 Satış Yap", "success");
        Button btnUrunSil = createStyledButton("❌ Ürün Sil", "danger");
        Button btnUrunAra = createStyledButton("🔍 Ürün Ara", "warning");
        Button btnStokListele = createStyledButton("📋 Stok Durumunu Listele", "");
        Button btnFiyataGoreSirala = createStyledButton("🌳 Fiyata Göre Sırala", "warning");
        Button btnSKTTemizle = createStyledButton("♻️ SKT Temizliği Yap", "danger");
        Button btnRaporlariGoster = createStyledButton("📊 Raporları Göster", "");
        Button btnSatisIptal = createStyledButton("⬅️Son Satışı İptal Et", "danger");
        Button btnUrunGuncelle = createStyledButton("📝 Ürün Güncelle", "success");
        Button btnCikis = createStyledButton("💾 Kaydet ve Çıkış", "success");
       
        buttonGrid.add(btnUrunEkle, 0, 0); 
        buttonGrid.add(btnSatisYap, 1, 0);
        buttonGrid.add(btnUrunSil, 2, 0);

        
        buttonGrid.add(btnUrunAra, 0, 1);
        buttonGrid.add(btnStokListele, 1, 1);
        buttonGrid.add(btnFiyataGoreSirala, 2, 1);

       
        buttonGrid.add(btnSKTTemizle, 0, 2);
        buttonGrid.add(btnRaporlariGoster, 1, 2);
        buttonGrid.add(btnSatisIptal, 2, 2);
        
        
        HBox row4 = new HBox(15);
        row4.setAlignment(Pos.CENTER);
        row4.setPadding(new Insets(5, 0, 5, 0));
        row4.getChildren().addAll(btnUrunGuncelle, btnCikis); 
        
        buttonGrid.add(row4, 0, 3, 3, 1); 
        root.getChildren().addAll(headerBox, buttonGrid);
  
        
        // --- BUTONLARIN EYLEMLERİ ---
       
        btnUrunEkle.setOnAction(ilet-> urunEklePopup());
        btnSatisYap.setOnAction(ilet-> satisYapPopup());
        btnUrunSil.setOnAction(ilet -> urunSilPopup());
        btnUrunAra.setOnAction(ilet -> urunAraPopup());
        btnStokListele.setOnAction(ilet -> stokListelePopup());
        btnFiyataGoreSirala.setOnAction(ilet -> fiyataGoreSiraliListelePopup());
        btnSKTTemizle.setOnAction(ilet -> sktTemizligiPopup());
        btnRaporlariGoster.setOnAction(ilet -> raporlariGosterPopup());
        btnSatisIptal.setOnAction(ilet -> satisIptalEt());
        btnUrunGuncelle.setOnAction(ilet -> urunGuncellePopup()); 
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
    private ImageView createLogo(String imagePath, double fitWidth, double fitHeight) {
        
            
            Image image = new Image(getClass().getResourceAsStream(imagePath));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(fitWidth); 
            imageView.setFitHeight(fitHeight);
            imageView.setPreserveRatio(true); 
            return imageView;
        
    }
   
    private Button createStyledButton(String text, String styleClass) {
        Button btn = new Button(text);
        btn.setPrefWidth(BUTTON_WIDTH);
        if (!styleClass.isEmpty()) {
            btn.getStyleClass().add(styleClass);
        }
        return btn;
    }
    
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
        popup.setMinWidth(450); 

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(30, 25, 30, 25));
        grid.setHgap(18);
        grid.setVgap(18);
        grid.getStyleClass().add("popup-root");

        TextField tfBarkod = new TextField();
        tfBarkod.requestFocus();
        tfBarkod.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                tfBarkod.setText(newValue.replaceAll("[^\\d]", ""));
            }
        });
      
        TextField tfAd = new TextField();
        TextField tfKategori = new TextField();
        TextField tfFiyat = new TextField();
        
        TextField tfMiktar = new TextField();
        tfMiktar.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                tfMiktar.setText(newValue.replaceAll("[^\\d]", ""));
            }
        });
        TextField tfSKT = new TextField();
        tfSKT.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                tfSKT.setText(newValue.replaceAll("[^\\d]", ""));
            }
        });
     
        grid.add(new Label("Barkod:"), 0, 0); grid.add(tfBarkod, 1, 0);
        grid.add(new Label("Ad:"), 0, 1); grid.add(tfAd, 1, 1);
        grid.add(new Label("Kategori:"), 0, 2); grid.add(tfKategori, 1, 2);
        grid.add(new Label("Fiyat:"), 0, 3); grid.add(tfFiyat, 1, 3);
        grid.add(new Label("Miktar:"), 0, 4); grid.add(tfMiktar, 1, 4);
        grid.add(new Label("SKT (YYYYAAGG):"), 0, 5); grid.add(tfSKT, 1, 5);
        
       
        Button btnBasaEkle = new Button("Başa Ekle");
        btnBasaEkle.getStyleClass().add("primary-small");
        Button btnSonaEkle = new Button("Sona Ekle");
        btnSonaEkle.getStyleClass().add("primary-small");
        Button btnArayaEkle = new Button("Araya Ekle");
        btnArayaEkle.getStyleClass().add("primary-small");
        TextField tfIndeks = new TextField();
        tfIndeks.setPromptText("Sıra");
        tfIndeks.setPrefWidth(60);

        HBox eklemeTipiKutusu = new HBox(8, btnBasaEkle, btnSonaEkle, btnArayaEkle, tfIndeks);
        eklemeTipiKutusu.setAlignment(Pos.CENTER_LEFT);
        eklemeTipiKutusu.setPadding(new Insets(10, 0, 0, 0));
        
        grid.add(new Label("Ekleme Yeri:"), 0, 6);
        grid.add(eklemeTipiKutusu, 1, 6); 

        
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
            if (fiyat < 0 || miktar < 0) {
                showAlert(AlertType.ERROR, "Hata", "Negatif değer girilemez! İşlem iptal edildi.");
                return;
            }
            if(miktar>5000) {
            		showAlert(AlertType.ERROR,"HATA","5000 üründen fazla stok yüklenemez. lütfen yeni depo kiralayın.");
            		return;
            }
            if (String.valueOf(skt).length() != 8) {
                
                showAlert(AlertType.ERROR, "Hata", "Tarih formatı yanlış! (Örn: 20251230 olmalı)"); 
                return;
            }
            LocalDate bugun = LocalDate.now();
            
            
            int bugunInt = Integer.parseInt(bugun.format(DateTimeFormatter.ofPattern("yyyyMMdd")));
            
            if (skt < bugunInt) {
              
                showAlert(AlertType.ERROR, "Hata", "Tarihi geçmiş ürün eklenemez! (Bugün: " + bugunInt + ")");
                return;
            }
            if (skt>=20400000) {
            		showAlert(AlertType.ERROR,"Yanlış SKT","son kullanma tarihinde yıl 2040 üzerinde olamaz.");
            		return;
            }
            if (fiyat>250000) {
            		showAlert(AlertType.ERROR,"HATA","ürün fiyatı 250000 tl üzerinde olamaz");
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
            showAlert(AlertType.ERROR, "Hata", "eksik veri var");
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

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(25, 20, 25, 20));
        layout.getStyleClass().add("popup-root");
        popup.setMinWidth(350);

        TextField tfBarkod = new TextField();
        tfBarkod.setPromptText("Ürün Barkodu");
        tfBarkod.requestFocus();
        TextField tfAdet = new TextField();
        tfAdet.setPromptText("Adet");
        
        Button btnSatis = new Button("✅ Satışı Gerçekleştir");
        btnSatis.setMaxWidth(Double.MAX_VALUE); // Tüm genişliği kaplaması için
        btnSatis.getStyleClass().add("success");
        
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

        Label lblBarkod = new Label("Satılacak Ürün Barkodu:");
        Label lblAdet = new Label("Adet:");
        layout.getChildren().addAll(lblBarkod, tfBarkod, lblAdet, tfAdet, btnSatis);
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

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(25, 20, 25, 20));
        layout.getStyleClass().add("popup-root");
        popup.setMinWidth(350);
        
        TextField tfBarkod = new TextField();
        tfBarkod.setPromptText("Silinecek Ürün Barkodu");
        tfBarkod.requestFocus();
        
        Button btnBarkodSil = new Button("Barkod İle Sil");
        btnBarkodSil.getStyleClass().add("danger");
        btnBarkodSil.setMaxWidth(Double.MAX_VALUE);
        
        Label lblOpsiyon = new Label("Veya Doğrudan Listedeki Ürünleri Sil:");
        lblOpsiyon.getStyleClass().add("header");
        
        HBox silmeOpsiyonlari = new HBox(12);
        silmeOpsiyonlari.setAlignment(Pos.CENTER);
        
        Button btnBastanSil = new Button("Baştan Sil");
        btnBastanSil.getStyleClass().add("danger-small");
        Button btnSondanSil = new Button("Sondan Sil");
        btnSondanSil.getStyleClass().add("danger-small");
        silmeOpsiyonlari.getChildren().addAll(btnBastanSil, btnSondanSil);


        // Barkod ile silme
        btnBarkodSil.setOnAction(e -> {
            String barkod = tfBarkod.getText();
            if (barkod.isEmpty()) { showAlert(AlertType.ERROR, "Hata", "Barkod boş olamaz."); return; }
            Urun silinecek = market.anaStokListesi.urunBul(barkod);
            if (silinecek != null) {
                double silinecekFiyat = silinecek.fiyat; // Fiyatı silmeden önce al
                market.anaStokListesi.barkodIleSil(barkod);
                
              
                market.fiyatAgaci.sil(silinecekFiyat); // Ağaçtan silme metodunu çağır
                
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
                double fiyat = market.anaStokListesi.bas.fiyat;
                market.anaStokListesi.bastanSil();
                market.fiyatAgaci.sil(fiyat); // Ağaçtan silme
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
                double fiyat = market.anaStokListesi.son.fiyat;
                market.anaStokListesi.sondanSil();
                market.fiyatAgaci.sil(fiyat); // Ağaçtan silme
                showAlert(AlertType.INFORMATION, "Başarılı", "SONDAKİ SİLİNDİ: " + ad);
                DosyaIslemleri.gunlugeYaz("SİLİNDİ (FX Sondan): " + ad);
                DosyaIslemleri.verileriKaydet(market.anaStokListesi);
                popup.close();
            } else {
                showAlert(AlertType.WARNING, "Uyarı", "Liste boş.");
            }
        });

        Label lblBarkodSil = new Label("Barkod ile Sil:");
        layout.getChildren().addAll(lblBarkodSil, tfBarkod, btnBarkodSil, new Label(""), lblOpsiyon, silmeOpsiyonlari);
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

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(25, 20, 25, 20));
        layout.getStyleClass().add("popup-root");
        popup.setMinWidth(400);

        TextField tfAramaMetni = new TextField();
        tfAramaMetni.setPromptText("Barkod veya Ürün Adı");
        tfAramaMetni.requestFocus();
        TextArea taSonuc = new TextArea();
        taSonuc.setEditable(false);
        taSonuc.setPrefHeight(150);

        Button btnBarkodAra = new Button("Barkod İle Ara");
        btnBarkodAra.getStyleClass().add("primary-small");
        Button btnIsimAra = new Button("İsim İle Ara");
        btnIsimAra.getStyleClass().add("primary-small");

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

        HBox aramaButonlari = new HBox(12, btnBarkodAra, btnIsimAra);
        aramaButonlari.setAlignment(Pos.CENTER);
        aramaButonlari.setPadding(new Insets(5, 0, 5, 0));
        
        Label lblArama = new Label("Arama Metni:");
        Label lblSonuc = new Label("Sonuç:");
        layout.getChildren().addAll(lblArama, tfAramaMetni, aramaButonlari, lblSonuc, taSonuc);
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

        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30, 25, 30, 25));
        layout.getStyleClass().add("popup-root");
        popup.setMinWidth(700);
        
        TextArea taListe = new TextArea();
        taListe.setEditable(false);
        taListe.setPrefSize(650, 450);

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-10s | %-25s | %-15s | %-10s | %-8s | %s\n", 
                                "BARKOD", "AD", "KATEGORİ", "FİYAT (TL)", "MİKTAR", "SKT"));
        sb.append("------------------------------------------------------------------------------------------------------------------\n");
        Urun tmp = market.anaStokListesi.bas;
        int sayac = 1;
        while (tmp != null) {
            sb.append(String.format("%-10s | %-25s | %-15s | %-10.2f | %-8d | %d\n", 
                                    tmp.barkod, tmp.ad, tmp.kategori, tmp.fiyat, tmp.miktar, tmp.skt));
            tmp = tmp.ileri;
            sayac++;
        }
        sb.append("------------------------------------------------------------------------------------------------------------------\n");
        taListe.setText(sb.toString());

        Label lblStok = new Label("Mevcut Stok Durumu (Bağlı Liste Sırası - Toplam: " + (sayac - 1) + " ürün):");
        lblStok.getStyleClass().add("header");
        layout.getChildren().addAll(lblStok, taListe);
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

        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30, 25, 30, 25));
        layout.getStyleClass().add("popup-root");
        popup.setMinWidth(500);
        
        TextArea taListe = new TextArea();
        taListe.setEditable(false);
        taListe.setPrefSize(450, 450);

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-30s | %s\n", "ÜRÜN ADI", "FİYAT (TL)"));
        sb.append("----------------------------------------------------\n");
        inOrderFX(market.fiyatAgaci.kok, sb); 
        sb.append("----------------------------------------------------\n");
        
        taListe.setText(sb.toString());

        Label lblFiyat = new Label("Ürünler Fiyata Göre Küçükten Büyüğe Sıralı (BST):");
        lblFiyat.getStyleClass().add("header");
        layout.getChildren().addAll(lblFiyat, taListe);
        Scene dialogScene = new Scene(layout);
        applyCss(dialogScene);
        popup.setScene(dialogScene);
        popup.show();
    }
    
    // Yardımcı: In-Order dolaşımını StringBuilder'a yazan FX uyumlu metot
    private void inOrderFX(UrunAgaci.Node node, StringBuilder sb) {
        if (node != null) {
            inOrderFX(node.sol, sb);
            sb.append(String.format("%-30s | %.2f TL\n", node.data.ad, node.data.fiyat));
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

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(25, 20, 25, 20));
        layout.getStyleClass().add("popup-root");
        popup.setMinWidth(450);

        TextField tfTarih = new TextField();
        tfTarih.setPromptText("Simülasyon Tarihi (YYYYAAGG, Örn: 20251215)");
        tfTarih.requestFocus();
        
        Button btnTemizle = new Button(" 🗑️ Temizliği Başlat");
        btnTemizle.getStyleClass().add("warning");
        btnTemizle.setMaxWidth(Double.MAX_VALUE);
        TextArea taSonuc = new TextArea();
        taSonuc.setEditable(false);
        taSonuc.setPrefHeight(180);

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
                        market.anaStokListesi.barkodIleSil(tmp.barkod); // Bağlı listeden silme
                        market.fiyatAgaci.sil(tmp.fiyat); // Ağaçtan silme
                        DosyaIslemleri.gunlugeYaz("SİLİNDİ (FX SKT): " + tmp.ad);
                        silinen = true;
                    }
                    tmp = next;
                }
                
                if(silinen) {
                    DosyaIslemleri.verileriKaydet(market.anaStokListesi);
                    sb.append("\n✅ Tarihi geçmiş ürünler başarıyla temizlendi ve veritabanı güncellendi.");
                } else {
                    sb.append("\nℹ️ Tarihi geçmiş ürün bulunamadı.");
                }
                
                taSonuc.setText(sb.toString());
            } catch (NumberFormatException ex) {
                showAlert(AlertType.ERROR, "Hata", "Simülasyon tarihi YYYYAAGG formatında sayı olmalıdır.");
            }
        });

        Label lblTarih = new Label("Simülasyon Tarihi:");
        Label lblSonuclar = new Label("Sonuçlar:");
        layout.getChildren().addAll(lblTarih, tfTarih, btnTemizle, lblSonuclar, taSonuc);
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

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(25, 20, 25, 20));
        layout.getStyleClass().add("popup-root");
        popup.setMinWidth(550);

        TextArea taRapor = new TextArea();
        taRapor.setEditable(false);
        taRapor.setPrefSize(450, 350);

        StringBuilder sb = new StringBuilder();
        
        // Stack Raporu (Satış Geçmişi)
        sb.append("--- Günlük Satış Geçmişi (Stack - En son satılan başta) ---\n");
        sb.append(String.format("%-3s | %-25s | %-10s | %s\n", "Sıra", "Ürün Adı", "Adet", "Birim Fiyat"));
        sb.append("----------------------------------------------------------\n");
        
        Urun tmpSatis = market.satisGecmisi.ust;
        int satisSayac = 1;
        if (tmpSatis == null) {
             sb.append("Bugün hiç satış yapılmadı.\n");
        }
        while(tmpSatis != null) {
            sb.append(String.format("%-3d | %-25s | %-10d | %.2f TL\n", satisSayac++, tmpSatis.ad, tmpSatis.miktar, tmpSatis.fiyat));
            tmpSatis = tmpSatis.ileri;
        }
        sb.append("----------------------------------------------------------\n\n");
        
        // Queue Raporu (Siparişler) - Bu kısımda siparişleri işleme konur.
        sb.append("--- Tedarik Siparişleri İşleniyor (Queue - FIFO) ---\n");
        if (market.siparisKuyrugu.bas == null) {
             sb.append("Yeni sipariş talebi yok.\n");
        }
        while (market.siparisKuyrugu.bas != null) {
            sb.append("✅ Sipariş Verildi: ").append(market.siparisKuyrugu.bas.ad)
              .append(" (Kategori: ").append(market.siparisKuyrugu.bas.kategori).append(")\n");
            market.siparisKuyrugu.bas = market.siparisKuyrugu.bas.ileri;
            if (market.siparisKuyrugu.bas == null) market.siparisKuyrugu.son = null;
        }
        sb.append("\n➡️ Tüm eksik stok siparişleri işleme konuldu.");
        
        taRapor.setText(sb.toString());

        layout.getChildren().addAll(taRapor);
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
                          "İŞLEM GERİ ALINDI: " + asilUrun.ad + " stoğuna " + iptalEdilenSatis.miktar + " adet eklendi. Yeni Stok: " + asilUrun.miktar);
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

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(25, 20, 25, 20));
        layout.getStyleClass().add("popup-root");
        popup.setMinWidth(400);

        TextField tfBarkod = new TextField();
        tfBarkod.setPromptText("Güncellenecek Ürün Barkodu");
        tfBarkod.requestFocus();
        
        Button btnBarkodKontrol = new Button("🔍 Ürünü Bul");
        btnBarkodKontrol.getStyleClass().add("primary");
        btnBarkodKontrol.setMaxWidth(Double.MAX_VALUE);
        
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

        Label lblGuncelle = new Label("Güncellenecek Ürünün Barkodu:");
        layout.getChildren().addAll(lblGuncelle, tfBarkod, btnBarkodKontrol);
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

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(25, 20, 25, 20));
        layout.getStyleClass().add("popup-root");
        popup.setMinWidth(400);
        
        Label lblBilgi = new Label("Ürün: " + urun.ad + " | Fiyat: " + urun.fiyat + " | Stok: " + urun.miktar);
        lblBilgi.getStyleClass().add("header");
        
        Button btnFiyatGuncelle = new Button("💰 Fiyat Güncelle");
        btnFiyatGuncelle.getStyleClass().add("success-small");
        Button btnStokGuncelle = new Button("📦 Stok Güncelle");
        btnStokGuncelle.getStyleClass().add("success-small");
        
        TextField tfYeniDeger = new TextField();
        tfYeniDeger.setPromptText("Yeni Değer");
        tfYeniDeger.requestFocus();

        // Fiyat Güncelleme İşlemi
        btnFiyatGuncelle.setOnAction(e -> {
            try {
                double eskiFiyat = urun.fiyat;
                double yeniFiyat = Double.parseDouble(tfYeniDeger.getText());
                
                // 1. Bağlı Listede güncelle
                market.anaStokListesi.fiyatGuncelle(urun.barkod, yeniFiyat);
                
                // 2. Ağaçta güncelle (Eski düğümü sil, yeni düğümü ekle)
                market.fiyatAgaci.sil(eskiFiyat);
                market.fiyatAgaci.ekle(urun); // Ürünün fiyatı zaten güncellendi
                
                DosyaIslemleri.gunlugeYaz("GÜNCELLEME (FX): " + urun.ad + " fiyatı " + yeniFiyat + " oldu.");
                DosyaIslemleri.verileriKaydet(market.anaStokListesi);
                showAlert(AlertType.INFORMATION, "Başarılı", urun.ad + " fiyatı güncellendi. (Ağaç güncellendi)");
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
        
        HBox butonKutusu = new HBox(12, btnFiyatGuncelle, btnStokGuncelle);
        butonKutusu.setAlignment(Pos.CENTER);
        butonKutusu.setPadding(new Insets(10, 0, 0, 0));

        Label lblYeniDeger = new Label("Yeni Değer Giriniz:");
        layout.getChildren().addAll(lblBilgi, lblYeniDeger, tfYeniDeger, butonKutusu);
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