package Zahlen;

public class nZahlen {

    public static int maximaleZahl(int[] Zahlen) {
        int max = 0;
        for (int zahl : Zahlen) {
            if (zahl > max) {
                max = zahl;
            }
        }
        return max;
    }

    public static int minimaleZahl(int[] Zahlen) {
        int min = Integer.MAX_VALUE;
        for (int zahl : Zahlen) {
            if (zahl < min) {
                min = zahl;
            }
        }
        return min;
    }

    public static int maximaleSumme(int[] Zahlen) {
        int summe = 0;
        int min = minimaleZahl(Zahlen);
        for (int zahl : Zahlen) {
            summe += zahl;
        }
        return summe - min;
    }

    public static int minimaleSumme(int[] Zahlen) {
        int summe = 0;
        int max = maximaleZahl(Zahlen);
        for (int zahl : Zahlen) {
            summe += zahl;
        }
        return summe - max;
    }
}
