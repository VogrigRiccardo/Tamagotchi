import java.util.Scanner;
public class GiocoDadi {
    public static String gioca(Scanner scanner) {
        System.out.println("\n=== IL GIOCO DEI DADI ===");
        System.out.println("Premi INVIO per lanciare il tuo paio di dadi...");
        scanner.nextLine();
        int tiroUtente = (int)(Math.random() * 12) + 1;
        System.out.println("Hai ottenuto un totale di: " + tiroUtente);
        System.out.println("Ora tocca al Tamagotchi...");
        scanner.nextLine();
        int tiroTamagotchi = (int)(Math.random() * 12) + 1;
        System.out.println(" Il Tamagotchi ha ottenuto un totale di: " + tiroTamagotchi);
        System.out.println();
        if (tiroUtente > tiroTamagotchi) {
            return "Hai VINTO! Il tuo lancio di " + tiroUtente + " supera quello del Tamagotchi di " + tiroTamagotchi + " , ti è andata bene.";
        } else if (tiroUtente < tiroTamagotchi) {
            return "Hai PERSO! Il Tamagotchi ha fatto il tiro fortunato vincendo con " + tiroTamagotchi + " contro " + tiroUtente + " , sei davvero incapace.";
        } else {
            return "PAREGGIO! Entrambi avete ottenuto " + tiroUtente + " , bah chissà qual'è la probabilità che accada.";
        }
    }
}