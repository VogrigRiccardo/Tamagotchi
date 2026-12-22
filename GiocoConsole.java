import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class GiocoConsole implements Interattivo, Minigiochi {
    private Scanner t = new Scanner(System.in);
    private static final String PERCORSO_FILE = "tamagotchi_salvataggi.csv";
    public void avviaGioco() {
        SalvatoreGioco salvatore = new SalvatoreGioco();
        List<TamagotchiBase> lista = new ArrayList<>();
        mostraMessaggio("=== BENVENUTO NEL TAMAGOTCHI ===");
        boolean programmaAttivo = true;
        while (programmaAttivo) {
            mostraMenuPrincipale(lista.isEmpty());
            int sceltaPrincipale = chiediSceltaPrincipale();
            switch (sceltaPrincipale) {
                case 1:
                    TamagotchiBase nuovo = sceltaAnimale();
                    lista.add(nuovo);
                    mostraMessaggio(nuovo.getNome_Tamagotchi() + " è stato aggiunto alla lista!");
                    break;
                case 2:
                    if (lista.isEmpty()) {
                        mostraMessaggio("Opzione non disponibile! La lista è vuota: crea prima un Tamagotchi.");
                    } else {
                        int indice = selezionaDaLista(lista);
                        if (indice != -1) {
                            TamagotchiBase animale = lista.get(indice);
                            eseguiPartita(animale, lista);
                        }
                    }
                    break;
                case 3:
                    if (salvatore.salvaPartita(lista, PERCORSO_FILE)) {
                        mostraMessaggio("Partita salvata con successo sul file!");
                    } else {
                        mostraMessaggio("Errore: Impossibile salvare la partita.");
                    }
                    break;
                case 4:
                    List<TamagotchiBase> listaCaricata = salvatore.caricaPartita(PERCORSO_FILE);
                    if (!listaCaricata.isEmpty()) {
                        lista = listaCaricata;
                        mostraMessaggio("Partita caricata con successo! Trovati " + lista.size() + " Tamagotchi.");
                    } else {
                        mostraMessaggio("Errore: Nessun salvataggio trovato o il file è vuoto.");
                    }
                    break;
                case 5:
                    mostraMessaggio("Stai uscendo dal gioco... Torna presto!");
                    programmaAttivo = false;
                    break;
                default:
                    mostraMessaggio("Opzione non valida! Scegli un numero tra 1 e 5.");
                    break;
            }
        }
    }
    private void eseguiPartita(TamagotchiBase animale, List<TamagotchiBase> lista) {
        boolean inGioco = true;
        boolean primoCiclo = true;
        while (inGioco && animale.getVivo()) {
            String aggiornamenti = animale.aggiornaStatoTempo();
            mostraMessaggio(aggiornamenti);
            if (aggiornamenti.contains("*** EVOLUZIONE!")) {
                Disegna.disegna(animale);
            }
            if (!animale.getVivo()){
                break;
            }
            if (primoCiclo) {
                Disegna.disegna(animale);
                primoCiclo = false;
            }
            mostraMenu();
            char azione = chiediAzione();
            switch (azione) {
                case 'S': case 's':
                    mostraStato(animale.getStatoStr());
                    break;
                case 'C': case 'c':
                    animale.setFelicita(Math.min(TamagotchiBase.VALORE_MASSIMO, animale.getFelicita() + 10));
                    mostraMessaggio("Hai coccolato " + animale.getNome_Tamagotchi() + "! Felicità attuale: " + animale.getFelicita());
                    break;
                case 'M': case 'm':
                    mostraMessaggio(animale.mangia());
                    break;
                case 'G': case 'g':
                    mostraMessaggio(animale.gioco());
                    break;
                case 'T': case 't':
                    if (animale.getEnergia() >= 15) {
                        String risultato = Tris();
                        mostraMessaggio(risultato);
                        animale.setFelicita(Math.min(TamagotchiBase.VALORE_MASSIMO, animale.getFelicita() + 25));
                        animale.setEnergia(Math.max(TamagotchiBase.VALORE_MINIMO, animale.getEnergia() - 15));
                    } else {
                        mostraMessaggio(animale.getNome_Tamagotchi() + " è troppo stanco per il Tris!");
                    }
                    break;
                case 'B': case 'b':
                    if (animale.getEnergia() >= 10) {
                        String risultato = Bicchieri();
                        mostraMessaggio(risultato);
                        animale.setFelicita(Math.min(TamagotchiBase.VALORE_MASSIMO, animale.getFelicita() + 15));
                        animale.setEnergia(Math.max(TamagotchiBase.VALORE_MINIMO, animale.getEnergia() - 10));
                    } else {
                        mostraMessaggio(animale.getNome_Tamagotchi() + " ha troppo sonno per seguire il gioco dei bicchieri!");
                    }
                    break;
                case 'L': case 'l':
                    if (animale.getEnergia() >= 5) {
                        String risultato = Dadi();
                        mostraMessaggio(risultato);
                        animale.setFelicita(Math.min(TamagotchiBase.VALORE_MASSIMO, animale.getFelicita() + 10));
                        animale.setEnergia(Math.max(TamagotchiBase.VALORE_MINIMO, animale.getEnergia() - 5));
                    } else {
                        mostraMessaggio(animale.getNome_Tamagotchi() + " non ha nemmeno la forza di lanciare i dadi.");
                    }
                    break;
                case 'D': case 'd':
                    mostraMessaggio(animale.dormire());
                    break;
                case 'E': case 'e':
                    mostraMessaggio("Stai tornando al menu principale...");
                    inGioco = false;
                    break;
                default:
                    mostraMessaggio("Opzione non valida!");
                    break;
            }
        }
        if (!animale.getVivo()) {
            mostraMessaggio(animale.getNome_Tamagotchi() + " ci ha lasciati. Game Over.");
            lista.remove(animale);
        }
    }
    @Override
    public void mostraMenuPrincipale(boolean listaVuota) {
        System.out.println("\n=== MENU PRINCIPALE ===");
        System.out.println("1. Crea un nuovo Tamagotchi");
        if (listaVuota) {
            System.out.println("2. Seleziona un Tamagotchi con cui giocare (non disponibile: lista vuota)");
        } else {
            System.out.println("2. Seleziona un Tamagotchi con cui giocare");
        }
        System.out.println("3. Salva la partita in corso");
        System.out.println("4. Carica la partita salvata");
        System.out.println("5. Smetti di giocare");
    }
    @Override
    public int chiediSceltaPrincipale() {
        System.out.print("Scegli un'opzione: ");
        String input = t.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    @Override
    public int selezionaDaLista(List<TamagotchiBase> lista) {
        if (lista == null || lista.isEmpty()) {
            return -1;
        }
        int scelta = -1;
        do {
            System.out.println("\n=== I TUOI TAMAGOTCHI ===");
            for (int i = 0; i < lista.size(); i++) {
                TamagotchiBase animale = lista.get(i);
                String specie = animale.getClass().getSimpleName().replace("Tamagotchi", "");
                System.out.println((i + 1) + ". " + animale.getNome_Tamagotchi() + " (" + specie + ")");
            }
            System.out.println("0. Torna al menu principale");
            System.out.print("Con quale Tamagotchi vuoi giocare? ");

            String input = t.nextLine().trim();
            try {
                scelta = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                scelta = -1;
            }
            if (scelta == 0) return -1;
            if (scelta < 1 || scelta > lista.size()) {
                System.out.println("Scelta non valida! Inserisci un numero tra 0 e " + lista.size() + ".");
                scelta = -1;
            }
        } while (scelta == -1);
        return scelta - 1;
    }
    @Override
    public TamagotchiBase sceltaAnimale() {
        String nome = chiediNome();
        TamagotchiBase animale = null;
        do {
            int sceltaTipo = chiediSpecie();
            switch (sceltaTipo) {
                case 1: animale = new TamagotchiGatto(nome, 0, 50, 100, 50, true); break;
                case 2: animale = new TamagotchiCane(nome, 0, 50, 100, 50, true); break;
                case 3: animale = new TamagotchiDrago(nome, 0, 50, 100, 50, true); break;
                default: System.out.println("Scelta non valida! Seleziona 1, 2 o 3."); break;
            }
        } while (animale == null);
        Disegna.disegna(animale);
        return animale;
    }
    @Override
    public String chiediNome() {
        String nome;
        boolean valido;
        do {
            System.out.print("\nCome vuoi chiamare il tuo amichetto (solo lettere): ");
            nome = t.nextLine().trim();
            if (nome.isEmpty()) {
                System.out.println("Il nome non puo' essere vuoto!");
                valido = false;
            } else {
                valido = true;
                for (int i = 0; i < nome.length(); i++) {
                    char c = nome.charAt(i);
                    boolean isMaiuscola = (c >= 'A' && c <= 'Z');
                    boolean isMinuscola = (c >= 'a' && c <= 'z');
                    boolean isSpazio = (c == ' ');
                    boolean isAccentata = (c >= 192 && c <= 255 && c != 215 && c != 247);
                    if (!isMaiuscola && !isMinuscola && !isSpazio && !isAccentata) {
                        valido = false;
                        break;
                    }
                }
                if (!valido) System.out.println("Errore: il nome puo' contenere solo lettere! Riprova.");
            }
        } while (!valido);
        return nome;
    }
    @Override
    public int chiediSpecie() {
        System.out.println("\n=== SELEZIONE TAMAGOTCHI ===");
        System.out.println("1. Gatto");
        System.out.println("2. Cane");
        System.out.println("3. Drago");
        System.out.print("Quale Tamagotchi vuoi scegliere? ");
        String input = t.nextLine().trim();
        try { return Integer.parseInt(input); }
        catch (NumberFormatException e) { return -1; }
    }
    @Override
    public void mostraMenu() {
        System.out.println("\n--- TAMAGOTCHI ---");
        System.out.println(" Visualizza Stato    (S)");
        System.out.println(" Coccola             (C)");
        System.out.println(" Dagli da mangiare   (M)");
        System.out.println(" Gioca con lui       (G)");
        System.out.println(" Minigioco Tris      (T)");
        System.out.println(" Minigioco Bicchieri (B)");
        System.out.println(" Minigioco Dadi      (L)");
        System.out.println(" Fallo dormire       (D)");
        System.out.println(" Torna al menu       (E)");
    }
    @Override
    public char chiediAzione() {
        System.out.print("\nCosa vuoi fare: ");
        String input = t.nextLine();
        if (input.length() > 0) return input.charAt(0);
        return ' ';
    }
    @Override
    public void mostraMessaggio(String msg) {
        if (msg != null && !msg.isEmpty()) System.out.println(msg);
    }
    @Override
    public void mostraStato(String stato) {
        System.out.println(stato);
    }
    @Override
    public String Tris() {
        return GiocoTris.gioca(this.t);
    }
    @Override
    public String Bicchieri() {
        return GiocoBicchieri.gioca(this.t);
    }
    @Override
    public String Dadi() {
        return GiocoDadi.gioca(this.t);
    }
}