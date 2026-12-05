# Consegna 6 — La griglia per qualunque cosa

**Scadenza: domenica 29 novembre 2026, alle 23:59.** Conta com'è il repository a quell'ora: se i test automatici sono verdi, prendete un gettone (e, se è la vostra prima consegna verde, 10 crediti, da spendere alle aste). Dopo la scadenza il repository diventa pubblico e il codice va all'asta del giro 3, che si chiude martedì 1 dicembre alle 21:00: al laboratorio 3 (mercoledì 2 dicembre) chi lo compra ci costruirà sopra l'Ultimate Tris.

## Cosa c'è qui

- `src/griglia/Griglia.java` — la classe da completare: `Griglia<T>`, una griglia di righe × colonne caselle per qualunque tipo di valore (lezione 14). Ogni casella è vuota o contiene un valore di tipo `T`. I contratti sono scritti nei commenti; mancano i campi e i corpi dei metodi.
- `src/tris/` — il tris normale, già scritto, che usa la griglia: `Segno` (X e O) e `TrisDaTerminale`, una partita a due nel terminale. Quando la griglia funziona, si gioca: «Run» sopra `main`, poi riga e colonna di ogni mossa (per esempio `1 2` e Invio).
- `test/griglia/GrigliaTest.java` — i 47 test ufficiali. `lib` contiene JUnit; `.vscode` le impostazioni per VS Code; `.github` il file che fa partire i test su GitHub.

## A cosa servirà

All'Ultimate Tris (laboratorio 3): un tris grande fatto di nove tris piccoli. Con questa griglia si scrive così: ogni tris piccolo è una `Griglia<Segno>`, il tris grande è una `Griglia<Griglia<Segno>>`. Chi ha vinto un tris piccolo: `piccola.tris()`. La griglia non sa niente dei segni: va bene per qualunque `T`, anche per una griglia di griglie.

## Cosa dovete fare

Scrivete i campi e i corpi dei metodi di `Griglia`, seguendo i contratti scritti nei commenti. Potete aggiungere campi e metodi `private` di aiuto. Non cambiate le intestazioni dei metodi `public` (nome, parametri, tipo restituito) né quella della classe, e non toccate i test: i test ufficiali vengono comunque rimessi a ogni prova su GitHub. Non toccate nemmeno la cartella `.github`: se il file che fa partire i test viene cambiato, i test della consegna non contano.

Quello che vi serve, e a cosa fare attenzione:

- **Dove tenere le caselle.** Dentro una classe generica non si può scrivere `new T[…]` (lezione 14): usate una `List<T>`. Per esempio una lista di `righe * colonne` caselle, riga per riga, con `null` per le vuote (la casella `(r, c)` è in posizione `r * colonne + c`); oppure una lista di righe, ognuna una lista. Per riempire una lista di `null`: un `for` con `add(null)`. Per mettere un valore al posto di quello che c'è in una posizione: `lista.set(i, x)` (mette `x` in posizione `i`; serve a `metti` e a `svuota`). `ArrayList` è già importata.
- **Le liste che restituite** (`riga`, `colonna`, `linee`) sono nuove (lezione 4): se poi cambia la griglia, non cambiano; e chi le cambia non cambia la griglia. La lista va costruita copiando i valori, uno per uno: una lista che resta legata alle caselle della griglia non va bene, perché cambia con lei. Per `linee`, una lista di liste: `List<List<T>> tutte = new ArrayList<>();`, poi `tutte.add(riga(r))` e così via. Attenzione: `List.copyOf` non accetta `null` (lancia `NullPointerException`), e qui le caselle vuote sono `null`: costruite la lista con `new ArrayList<>()` e `add`.
- **Quando una linea è un tris.** Una linea è un tris se tutte le sue caselle sono piene e hanno valori uguali. Per esempio, la riga X, X, X è un tris; la riga «vuota», O, O non lo è. Se più linee sono un tris, conta la prima nell'ordine di `linee()`.
- **Uguali, non lo stesso.** I valori delle caselle si confrontano con `equals`, non con `==`: due stringhe con le stesse lettere possono essere due oggetti diversi. Tre test lo controllano: uno con le stringhe, uno con i numeri `Integer`, uno con valori che hanno `equals` ma non `hashCode` (il numero che usa un `HashSet` per trovare un oggetto). Per questo, non contate i valori diversi con un `HashSet`: confrontateli con `equals`. Ci torniamo alla lezione 15.
- **Le eccezioni** (lezione 7): una casella fuori dalla griglia, un `null` in `metti`, dimensioni minori di 1 nel costruttore: `IllegalArgumentException`, e la griglia non cambia. Sono promesse dei contratti, e i test le provano.

## Un ordine possibile

Prima i campi e il costruttore; poi `getRighe`, `getColonne`, `isDentro`; poi `get`, `metti`, `svuota`, `isVuota`, `isPiena`; poi `riga`, `colonna`, `linee`. Con questi, 37 test verdi su 47. Per ultimo `tris`, che usa `linee`: con `tris`, 47 su 47.

## Come si prova

**In VS Code** (lezione 5): barra **Testing**, il triangolo; il debugger funziona anche qui. Finché un metodo restituisce il valore provvisorio (`null`, `0`, `false`), i suoi test sono rossi: con il modello così com'è, 9 verdi e 38 rossi: è normale all'inizio. Quei 9 sono verdi anche senza codice: verde non vuol dire giusto (lezione 13).

**Su GitHub**: a ogni `git push` GitHub lancia i test; il risultato accanto all'ultimo commit e nella scheda **Actions**.

**Giocando**: `TrisDaTerminale`, con «Run».

## Come si consegna

Con git: `git add`, `git commit -m "…"`, `git push` (oppure Source Control in VS Code: messaggio, Commit, Sync Changes). Se git non funziona, dalla pagina web del repository: aprite il file, la matita in alto a destra («Edit this file»), incollate il codice, poi «Commit changes».

## L'invito

Il repository vi arriva con un invito di GitHub, per email (o dalla campanella delle notifiche su GitHub). Va accettato entro 7 giorni. Senza invito, scrivete al docente su Teams.
