package Market;



public class SiparisKuyrugu {

    Urun bas, son;



    public SiparisKuyrugu() {

        bas = son = null;

    }



    // Kuyruğa sipariş ekle (Enqueue)

    public void siparisOlustur(Urun eksilenUrun) {

        Urun yeniSiparis = eksilenUrun.kopyala(); // Sadece bilgilerini alıyoruz

        yeniSiparis.ileri = null;



        if (bas == null) {

            bas = son = yeniSiparis;

        } else {

            son.ileri = yeniSiparis;

            son = yeniSiparis;

        }

        System.out.println("UYARI: " + eksilenUrun.ad + " stoğu azaldı! Otomatik sipariş kuyruğuna eklendi.");

    }



    // Siparişi işle ve kuyruktan sil (Dequeue)

    public void siparisleriTamamla() {

        System.out.println("\n--- Tedarik Siparişleri İşleniyor (Queue) ---");

        while (bas != null) {

            System.out.println("Sipariş Verildi: " + bas.ad + " (Kategori: " + bas.kategori + ")");

            bas = bas.ileri;

            if (bas == null) son = null;

        }

        System.out.println("Tüm eksik stok siparişleri tamamlandı.");

    }

}