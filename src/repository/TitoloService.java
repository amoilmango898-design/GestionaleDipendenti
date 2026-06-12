package repository;

import java.util.ArrayList;

import model.TitoloStudio;

public class TitoloService {
	private int prossimoid=1;
	ArrayList<TitoloStudio> titoli = new ArrayList<>();

	public void inserisciTitolo(TitoloStudio titolo) {
		titolo.setId(prossimoid++);
		titoli.add(titolo);
	}

	//serve a restituire le persone salvate nella arraylist persone, diventa l'indirizzo di memoria dell'arraylist persone
	public ArrayList<TitoloStudio> leggiTitolo(){
		return titoli;
	}

	public TitoloStudio cercaPerId(int id) {
		for (TitoloStudio titolo : titoli) {
			if(titolo.getId()==id) {
				return titolo;
			}

		}
		return null;
	}
	
	public void rimuovi(TitoloStudio titolo) {
		titoli.remove(titolo);
	}
	
}
