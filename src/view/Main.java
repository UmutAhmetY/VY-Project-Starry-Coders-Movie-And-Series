package src.view;

public class Main {
    public static void main(String[] args) {
        // Main metodu testi + Arayüz tamamladığında bunlar silinip farklı doldurulacak

        // Film Nesnesinin Deneme Testi
        Film f1 = new Film(11012, 154, "The Batman", "Aksiyon");
        System.out.println("---------Film Sınıfı Deneme---------");
        System.out.println("Film Adi: " + f1.getad());
        System.out.println("Film Süresi " + f1.getsure() + " DK");
        System.out.println("Film Türü : " + f1.gettur());
        f1.setizlemeDurumu("İzlendi");
        System.out.println("İzlenme Durumu : " + f1.getizlemeDurumu());

        System.out.println("");

        // Dizi Nesnesinin Deneme Testi
        Dizi d1 = new Dizi(10002, 45, "Mahmut Usta", "Dram", "İzleniyor", 45, 8, 49, 100);
        System.out.println("---------Dizi Sınıfı Deneme---------");
        System.out.println("Dizi Adi: " + d1.getad());
        System.out.println("Bölüm süresi " + d1.getsure() + " DK");
        System.out.println("Dizi Türü :" + d1.gettur());
        System.out.println("Durum :" + d1.getizlemeDurumu());
        d1.setizlenenBolumSayisi(9);
        d1.settoplamBolumSayisi(49);
        System.out.println("Dizi İzlenme Oranı : %" + d1.tamamlanmaOraniHesapla());

        System.out.println("");

        // Polimorfizm Testi
        icerik c1 = f1;
        icerik c2 = d1;

        System.out.println("--------Polimorfizm Testi---------");
        System.out.println(c1.getad() + " Oranı : " + c1.tamamlanmaOraniHesapla());
        System.out.println(c2.getad() + " Oranı : " + c2.tamamlanmaOraniHesapla());

    }
}