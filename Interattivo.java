import java.util.List;
public interface Interattivo {
    void mostraMenuPrincipale(boolean listaVuota);
    int chiediSceltaPrincipale();
    int selezionaDaLista(List<TamagotchiBase> lista);
    TamagotchiBase sceltaAnimale();
    String chiediNome();
    int chiediSpecie();
    char chiediAzione();
    void mostraMenu();
    void mostraMessaggio(String msg);
    void mostraStato(String stato);
}