package Market;



public class SatisGecmisiStack {

    Urun ust; 



    public SatisGecmisiStack() {

        ust = null;

    }



    public void satisEkle(Urun satilanUrun) {

        Urun yeniLog = satilanUrun.kopyala(); 

        if (ust == null) ust = yeniLog;

        else {

            yeniLog.ileri = ust;

            ust = yeniLog;

        }

    }



    

    public Urun pop() {

        if (ust == null) {

            return null; // Stack boşsa null döner

        }

        Urun silinen = ust;

        ust = ust.ileri;

        return silinen; // Silineni geri ver ki stoğa ekleyelim

    }



    public void gunSonuRaporu() {

        System.out.println("\n--- Günlük Satış Geçmişi (Stack) ---");

        Urun tmp = ust;

        while(tmp != null) {

            System.out.println("- " + tmp.ad + " (" + tmp.fiyat + " TL)");

            tmp = tmp.ileri;

        }

    }

}