package Zahlen;

public class nZahlen {

    public static int maximaleZahl(int[] Zahlen) {
        int max = 0;
        for (int i = 0; i < Zahlen.length; i++) {
            if (Zahlen[i] > max) {
                max = Zahlen[i];
            }
        }
        return max;
    }

    public static int mainimaleZahl(int[] Zahlen) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < Zahlen.length; i++) {
            if (Zahlen[i] < min) {
                min = Zahlen[i];
            }
        }
        return min;
    }

}
