import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
public class SalvatoreGioco {
    public boolean salvaPartita(List<TamagotchiBase> lista, String percorsoFile) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(percorsoFile))) {
            for (TamagotchiBase animale : lista) {
                bw.write(animale.serializza());
                bw.newLine();
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }
    public List<TamagotchiBase> caricaPartita(String percorsoFile) {
        List<TamagotchiBase> listaCaricata = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(percorsoFile))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] dati = linea.split(";");
                String tipo = dati[0];
                TamagotchiBase animale = null;
                if (tipo.equals("TamagotchiGatto")) {
                    animale = new TamagotchiGatto("", 0, 0, 0, 0, true);
                } else if (tipo.equals("TamagotchiCane")) {
                    animale = new TamagotchiCane("", 0, 0, 0, 0, true);
                } else if (tipo.equals("TamagotchiDrago")) {
                    animale = new TamagotchiDrago("", 0, 0, 0, 0, true);
                }
                if (animale != null) {
                    animale.deserializza(linea);
                    listaCaricata.add(animale);
                }
            }
        } catch (IOException e) {
        }
        return listaCaricata;
    }
}