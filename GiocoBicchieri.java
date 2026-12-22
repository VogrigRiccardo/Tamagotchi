import java.util.Scanner;
public class GiocoBicchieri {
    public static String gioca(Scanner scanner) {
        System.out.println("\n=== IL GIOCO DEI BICCHIERI ===");
        System.out.println("Indovina dove si trova la pallina! (Devi indovinare almeno 2 volte su 3)");
        int vittorie = 0;
        String[] posizioni = {"", "Sinistra", "Centro", "Destra"};
        for (int i = 1; i <= 3; i++) {
            System.out.println("\nRound " + i + " di 3:");
            System.out.println("Dove credi che sia la pallina?");
            System.out.println("1. Sinistra");
            System.out.println("2. Centro");
            System.out.println("3. Destra");
            int sceltaUtente = -1;
            while (sceltaUtente < 1 || sceltaUtente > 3) {
                System.out.print("Fai la tua scelta (1-3): ");
                String input = scanner.nextLine().trim();
                try {
                    sceltaUtente = Integer.parseInt(input);
                    if(sceltaUtente < 1 || sceltaUtente > 3) {
                        System.out.println("Errore: devi scegliere 1, 2 o 3.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Errore: inserisci un numero valido.");
                }
            }
            int pallina = (int)(Math.random() * 3) + 1;
            System.out.println("La pallina era a... " + posizioni[pallina] + "!");   
            if (sceltaUtente == pallina) {
                System.out.println("Corretto! Hai indovinato.");
                vittorie++;
            } else {
                System.out.println("Sbagliato! Pirla...");
            }
        }
        System.out.println("\nRisultato finale: " + vittorie + " su 3.");
        
        if (vittorie >= 2) {
            return "Hai VINTO al gioco dei bicchieri!Tranquillo è solo fortuna.";
        } else {
            return "Hai PERSO ai bicchieri.Fai proprio schifo.";
        }
    }
}