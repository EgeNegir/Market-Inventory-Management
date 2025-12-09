package Market;



public class BagliSinif {



	Urun bas;

	Urun son;



	public BagliSinif() {

		bas = null;

		son = null;

	}



	// EKLEME



	public void basaEkle(Urun yeni) {

		if (bas == null) {

			bas = son = yeni;

			return;

		}

		yeni.ileri = bas;

		bas = yeni;

	}



	public void sonaEkle(Urun yeni) {

		if (bas == null) {

			bas = son = yeni;

			return;

		}

		son.ileri = yeni;

		son = yeni;

	}



	public void arayaEkle(Urun yeni, int indeks) {

		if (bas == null || indeks <= 0) {

			basaEkle(yeni);

			return;

		}



		Urun tmp = bas;

		int i = 0;



		while (tmp.ileri != null && i < indeks - 1) {

			tmp = tmp.ileri;

			i++;

		}



		yeni.ileri = tmp.ileri;

		tmp.ileri = yeni;



		if (yeni.ileri == null)

			son = yeni;

	}



	// SİLME



	public void bastanSil() {

		if (bas == null)

			return;

		bas = bas.ileri;

		if (bas == null)

			son = null;

	}



	public void sondanSil() {

		if (bas == null)

			return;



		if (bas == son) {

			bas = son = null;

			return;

		}



		Urun tmp = bas;

		while (tmp.ileri != son) {

			tmp = tmp.ileri;

		}



		tmp.ileri = null;

		son = tmp;

	}



	public void barkodIleSil(String barkod) {

		if (bas == null)

			return;



		if (bas.barkod.equals(barkod)) {

			bastanSil();

			return;

		}



		Urun tmp = bas;

		while (tmp.ileri != null && !tmp.ileri.barkod.equals(barkod)) {

			tmp = tmp.ileri;

		}



		if (tmp.ileri != null) {

			if (tmp.ileri == son)

				son = tmp;

			tmp.ileri = tmp.ileri.ileri;

		}

	}



	public void adIleSil(String ad) {

		if (bas == null)

			return;



		if (bas.ad.equalsIgnoreCase(ad)) {

			bastanSil();

			return;

		}



		Urun tmp = bas;

		while (tmp.ileri != null && !tmp.ileri.ad.equalsIgnoreCase(ad)) {

			tmp = tmp.ileri;

		}



		if (tmp.ileri != null) {

			if (tmp.ileri == son)

				son = tmp;

			tmp.ileri = tmp.ileri.ileri;

		}

	}



// ARAMA 

	

	public Urun urunBul(String barkod) {

	    Urun tmp = bas;

	    while (tmp != null) {

	        if (tmp.barkod.equals(barkod)) {

	            return tmp;

	        }

	        tmp = tmp.ileri;

	    }

	    return null;

	}

	// İSİM İLE ARAMA METODU

    public Urun adIleUrunBul(String arananAd) {

        Urun tmp = bas;

        while (tmp != null) {

            //  (Süt == SÜT)

            if (tmp.ad.equalsIgnoreCase(arananAd)) {

                return tmp;

            }

            tmp = tmp.ileri;

        }

        return null; // Bulunamazsa null 

    }

	



// STOK GÖSTERME



	public void stokGoster() {

		Urun tmp = bas;

		while (tmp != null) {

			System.out.println(tmp.barkod + " | " + tmp.ad + " | " + tmp.kategori + " | Fiyat: " + tmp.fiyat

					+ " | Miktar: " + tmp.miktar + " | SKT: " + tmp.skt);

			tmp = tmp.ileri;

		}

		System.out.println("------");

	}

	



	// Fiyat Güncelleme

	public boolean fiyatGuncelle(String barkod, double yeniFiyat) {

	    Urun u = urunBul(barkod); 

	    if (u == null) {

	        System.out.println("Ürün bulunamadı, fiyat güncellenemedi.");

	        return false;

	    }

	    u.fiyat = yeniFiyat;

	    System.out.println(u.ad + " ürününün fiyatı " + yeniFiyat + " olarak güncellendi.");

	    return true;

	}



	// Miktar Güncelleme (Stok Ekleme/Çıkarma)

	public boolean miktarGuncelle(String barkod, int yeniMiktar) {

	    Urun u = urunBul(barkod);

	    if (u == null) {

	        System.out.println("Ürün bulunamadı, miktar güncellenemedi.");

	        return false;

	    }

	    u.miktar = yeniMiktar;

	    System.out.println(u.ad + " ürününün stoğu " + yeniMiktar + " olarak güncellendi.");

	    return true;

	}

}