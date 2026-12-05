// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;   // vi servirà

/**
 * Una partita di Ultimate Tris: nove tris piccoli dentro un tris grande, 3 × 3.
 * Una casella si indica con quattro numeri da 0 a 2: rigaGrande e colonnaGrande dicono il tris
 * piccolo, riga e colonna la casella dentro il tris piccolo (dall'alto e da sinistra).
 *
 * Le regole:
 * 1. Comincia X; poi si gioca a turno. Si gioca in una casella vuota.
 * 2. La casella in cui si gioca manda l'altro nel tris piccolo nella stessa posizione: chi gioca
 *    nella casella (riga, colonna) di un tris piccolo manda l'avversario nel tris piccolo
 *    (riga, colonna) del tris grande. Alla prima mossa si gioca dove si vuole.
 * 3. Un tris piccolo lo vince chi ci fa tris per primo; da quel momento lì non si gioca più.
 *    Un tris piccolo pieno senza tris non lo vince nessuno.
 * 4. Se il tris piccolo dove si è mandati è già vinto o pieno, si gioca in qualunque tris piccolo
 *    non vinto e non pieno.
 * 5. Vince la partita chi vince tre tris piccoli in fila (riga, colonna o diagonale del tris grande):
 *    lì la partita finisce, e non si gioca più.
 *    Se non resta nessuna mossa possibile e nessuno ha vinto, la partita finisce pari.
 */
public class UltimateTris {
    private final Griglia<Griglia<Segno>> grigliaGrande;
    private final Griglia<Segno> vincitori;
    private Segno turno;
    private int rigaMandata;
    private int colonnaMandata;
    // scrivete qui i campi che vi servono: le caselle in una Griglia (un tris piccolo è una
    // Griglia<Segno>, il tris grande una Griglia<Griglia<Segno>>), di chi è il turno, dove si è mandati

    /** Una partita nuova: tutte le caselle vuote, tocca a X, si gioca dove si vuole. */
    public UltimateTris() {
       grigliaGrande = new Griglia<>(3, 3);
       vincitori = new Griglia<>(3, 3);
       turno = Segno.X;
       rigaMandata = -1;
       colonnaMandata = -1;

       for (int r = 0; r < 3; r++) {
          for (int c = 0; c < 3; c++) {
              grigliaGrande.metti(r, c, new Griglia<Segno>(3, 3));
          }
        }
    }
  


    /** Chi deve giocare adesso: X o O. */
    public Segno getTurno() {
        return turno;
    }

    /** Il segno nella casella, o null se è vuota. Se uno dei numeri non è fra 0 e 2 lancia IllegalArgumentException. */
    public Segno get(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        if (!dentro(rigaGrande, colonnaGrande) || !dentro(riga, colonna)) {
            throw new IllegalArgumentException();
        }
        return grigliaGrande.get(rigaGrande, colonnaGrande).get(riga, colonna);
    }

    /** Chi ha vinto il tris piccolo (rigaGrande, colonnaGrande), o null se non l'ha vinto nessuno. Se fuori, IllegalArgumentException. */
    public Segno getVincitore(int rigaGrande, int colonnaGrande) {
        if (!dentro(rigaGrande, colonnaGrande)) {
            throw new IllegalArgumentException();
        }
        return grigliaGrande.get(rigaGrande, colonnaGrande).tris();
        
    }

    /** Chi ha vinto la partita, o null se non l'ha vinta nessuno (ancora, o perché è finita pari). */
    public Segno getVincitore() {
        return vincitori.tris();
    }

    /** Vero se la partita è finita: qualcuno l'ha vinta, o non resta nessuna mossa possibile. */
    public boolean isFinita() {
        if (getVincitore() != null) {
            return true;
        }
        for (int r = 0; r < 3; r++) {
             for (int c = 0; c < 3; c++) {
                 Griglia<Segno> piccola = grigliaGrande.get(r, c);

                if (getVincitore(r, c) == null && !piena(piccola)) {
                   return false;
                }
             }
        }

return true;
    }

    /**
     * Vero se chi ha il turno può giocare in quella casella, secondo le regole: i numeri fra 0 e 2,
     * la partita non finita, la casella vuota, il tris piccolo non vinto, e quello dove si è mandati
     * (o uno qualunque non vinto e non pieno, se quello dove si è mandati è vinto o pieno).
     */
    public boolean isValida(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        if (!dentro(rigaGrande, colonnaGrande)
                || !dentro(riga, colonna)
                || isFinita()) {
            return false;
                }
                Griglia<Segno> piccola = grigliaGrande.get(rigaGrande, colonnaGrande);
                if (getVincitore(rigaGrande, colonnaGrande) != null
        || piena(piccola)
        || piccola.get(riga, colonna) != null) {
    return false;
}
            if (rigaMandata == -1) {
            return true;
            }

            Griglia<Segno> mandata = grigliaGrande.get(rigaMandata, colonnaMandata);

           if (getVincitore(rigaMandata, colonnaMandata) != null
             || piena(mandata)) {
    return true;
}

return rigaGrande == rigaMandata
        && colonnaGrande == colonnaMandata;
        
    }

    /**
     * Mette il segno di chi ha il turno nella casella, e passa il turno all'altro.
     * Se la mossa non è valida (isValida è falso) lancia IllegalArgumentException, e la partita non cambia.
     */
    public void gioca(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        if (!isValida(rigaGrande, colonnaGrande, riga, colonna)) {
    throw new IllegalArgumentException();
}

Griglia<Segno> piccola = grigliaGrande.get(rigaGrande, colonnaGrande);
piccola.metti(riga, colonna, turno);

Segno vincitorePiccolo = piccola.tris();
if (vincitorePiccolo != null) {
    vincitori.metti(rigaGrande, colonnaGrande, vincitorePiccolo);
}

rigaMandata = riga;
colonnaMandata = colonna;

if (turno == Segno.X) {
    turno = Segno.O;
} else {
    turno = Segno.X;
}
    }
private boolean dentro(int riga, int colonna) {
    return riga >= 0 && riga < 3
            && colonna >= 0 && colonna < 3;
}
private boolean piena(Griglia<Segno> griglia) {
    for (int r = 0; r < 3; r++) {
        for (int c = 0; c < 3; c++) {
            if (griglia.get(r, c) == null) {
                return false;
            }
        }
    }

    return true;
}
}
