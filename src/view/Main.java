package view;

import model.Dizi;
import model.Film;
import model.Icerik;

public class Main {
    public static void main(String[] args) {
        // Main metodu testi + Arayüz tamamlandığında bunlar silinip farklı doldurulacak

        // Film Nesnesinin Deneme Testi
        Film f1 = new Film(11012, 154, "The Batman", "Aksiyon");
        System.out.println("---------Film Sınıfı Deneme---------");
        System.out.println("Film Adi: " + f1.getAd());
        System.out.println("Film Süresi " + f1.getSure() + " DK");
        System.out.println("Film Türü : " + f1.getTur());
        f1.setIzlemeDurumu("İzlendi");
        System.out.println("İzlenme Durumu : " + f1.getIzlemeDurumu());

        System.out.println("");

        // Dizi Nesnesinin Deneme Testi
        Dizi d1 = new Dizi(10003, 50, "Ömer Usta", "Dram", "İzlenmedi", 6, 8, 49, 100);
        System.out.println("---------Dizi Sınıfı Deneme---------");
        System.out.println("Dizi Adi: " + d1.getAd());
        System.out.println("Bölüm süresi " + d1.getSure() + " DK");
        System.out.println("Dizi Türü :" + d1.getTur());
        System.out.println("Durum :" + d1.getIzlemeDurumu());
        d1.setIzlenenBolumSayisi(10);
        d1.setIzlenenBolumSayisi(49);
        System.out.println("İlerleme: %" + String.format("%.1f", d1.tamamlanmaOraniHesapla()));
        d1.izlenenBolumArttir();

        System.out.println("");

        // Polimorfizm Testi
        Icerik c1 = f1;
        Dizi c2 = d1;

        System.out.println("--------Polimorfizm Testi---------");
        System.out.println(c1.getAd() + " Oranı : %" + c1.tamamlanmaOraniHesapla());
        System.out.println(c2.getAd() + " Oranı : %" + String.format("%.1f", c2.tamamlanmaOraniHesapla()));

    }
}