public class TamagotchiCane extends TamagotchiBase {
    public TamagotchiCane(String nome, int eta, int felicita, int energia, int fame, boolean vivo) {
        super(nome, eta, felicita, energia, fame, vivo, 12);
    }
    @Override
    public String gioco() {
        if (getEnergia() >= 20) {
            setEnergia(getEnergia() - 20);
            setFelicita(Math.min(VALORE_MASSIMO, getFelicita() + 20));
            return "\n " + getNome_Tamagotchi() + " rincorre la palla! Felicità: " + getFelicita() + ", Energia: " + getEnergia();
        }
        return "\n " + getNome_Tamagotchi() + " è troppo stanco per correre!";
    }
}