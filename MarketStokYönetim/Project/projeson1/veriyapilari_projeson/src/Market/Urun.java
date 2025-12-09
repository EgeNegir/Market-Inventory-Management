package Market;



public class Urun {

    public String barkod;

    public String ad;

    public String kategori;

    public double fiyat;

    public int miktar;

    public int skt; // YYYYAAGG formatında



    public Urun ileri; // Linked List için

    public Urun sag, sol; // Tree için



    public Urun(String barkod, String ad, String kategori, double fiyat, int miktar, int skt) {

        this.barkod = barkod;

        this.ad = ad;

        this.kategori = kategori;

        this.fiyat = fiyat;

        this.miktar = miktar;

        this.skt = skt;

        this.ileri = null;

    }

    

    // Nesne kopyalamak için yardımcı metod

    public Urun kopyala() {

        return new Urun(this.barkod, this.ad, this.kategori, this.fiyat, this.miktar, this.skt);

    }

}