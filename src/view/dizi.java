package src.view;

class dizi extends icerik {
    int toplamBolumSayisi;
    int sezonSayisi;
    int izlenenBolumSayisi;
    int bolumBasiSure;

    // Dizi constructor
    dizi(int id, int sure, String ad, String tur, String izlemeDurumu, int bolumBasiSure, int toplamBolumSayisi,
            int sezonSayisi, int izlenenBolumSayisi) {
        super(id, sure, ad, tur, izlemeDurumu);
        this.bolumBasiSure = bolumBasiSure;
        this.toplamBolumSayisi = toplamBolumSayisi;
        this.sezonSayisi = sezonSayisi;
        this.izlenenBolumSayisi = 0;
    }

    void izlenenBolumArttir() {
        if (izlenenBolumSayisi < toplamBolumSayisi) {
            izlenenBolumSayisi++;
        }
    }

    int gettoplamBolumSayisi() {
        return toplamBolumSayisi;
    }

    void settoplamBolumSayisi(int toplamBolumSayisi) {
        this.toplamBolumSayisi = toplamBolumSayisi;
    }

    int getbolumBasiSure() {
        return bolumBasiSure;
    }

    void setbolumBasiSure(int bolumBasiSure) {
        this.bolumBasiSure = bolumBasiSure;
    }

    int sezonSayisi() {
        return sezonSayisi;
    }

    void sezonSayisi(int sezonSayisi) {
        this.sezonSayisi = sezonSayisi;
    }

    int getizlenenBolumSayisi() {
        return izlenenBolumSayisi;
    }

    void setizlenenBolumSayisi(int izlenenBolumSayisi) {
        this.izlenenBolumSayisi = izlenenBolumSayisi;
    }

    // 3 Bölüm izlendi / Toplam bölümler 10 = 3/10 = 0.3 * 100 => %30 İzlendi
    @Override
    public double tamamlanmaOraniHesapla() {
        return ((double) izlenenBolumSayisi / toplamBolumSayisi) * 100;
    }
}
