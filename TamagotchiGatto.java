public class TamagotchiGatto extends TamagotchiBase {
    public TamagotchiGatto(String nome, int eta, int felicita, int energia, int fame, boolean vivo) {
        super(nome, eta, felicita, energia, fame, vivo, 15);
    }
    @Override
    public String gioco() {
        if (getEnergia() >= 20) {
            setEnergia(getEnergia() - 20);
            setFelicita(Math.min(VALORE_MASSIMO, getFelicita() + 15));
            return "\n " + getNome_Tamagotchi() + " ha giocato! Felicità: " + getFelicita() + ", Energia: " + getEnergia();
        }
        return "\n " + getNome_Tamagotchi() + " è troppo stanco per giocare!";
    }
}