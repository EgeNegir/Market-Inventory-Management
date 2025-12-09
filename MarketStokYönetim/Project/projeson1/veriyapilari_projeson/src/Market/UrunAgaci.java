package Market;



public class UrunAgaci {

    // Ağaç Düğümü

    class Node {

        Urun data;

        Node sol, sag;



        Node(Urun urun) {

            this.data = urun; // Referans tutuyoruz

            sol = sag = null;

        }

    }



    Node kok;



    public UrunAgaci() {

        kok = null;

    }



    // Fiyata göre ağaca ekleme

    public void ekle(Urun urun) {

        kok = ekleRecursive(kok, urun);

    }



    private Node ekleRecursive(Node current, Urun urun) {

        if (current == null) {

            return new Node(urun);

        }



        if (urun.fiyat < current.data.fiyat) {

            current.sol = ekleRecursive(current.sol, urun);

        } else if (urun.fiyat > current.data.fiyat) {

            current.sag = ekleRecursive(current.sag, urun);

        } else {

            // Fiyatlar eşitse sağa

            current.sag = ekleRecursive(current.sag, urun);

        }

        return current;

    }



    // ÖZGÜN ÖZELLİK: Fiyata Göre Sıralı Listeleme (In-Order)

    public void fiyataGoreSiraliYazdir() {

        System.out.println("\n--- Fiyata Göre Sıralı Ürün Listesi (BST) ---");

        inOrder(kok);

        System.out.println("---------------------------------------------");

    }



    private void inOrder(Node node) {

        if (node != null) {

            inOrder(node.sol);

            System.out.println(node.data.ad + " - Fiyat: " + node.data.fiyat + " TL");

            inOrder(node.sag);

        }

    }

}