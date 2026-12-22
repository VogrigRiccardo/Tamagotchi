import java.util.Random;
import java.util.Scanner;
public class GiocoTris {
    public static String gioca(Scanner scanner) {
        char[][] griglia = new char[3][3];
        char num = '1';
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                griglia[i][j] = num++;
            }
        }
        char giocatoreCorrente = 'X';
        boolean partitaInCorso = true;
        Random rand = new Random();
        System.out.println("\n=== TRIS CONTRO IL TAMAGOTCHI ===");
        while (partitaInCorso) {
            stampaGriglia(griglia);
            if (giocatoreCorrente == 'X') {
                System.out.print("Tuo turno (X). Inserisci un numero (1-9): ");
                String input = scanner.nextLine().trim();
                int mossa;
                try {
                    mossa = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Errore: inserisci un numero valido!");
                    continue;
                }
                if (!mossaValida(griglia, mossa)) {
                    System.out.println("Mossa non valida! La casella è occupata o inesistente. Riprova.");
                    continue;
                }
                eseguiMossa(griglia, mossa, giocatoreCorrente);
            } else {
                System.out.println("Turno del Tamagotchi (O)...");
                int mossa;
                do {
                    mossa = rand.nextInt(9) + 1;
                } while (!mossaValida(griglia, mossa));   
                eseguiMossa(griglia, mossa, giocatoreCorrente);
                System.out.println("Il Tamagotchi ha scelto la casella: " + mossa);
            }
            if (controllaVittoria(griglia, giocatoreCorrente)) {
                stampaGriglia(griglia);
                if (giocatoreCorrente == 'X') {
                    return "OOOOOOH Daje hai vinto.";
                } else {
                    return "Il Tamagotchi ti ha umiliato a Tris!Mo' dovevi farglie er cucchiaio.";
                }
            } else if (controllaPareggio(griglia)) {
                stampaGriglia(griglia);
                return "Aoh , avete proprio pareggiato.";
            }
            giocatoreCorrente = (giocatoreCorrente == 'X') ? 'O' : 'X';
        }
        return "";
    }
    private static void stampaGriglia(char[][] griglia) {
        System.out.println("\n---|---|---");
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + griglia[i][0] + " | " + griglia[i][1] + " | " + griglia[i][2]);
            System.out.println("---|---|---");
        }
        System.out.println();
    }
    private static boolean mossaValida(char[][] griglia, int mossa) {
        if (mossa < 1 || mossa > 9) return false;
        int r = (mossa - 1) / 3;
        int c = (mossa - 1) % 3;
        return griglia[r][c] != 'X' && griglia[r][c] != 'O';
    }
    private static void eseguiMossa(char[][] griglia, int mossa, char giocatore) {
        int r = (mossa - 1) / 3;
        int c = (mossa - 1) % 3;
        griglia[r][c] = giocatore;
    }
    private static boolean controllaVittoria(char[][] griglia, char g) {
        for (int i = 0; i < 3; i++) {
            if ((griglia[i][0] == g && griglia[i][1] == g && griglia[i][2] == g) ||
                (griglia[0][i] == g && griglia[1][i] == g && griglia[2][i] == g)) {
                return true;
            }
        }
        return (griglia[0][0] == g && griglia[1][1] == g && griglia[2][2] == g) ||
               (griglia[0][2] == g && griglia[1][1] == g && griglia[2][0] == g);
    }
    private static boolean controllaPareggio(char[][] griglia) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (griglia[i][j] != 'X' && griglia[i][j] != 'O'){
                    return false;
                }
            }
        }
        return true;
    }
}