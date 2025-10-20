import static Zahlen.nZahlen.*;

void main() {
    int[] zahlen = {4, 8, 3, 10, 17};

    System.out.println("Maximale Zahl: " + maximaleZahl(zahlen));
    System.out.println("Minimale Zahl: " + minimaleZahl(zahlen));
    System.out.println("Maximale Summe: " + maximaleSumme(zahlen));
    System.out.println("Minimale Summe: " + minimaleSumme(zahlen));
}