package hu.szamalk;

public class Auto {

    private String marka;
    private String rsz;
    private int gyartEv;
    private int tulaj;

    public Auto(String marka, String rsz, int gyartEv, int tulaj) {
        this.marka = marka;
        this.rsz = rsz;
        this.gyartEv = gyartEv;
        this.tulaj = tulaj;
    }

    public String getMarka() {
        return marka;
    }

    public String getRsz() {
        return rsz;
    }

    public int getGyartEv() {
        return gyartEv;
    }

    public int getTulaj() {
        return tulaj;
    }

    @Override
    public String toString() {
        return marka + " (" + rsz + "), " + gyartEv + ", tulaj: " + tulaj;
    }
}
