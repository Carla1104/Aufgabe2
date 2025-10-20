import Zahlen.nZahlen;

import static Zahlen.nZahlen.mainimaleZahl;
import static Zahlen.nZahlen.maximaleZahl;

void main() {
    int[] zahlen = {4, 8, 3, 10, 17};

    System.out.println("Maximale Zahl: " + maximaleZahl(zahlen));
    System.out.println("Minimale Zahl: " + mainimaleZahl(zahlen));
}