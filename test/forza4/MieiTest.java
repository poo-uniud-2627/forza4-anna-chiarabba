// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

    // Perché: un codice che non da il primo turno a ROSSO sbaglia la regola 1
    @Test
    void cominciaRosso() {
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
    }

    // Perché: un codice che conta tutti i dischi dello stesso colore sulla riga senza verificare che siano continui sbaglia
    @Test
    void quattroDischiNonContinuiNonBastano() {
        Forza4 p = giocaTutte(new int[] {0, 2, 1, 6, 3, 6, 4});
        assertFalse(p.isFinita());
        assertNull(p.getVincitore());
        assertEquals(Disco.GIALLO, p.getTurno());
    }

    // Perché: un codice che nel conteggio orizzontale (quanti dischi ci sono su una riga) sbaglia i limiti a destra (colonne 3-6) non vede la vittoria
    @Test
    void vinceInOrizzontaleSulLatoDestro() {
        Forza4 p = giocaTutte(new int[] {3, 3, 4, 4, 5, 5, 6});
        assertEquals(Disco.ROSSO, p.getVincitore());
        assertTrue(p.isFinita());
        assertNull(p.getTurno());
    }

    // Perché: un codice che cambia il turno (o mette un disco) prima di controllare la validità lascia la partita modificata dopo l'eccezione, e viola "la partita non cambia".
    @Test
    void mossaNonValidaAPartitaIniziataNonCambiaNiente() {
        Forza4 p = giocaTutte(new int[] {0, 1, 2});
        assertThrows(IllegalArgumentException.class, () -> p.gioca(7));
        assertThrows(IllegalArgumentException.class, () -> p.gioca(-1));
        assertEquals(Disco.GIALLO, p.getTurno());
        int dischi = 0;
        for (int r = 0; r < Forza4.RIGHE; r++) {
            for (int c = 0; c < Forza4.COLONNE; c++) {
                if (p.get(r, c) != null) {
                    dischi++;
                }
            }
        }
        assertEquals(3, dischi);
    }

    // Perché: un codice che assegna sempre ROSSO come vincitore, o non riconosce la diagonale quando l'ultimo disco è in cima
    @Test
    void vinceGialloInDiagonale() {
        Forza4 p = giocaTutte(new int[] {1, 0, 2, 1, 2, 3, 3, 2, 3, 3});
        assertEquals(Disco.GIALLO, p.getVincitore());
        assertTrue(p.isFinita());
        assertNull(p.getTurno());
    }

}
