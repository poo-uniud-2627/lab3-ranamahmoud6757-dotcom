// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;
import java.util.Scanner;

/** Il tris normale, per due persone, nel terminale: funziona quando la Griglia è scritta. */
public class TrisDaTerminale {
    public static void main(String[] args) {
        Griglia<Segno> griglia = new Griglia<>(3, 3);
        Scanner tastiera = new Scanner(System.in);
        Segno tocca = Segno.X;
        while (griglia.tris() == null && !griglia.isPiena()) {
            System.out.print(griglia);
            System.out.print("Tocca a " + tocca + ": riga e colonna, da 0 a 2 (per esempio 1 2): ");
            int riga = tastiera.nextInt();
            int colonna = tastiera.nextInt();
            if (!griglia.isDentro(riga, colonna) || !griglia.isVuota(riga, colonna)) {
                System.out.println("Casella fuori o già piena: di nuovo.");
                continue;
            }
            griglia.metti(riga, colonna, tocca);
            tocca = tocca.altro();
        }
        System.out.print(griglia);
        Segno vincitore = griglia.tris();
        System.out.println(vincitore == null ? "Pareggio." : "Ha vinto " + vincitore + ".");
    }
}
