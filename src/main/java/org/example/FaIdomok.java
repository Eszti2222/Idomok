package org.example;

import idomok.FaIdom;
import idomok.Gomb;
import idomok.Hasab;

import java.util.ArrayList;
import java.util.List;

public class FaIdomok {

    private List<FaIdom> idomok;

    public FaIdomok() {
        idomok = new ArrayList<>();
        idomok.add(new Gomb(3));
        idomok.add(new Gomb(5));
        idomok.add(new Hasab(2, 3, 4));
        idomok.add(new Hasab(3, 3, 3));
    }

    public double osszSuly() {
        double osszSuly = 0;
        for (FaIdom f : idomok) {
            osszSuly += f.suly();
        }
        return osszSuly;
    }

    public double osszGombSuly() {
        double osszGombSuly = 0;
        for (FaIdom f : idomok) {
            if (f instanceof Gomb) {
                osszGombSuly += f.suly();
            }
        }
        return osszGombSuly;
    }

    public FaIdom minV() {
        FaIdom min = idomok.get(0);
        for (FaIdom f : idomok) {
            if (f.terfogat() < min.terfogat()) {
                min = f;
            }
        }
        return min;
    }

    public FaIdom maxV() {
        FaIdom max = idomok.get(0);
        for (FaIdom f : idomok) {
            if (f.terfogat() > max.terfogat()) {
                max = f;
            }
        }
        return max;
    }

    public void run() {
        System.out.println("Összsúly: " + osszSuly());
        System.out.println("Gömbök összsúlya: " + osszGombSuly());
        System.out.println("Legkisebb térfogat: " + minV());
        System.out.println("Legnagyobb térfogat: " + maxV());
    }

}
