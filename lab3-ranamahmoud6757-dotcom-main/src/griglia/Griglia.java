// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
// Consegna 6: la Griglia<T>. Scadenza: domenica 29 novembre 2026. Il pezzo mancante: i campi e i corpi dei metodi.
package griglia;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

/**
 * Una griglia di righe × colonne caselle, per qualunque tipo di valore T. Ogni casella è vuota o
 * contiene un valore (mai null). Le righe e le colonne si contano da 0, dall'alto e da sinistra.
 *
 * IL PEZZO MANCANTE: i campi e i corpi dei metodi segnati «scrivete qui». I contratti sono nei commenti.
 * Non cambiate le intestazioni dei metodi (nome, parametri, tipo restituito) né quella della classe.
 */
public class Griglia<T> implements Iterable<T> {
    // scrivete qui i campi che vi servono
    private final int righeGriglia;
    private final int colonneGriglia;
    private final List<T> griglia;


    /**
     * Una griglia con tutte le caselle vuote. Se righe < 1 o colonne < 1 lancia IllegalArgumentException.
     */
    public Griglia(int righe, int colonne) {
        if(righe < 1 || colonne < 1){
            throw new IllegalArgumentException("Valori inseriti non validi");
        }
        righeGriglia = righe;
        colonneGriglia = colonne;
        griglia = new ArrayList<>(righeGriglia*colonneGriglia);

        for(int i = 0; i < righeGriglia*colonneGriglia; i++) {
            griglia.add(null);
        }

    }

    /** Quante righe ha la griglia. */
    public int getRighe() {
        return righeGriglia;
    }

    /** Quante colonne ha la griglia. */
    public int getColonne() {
        return colonneGriglia; 
    }

    /** Vero se la casella (riga, colonna) è dentro la griglia. */
    public boolean isDentro(int riga, int colonna) {
        return riga >= 0 && riga < righeGriglia && colonna >= 0 && colonna < colonneGriglia; 
    }

    private int indice(int riga, int colonna) {
        if(!isDentro(riga, colonna)) {
            throw new IllegalArgumentException("Valori inseriti non validi");
        }
        return riga * colonneGriglia + colonna;
    }

    /** Il valore nella casella, null se è vuota. Se la casella è fuori lancia IllegalArgumentException. */
    public T get(int riga, int colonna) {
        return griglia.get(indice(riga, colonna)); 
    }

    /**
     * Mette valore nella casella, al posto di quello che c'era. Se la casella è fuori, o valore è null,
     * lancia IllegalArgumentException e non cambia niente.
     */
    public void metti(int riga, int colonna, T valore) {
        if (!isDentro(riga, colonna) || valore == null) {
            throw new IllegalArgumentException("I valori inseriti non sono validi");
        }
        griglia.set(indice(riga, colonna), valore);
    }

    /** Svuota la casella (se era già vuota non cambia niente). Se è fuori lancia IllegalArgumentException. */
    public void svuota(int riga, int colonna) {
        griglia.set(indice(riga, colonna), null);
    }

    /** Vero se la casella è vuota. Se è fuori lancia IllegalArgumentException. */
    public boolean isVuota(int riga, int colonna) {
        return get(riga, colonna) == null; 
    }

    /** Vero se nessuna casella è vuota. */
    public boolean isPiena() {
        for(int i = 0; i < righeGriglia; i++) {
            for (int j = 0; j < colonneGriglia; j++) {
                if(get(i, j) == null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * I valori della riga, da sinistra a destra, con null per le caselle vuote. È una lista nuova: se poi
     * cambia la griglia, la lista non cambia; e se la lista si lascia cambiare, cambiarla non cambia la
     * griglia. Se la riga è fuori lancia IllegalArgumentException.
     */
    public List<T> riga(int riga) {
        if (riga < 0 || riga >= righeGriglia) {
            throw new IllegalArgumentException("Valore inserito non valido");
        }
        List<T> f = new ArrayList<>();

        for(int c = 0; c < colonneGriglia; c++) {
            f.add(get(riga, c));
        }
        return f; 
    }

    /**
     * I valori della colonna, dall'alto in basso, con null per le caselle vuote. È una lista nuova, come
     * per riga. Se la colonna è fuori lancia IllegalArgumentException.
     */
    public List<T> colonna(int colonna) {
        if (colonna < 0 || colonna >= colonneGriglia) {
            throw new IllegalArgumentException("Valore inserito non valido");
        }
        List<T> f = new ArrayList<>();

        for(int r = 0; r < righeGriglia; r++) {
            f.add(get(r, colonna));
        }
        return f; 
    }

    /**
     * Tutte le linee della griglia, ognuna una lista nuova come per riga (con null per le caselle vuote):
     * prima le righe (dalla 0), poi le colonne (dalla 0); se la griglia è quadrata, poi la diagonale da (0, 0) a
     * (righe - 1, colonne - 1) e quella da (0, colonne - 1) a (righe - 1, 0).
     */
    public List<List<T>> linee() {
        List<List<T>> gg = new ArrayList<>();

        for(int r=0; r<righeGriglia; r++) {
            gg.add(riga(r));
        }
        for(int c=0; c<colonneGriglia; c++) {
            gg.add(colonna(c));
        }
        if(righeGriglia == colonneGriglia) {
            List<T> diagonale1 = new ArrayList<>();
            List<T> diagonale2 = new ArrayList<>();
            for(int i=0; i<righeGriglia; i++) {
                diagonale1.add(get(i,i));
                diagonale2.add(get(i, righeGriglia-1-i));
            }
            gg.add(diagonale1);
            gg.add(diagonale2);
        }
        return gg; // scrivete qui
    }

    /**
     * Il tris: guarda le linee nell'ordine di linee() e restituisce il valore della prima linea piena di valori
     * uguali (equals): ogni casella della linea è piena, e il suo valore è uguale a quello della prima casella.
     * Se nessuna linea è così, restituisce null.
     * Promette: non cambia la griglia.
     * Esempio: in una Griglia<Segno>, tris() è il segno che ha fatto tris, o null se nessuno l'ha fatto.
     */
    public T tris() {
        List<List<T>> tutte = linee();
        for (int i = 0; i < tutte.size(); i++) {
            List<T> linea = tutte.get(i);
            T primo = linea.get(0);
            if (primo != null) {
                boolean uguali = true;
                for (int j = 1; j < linea.size(); j++) {
                    if (linea.get(j) == null || !primo.equals(linea.get(j))) {
                        uguali = false;
                    }
                }
                if (uguali) {
                    return primo;
                }
            }
        }
        return null; 
    }


    /** La griglia riga per riga, con un punto per le caselle vuote e i valori scritti con il loro toString. */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (int r = 0; r < getRighe(); r++) {
            for (int c = 0; c < getColonne(); c++) {
                T x = get(r, c);
                s.append(c == 0 ? "" : " ").append(x == null ? "." : x.toString());
            }
            s.append("\n");
        }
        
        return s.toString();
    }

    @Override
public Iterator<T> iterator() {
    List<T> valori = new ArrayList<>();

    for (T valore : griglia) {
        if (valore != null) {
            valori.add(valore);
        }
    }

    return valori.iterator();
}

            }
            