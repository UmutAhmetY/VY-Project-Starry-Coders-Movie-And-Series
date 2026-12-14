package model;

public class Dizi extends Icerik {
    private int izlenenBolumSayisi;
    private int toplamBolumSayisi;
    private int bolumBasiSure;

    // Constructor
    public Dizi(int id, int sure, String ad, IcerikTuru tur, IzlemeDurumu izlemeDurumu, int bolumBasiSure,
            int izlenenBolumSayisi, int toplamBolumSayisi) {
        super(id, sure, ad, tur, izlemeDurumu);

        if (!setBolumBasiSure(bolumBasiSure)) {
            throw new IllegalArgumentException("Bölüm başı süre 0'dan büyük olmalıdır.");
        }
        if (!setToplamBolumSayisi(toplamBolumSayisi)) {
            throw new IllegalArgumentException("Toplam bölüm sayısı 0'dan büyük olmalıdır.");
        }
        if (!setIzlenenBolumSayisi(izlenenBolumSayisi)) {
            throw new IllegalArgumentException("İzlenen bölüm sayısı negatif olamaz.");
        }

        // dizilerin özel olarak uzun veya kısa bölümleri varsa diye dizinin toplam
        // süresini hesaplamak için sürenin 1/10'u kadar
        // hata payı eklendi.
        int hataPayi = sure / 10;
        int sureKisitlamasi = (this.toplamBolumSayisi * this.bolumBasiSure) - hataPayi;
        int sureKisitlamasi2 = (this.toplamBolumSayisi * this.bolumBasiSure) + hataPayi;
        if (sure < sureKisitlamasi)
            this.sure = sureKisitlamasi;
        if (sure > sureKisitlamasi2)
            this.sure = sureKisitlamasi2;

    }

    @Override
    public double tamamlanmaOraniHesapla() {
        return ((double) izlenenBolumSayisi / toplamBolumSayisi) * 100.0;
    }

    public void izlenenBolumArttir() {
        if (izlenenBolumSayisi < toplamBolumSayisi) {
            izlenenBolumSayisi++;
        }
    }

    // Getter ve Setter Metotları (Harf büyüklüklerine dikkat)
    public int getIzlenenBolumSayisi() {
        return izlenenBolumSayisi;
    }

    public boolean setIzlenenBolumSayisi(int izlenenBolumSayisi) {
        if (izlenenBolumSayisi < 0 || izlenenBolumSayisi > toplamBolumSayisi)
            return false;
        this.izlenenBolumSayisi = izlenenBolumSayisi;
        return true;
    }

    public int getToplamBolumSayisi() {
        return toplamBolumSayisi;
    }

    public boolean setToplamBolumSayisi(int toplamBolumSayisi) {
        if (toplamBolumSayisi <= 0)
            return false;
        this.toplamBolumSayisi = toplamBolumSayisi;
        return true;
    }

    public int getBolumBasiSure() {
        return bolumBasiSure;
    }

    public boolean setBolumBasiSure(int bolumBasiSure) {
        if (bolumBasiSure <= 0)
            return false;
        this.bolumBasiSure = bolumBasiSure;
        return true;
    }
}