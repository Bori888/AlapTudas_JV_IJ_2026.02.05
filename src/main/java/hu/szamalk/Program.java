package hu.szamalk;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Program {

    private List<Auto> autok;
    private File fajl = new File("adatok.csv");

    public Program() {
        autok = new ArrayList<>();
    }

    public void beolvas() {
        try (Scanner scanner = new Scanner(fajl)) {

            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String sor = scanner.nextLine().trim();
                if (!sor.isEmpty()) {
                    String[] adatok = sor.split(";");

                    Auto auto = new Auto(
                            adatok[0],
                            adatok[1],
                            Integer.parseInt(adatok[2]),
                            Integer.parseInt(adatok[3]),
                            adatok[4]
                    );

                    autok.add(auto);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("A fájl nem található: " + fajl.getAbsolutePath());
        }
    }


    public int getAutokDB() {
        return autok.size();
    }


    public int f1_getAutokDB() {
        int autoDB =0;
        for (int i = 0; i < autok.size(); i++) {
            autoDB++;

        }

        return autoDB;
    }
    public int f2_bmwDb() {
        int autoDB =0;
        for (int i = 0; i < autok.size(); i++) {
            if (autok.get(i).getMarka().equals("BMW")){
                autoDB++;}
        }
        return autoDB;

    }
    public String f3_bmwMaxArTulaj() {
        String tulaj=" ";
        int legdragabbBMV =0;
        for (int i = 0; i < autok.size(); i++) {
            if (autok.get(i).getMarka().equals("BMW")  ) {
                if (autok.get(i).getAr()> legdragabbBMV){
                    legdragabbBMV=autok.get(i).getAr();
                    tulaj=autok.get(i).getTulaj();
                }
            }
        }

        return tulaj;
    }
    public boolean f4_van2000utaniBMW() {
        boolean vane2000UtaniBNW =false;
        for (int i = 0; i < autok.size(); i++) {
            if (autok.get(i).getGyartEv()>2000){
                if (autok.get(i).getMarka().equals("BMW")){
                    vane2000UtaniBNW=true;

                }
            }
        }

        return vane2000UtaniBNW;
    }

    public List<Integer> f5_mindenAutoAra3Mfelett() {
        List<Integer> lista = new ArrayList<>();

        for (Auto a : autok) {
            if (a.getAr() > 3000000) {
                lista.add(a.getAr());
            }
        }

        return lista;
    }

    public int f6_TipusokSzama() {
        List<String> markaLista = new ArrayList<>();

        for (Auto a : autok) {
            if (!markaLista.contains(a.getMarka())) {//contains megnézi, hogy egy lista tartalmaz‑e egy adott elemet.
                markaLista.add(a.getMarka());
            }
        }

        return markaLista.size();
    }
    public int f6_TipusokSzamaHashSetel() {
        Set<String> markaSet = new HashSet<>();

        for (Auto a : autok) {
            if (a != null && a.getMarka() != null) {   // védekezés null ellen
                markaSet.add(a.getMarka());
            }
        }

        return markaSet.size();
    }


    public String f7_melyikTipusbolMennyi() {
        Map<String, Integer> melyikMennyi = new HashMap<>();

        for (Auto auto : autok) {
            String kulcs = auto.getMarka();
            if (kulcs == null) continue; // ha biztos nincs null, elhagyható

            if (melyikMennyi.containsKey(kulcs)) {
                melyikMennyi.put(kulcs, melyikMennyi.get(kulcs) + 1);
            } else {
                melyikMennyi.put(kulcs, 1);
            }
        }

        StringBuilder sb = new StringBuilder();
        melyikMennyi.keySet().stream().sorted().forEach(k -> {
            sb.append(k).append(": ").append(melyikMennyi.get(k)).append("\n");
        });

        return sb.toString().trim();
    }


}
