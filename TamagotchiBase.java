import java.time.LocalTime;
import java.time.Duration;
public abstract class TamagotchiBase implements Salvabile {
    private int fame, eta, felicita, energia;
    private String nome;
    private boolean vivo;
    private int etaMassima;
    private LocalTime ultimoAggiornamento;
    private int secondiEta = 0;
    private int secondiFame = 0;
    private int avvisiFame = 0;
    private static final int SECONDI_PER_ANNO = 5;
    private static final int SECONDI_PER_FAME = 1000000;
    static final int VALORE_MASSIMO = 100;
    static final int VALORE_MINIMO = 0;
    public TamagotchiBase(String nome, int eta, int felicita, int energia, int fame, boolean vivo, int etaMassima) {
        setNome_Tamagotchi(nome);
        this.eta = eta;
        this.felicita = felicita;
        this.energia = energia;
        this.fame = fame;
        this.vivo = vivo;
        this.etaMassima = etaMassima;
        this.ultimoAggiornamento = LocalTime.now();
    }
    public String getStadioEvolutivo() {
        int primoStadio = etaMassima / 3;
        int secondoStadio = (etaMassima * 2) / 3;
        if (eta < primoStadio) {
            return "Giovane";
        } else if (eta < secondoStadio) {
            return "Adulto";
        } else {
            return "Vecchio";
        }
    }
    public String aggiornaStatoTempo() {
        if (!vivo) return "";
        LocalTime oraAttuale = LocalTime.now();
        int secondi = (int) Duration.between(ultimoAggiornamento, oraAttuale).getSeconds();
        if (secondi <= 0){
             return "";
        }
        ultimoAggiornamento = oraAttuale;
        String log = "";
        String stadioPrecedente = getStadioEvolutivo();
        secondiEta += secondi;
        while (secondiEta >= SECONDI_PER_ANNO) {
            secondiEta -= SECONDI_PER_ANNO;
            eta++;
            log += "\n " + nome + " è invecchiato! (Età: " + eta + ")";
            if (eta >= etaMassima) {
                log += "\n " + nome + " è felice di aver passato la sua vita con te ma ora è troppo vecchio, ha: " + etaMassima + " anni...";
                morte();
                return log;
            }
        }
        String stadioAttuale = getStadioEvolutivo();
        if (!stadioPrecedente.equals(stadioAttuale)) {
            log += "\n *** EVOLUZIONE! " + nome + " è diventato " + stadioAttuale + "! ***";
        }
        felicita = Math.max(VALORE_MINIMO, felicita - secondi);
        secondiFame += secondi;
        while (secondiFame >= SECONDI_PER_FAME) {
            secondiFame -= SECONDI_PER_FAME;
            fame = Math.max(VALORE_MINIMO, fame - 10);
            log += "\n " + nome + " ha più fame! Fame attuale: " + fame;
            if (fame <= 30) {
                avvisiFame++;
                log += "\n ATTENZIONE! " + nome + " ha molta fame! Avviso " + avvisiFame + "/3";
                if (avvisiFame >= 3) {
                    log += "\n " + nome + " è morto di fame dopo troppi avvisi ignorati!";
                    morte();
                    return log;
                }
            }
        }
        return log;
    }
    public String mangia() {
        if (fame < VALORE_MASSIMO && fame > VALORE_MINIMO) {
            int nuovaFame = fame + 15;
            if (nuovaFame > VALORE_MASSIMO) {
                morte();
                return "Hai dato troppo da mangiare a " + nome + " ed è esploso!";
            } else {
                fame = nuovaFame;
                if (fame > 30) avvisiFame = 0;
                return nome + " ha mangiato! Nuova fame: " + fame;
            }
        }
        return "Non può mangiare in questo stato!";
    }
    public void morte() {
         this.vivo = false; 
    }
    public String dormire() {
        energia = VALORE_MASSIMO;
        return "\n " + nome + " ha dormito e ora ha l'energia al massimo!";
    }
    public String getStatoStr() {
        return "\n--- STATO DI " + nome + " ---" +
               "\nStadio:    " + getStadioEvolutivo() +
               "\nEtà:       " + eta + " / " + etaMassima + " anni" +
               "\nFame:      " + fame + " / " + VALORE_MASSIMO +
               "\nFelicità:  " + felicita + " / " + VALORE_MASSIMO +
               "\nEnergia:   " + energia + " / " + VALORE_MASSIMO +
               "\nAvvisi:    " + avvisiFame + " / 3" +
               "\nIn vita:   " + (vivo ? "Sì" : "No") +
               "\n-------------------------";
    }
    public String getNome_Tamagotchi() { return nome; }
    public void setNome_Tamagotchi(String nome) { this.nome = nome; }
    public int getFelicita() { return felicita; }
    public void setFelicita(int f) { this.felicita = f; }
    public int getEnergia() { return energia; }
    public void setEnergia(int e) { this.energia = e; }
    public boolean getVivo() { return vivo; }
    public abstract String gioco();
    @Override
    public String serializza() {
        return this.getClass().getSimpleName() + ";" + 
               this.nome + ";" + 
               this.eta + ";" + 
               this.felicita + ";" + 
               this.energia + ";" + 
               this.fame + ";" + 
               this.vivo + ";" + 
               this.etaMassima + ";" + 
               this.avvisiFame + ";" + 
               this.ultimoAggiornamento.toString() + ";" + 
               this.secondiEta + ";" + 
               this.secondiFame;
    }
    @Override
    public void deserializza(String dati) {
        String[] parti = dati.split(";");
        this.nome = parti[1];
        this.eta = Integer.parseInt(parti[2]);
        this.felicita = Integer.parseInt(parti[3]);
        this.energia = Integer.parseInt(parti[4]);
        this.fame = Integer.parseInt(parti[5]);
        this.vivo = Boolean.parseBoolean(parti[6]);
        this.etaMassima = Integer.parseInt(parti[7]);
        this.avvisiFame = Integer.parseInt(parti[8]);
        this.ultimoAggiornamento = LocalTime.parse(parti[9]);
        this.secondiEta = Integer.parseInt(parti[10]);
        this.secondiFame = Integer.parseInt(parti[11]);
    }
}