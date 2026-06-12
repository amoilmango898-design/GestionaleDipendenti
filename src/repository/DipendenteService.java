package repository;

import java.util.ArrayList;
import model.Dipendente;


public class DipendenteService {
	private int prossimoid=1;
	ArrayList<Dipendente> dipendenti = new ArrayList<>();

	public void inserisciDipendente(Dipendente dipendente) {
		dipendente.setId(prossimoid++);
		dipendenti.add(dipendente);
	}

	//serve a restituire le persone salvate nella arraylist persone, diventa l'indirizzo di memoria dell'arraylist persone
	public ArrayList<Dipendente> leggiDipendente(){
		return dipendenti;
	}

	public Dipendente cercaPerId(int id) {
		for (Dipendente dipendente : dipendenti) {
			if(dipendente.getId()==id) {
				return dipendente;
			}
		}
		return null;
	}

	public void rimuovi(Dipendente dipendente) {
		dipendenti.remove(dipendente);
	}

//	public void modifica(Dipendente dipCopia) {
//		for (Dipendente dipendente : dipendenti) {
//			if(dipendente.getId()==dipCopia.getId()) {
//				int i=dipendenti.indexOf(dipendente);
//				dipendenti.set(i, dipCopia);
//			}
//		}
//	}

	public void modifica(Dipendente dipCopia) {
		for(int i=0; i<dipendenti.size(); i++) {
			if(dipendenti.get(i).getId()==dipCopia.getId()) {
				dipendenti.set(i, dipCopia);
			}
		}
	}
	
	public ArrayList<Dipendente> cercaPerNome(String nome) {
	    ArrayList<Dipendente> risultati = new ArrayList<>();
	    for (int i = 0; i < dipendenti.size(); i++) {
	        Dipendente dipendente = dipendenti.get(i);
	        if (dipendente.getNome().toLowerCase().contains(nome.toLowerCase())) {
	            risultati.add(dipendente);
	        }
	    }
	    return risultati;
	}
	
	
}
