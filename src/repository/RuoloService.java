package repository;

import java.util.ArrayList;

import model.Dipendente;
import model.RuoloAziendale;

public class RuoloService {
	private int prossimoid=1;
	ArrayList<RuoloAziendale> ruoli = new ArrayList<>();

	public void inserisciRuolo(RuoloAziendale ruolo) {
		ruolo.setId(prossimoid++);
		ruoli.add(ruolo);
	}

	//serve a restituire le persone salvate nella arraylist persone, diventa l'indirizzo di memoria dell'arraylist persone
	public ArrayList<RuoloAziendale> leggiRuolo(){
		return ruoli;
	}

	public RuoloAziendale cercaPerId(int id) {
		for (RuoloAziendale ruolo : ruoli) {
			if(ruolo.getId()==id) {
				return ruolo;
			}

		}
		return null;
	}
	
	public void rimuovi(RuoloAziendale ruolo) {
		ruoli.remove(ruolo);
	}
}
