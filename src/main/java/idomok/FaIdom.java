package idomok;

public abstract class FaIdom {
    private static double fajsuly = 0.8;

    public static double getFajsuly() {
        return 0;
    }

    public abstract double terfogat();

    public double suly() {
        return terfogat() * fajsuly;
    }

    @Override
    public String toString() {
        return "FaIdom{}";
    }
}
