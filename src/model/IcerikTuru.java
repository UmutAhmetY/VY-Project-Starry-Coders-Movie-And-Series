package model;

public enum IcerikTuru {

    AKSIYON("Aksiyon"),
    KOMEDI("Komedi"),
    DRAM("Dram"),
    KORKU("Korku"),
    ANIMASYON("Animasyon"),
    BILIM_KURGU("Bilim Kurgu");

    private final String gorunenTur;

    IcerikTuru(String gorunenTur) {
        this.gorunenTur = gorunenTur;
    }

    @Override
    public String toString() {
        return gorunenTur;
    }
}