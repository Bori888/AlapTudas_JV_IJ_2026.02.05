package hu.szamalk;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AutokSzama {

    private List<Auto> autok;
    private File fajl = new File("adatok.csv");

    public AutokSzama() {
        autok = new ArrayList<>();
    }

    public void beolvas() {
        try (Scanner scanner = new Scanner(fajl)) {

            if (scanner.hasNextLine()) {
                scanner.nextLine(); // fejléc átugrása
            }

            while (scanner.hasNextLine()) {
                String sor = scanner.nextLine().trim();
                if (!sor.isEmpty()) {
                    String[] adatok = sor.split(";");

                    Auto auto = new Auto(
                            adatok[0],
                            adatok[1],
                            Integer.parseInt(adatok[2]),
                            Integer.parseInt(adatok[3])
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

    public static void main(String[] args) {
        AutokSzama szamlalo = new AutokSzama();
        szamlalo.beolvas();
        System.out.println("Autók száma: " + szamlalo.getAutokDB());
    }
}
