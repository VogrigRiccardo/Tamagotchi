public class TamagotchiDrago extends TamagotchiBase {
    public TamagotchiDrago(String nome, int eta, int felicita, int energia, int fame, boolean vivo) {
        super(nome, eta, felicita, energia, fame, vivo, 100);
    }
    @Override
    public String gioco() {
        if (getEnergia() >= 30) {
            setEnergia(getEnergia() - 30);
            setFelicita(Math.min(VALORE_MASSIMO, getFelicita() + 25));
            return "\n " + getNome_Tamagotchi() + " sputa fiammate nel cielo e vola! Felicità: " + getFelicita() + ", Energia: " + getEnergia();
        }
        return "\n " + getNome_Tamagotchi() + " non ha abbastanza energia per spiccare il volo!";
    }
}