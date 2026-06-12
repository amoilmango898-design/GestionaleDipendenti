package view;

import model.Dipendente;
import model.DipendenteDto;
import model.RuoloAziendale;
import model.TitoloStudio;
import repository.DipendenteService;
import repository.TitoloService;

import java.util.ArrayList;


public class VistaDipendenti {


	public void menuDipendenti() {
		System.out.println("#### MENU DIPENDENTI ####");
		System.out.println("1) Inserisci ");
		System.out.println("2) Visualizza DAO");
		System.out.println("3) Visualizza DTO ");
		System.out.println("4) Cerca ");
		System.out.println("5) Cerca per Nome ");
		System.out.println("6) Modifica ");
		System.out.println("7) Elimina dipendente ");
		System.out.println("8) Ritorna al Menu Principale");
		System.out.println("##############");
		System.out.println();
	}

	public void mascheraInserimento (
			VistaUtilita vistaUtilita, 
			ArrayList<TitoloStudio> titoli, 
			ArrayList<RuoloAziendale> ruoli, 
			Dipendente dipendente) {


		dipendente.setNome(vistaUtilita.leggiStringa("Nome: "));
		dipendente.setCognome(vistaUtilita.leggiStringa("Cognome: "));
		dipendente.setLuogoNascita(vistaUtilita.leggiStringa("Luogo di Nascita: "));
		dipendente.setDataNascita(vistaUtilita.leggiStringa("Data di Nascita: "));
		dipendente.setCodiceFiscale(vistaUtilita.leggiStringa("Codice Fiscale: "));
		dipendente.setSesso(vistaUtilita.leggiStringa("Sesso (m/f/a): "));
		dipendente.setStipendio(vistaUtilita.leggiDecimale("Stipendio: "));

		System.out.println("----- SCEGLI TITOLO DI STUDIO -----");
		for (TitoloStudio titolo : titoli) {
			System.out.println(titolo.getId() + " - " + titolo.getTitoloStudio());
		}

		int idTitolo;
		boolean titoloValido = false;
		do {
			idTitolo = vistaUtilita.leggiIntero("Inserisci ID titolo scelto: ");
			// Controllo se id esiste nella lista
			for (TitoloStudio titolo : titoli) {
				if (titolo.getId() == idTitolo) {
					titoloValido = true;
					break;
				}
			}
			if (!titoloValido) {
				System.out.println("Inserisci un ID valido!");
			}
		} while (!titoloValido);
		dipendente.setIdTitolo(idTitolo);

		System.out.println("----- SCEGLI RUOLO AZIENDALE -----");
		for (RuoloAziendale ruolo : ruoli) {
			System.out.println(ruolo.getId() + " - " + ruolo.getRuoloAziendale());
		}

		int idRuolo;
		boolean ruoloValido = false;
		do {
			idRuolo = vistaUtilita.leggiIntero("Inserisci ID ruolo scelto: ");
			// Controllo se id esiste nella lista
			for (RuoloAziendale ruolo : ruoli) {
				if (ruolo.getId() == idRuolo) {
					ruoloValido = true;
					break;
				}
			}
			if (!ruoloValido) {
				System.out.println("Inserisci un ID valido!");
			}
		} while (!ruoloValido);
		dipendente.setIdRuolo(idRuolo);


	}

	public void scheda(Dipendente dipendente) {
		System.out.println(
				"\nID: " + dipendente.getId() +
				"\nNome: " + dipendente.getNome() +
				"\nCognome: " + dipendente.getCognome() +
				"\nLuogo nascita: " + dipendente.getLuogoNascita() +
				"\nData nascita: " + dipendente.getDataNascita() +
				"\nCF: " + dipendente.getCodiceFiscale() +
				"\nSesso: " + dipendente.getSesso() + 
				"\nStipendio: " + dipendente.getStipendio() +
				"\nIdTitolo: " + dipendente.getIdTitolo() +
				"\nIdRuolo: " + dipendente.getIdRuolo() 
				);
	}



	public void visualizza(ArrayList<Dipendente> dipendenti) {
		if (dipendenti.isEmpty()) {
			System.out.println("Nessuna dipendente inserito.");
		} else {
			for (int i = 0; i < dipendenti.size(); i++) {
				scheda(dipendenti.get(i));

				System.out.println("------------------");
			}
		}


	}


	public void schedaCompleta(DipendenteDto dipendente) {
		System.out.println(
				"\nID: " + dipendente.getId() +
				"\nNome: " + dipendente.getNome() +
				"\nCognome: " + dipendente.getCognome() +
				"\nLuogo nascita: " + dipendente.getLuogoNascita() +
				"\nData nascita: " + dipendente.getDataNascita() +
				"\nCF: " + dipendente.getCodiceFiscale() +
				"\nSesso: " + dipendente.getSesso() + 
				"\nStipendio: " + dipendente.getStipendio() +
				"\nTitolo: " + dipendente.getTitolo() +
				"\nRuolo: " + dipendente.getRuolo() 
				);
	}



	public void visualizzazioneCompleta(ArrayList<Dipendente> dipendenti, ArrayList<TitoloStudio> titoli, ArrayList<RuoloAziendale> ruoli) {
		DipendenteDto dipDto = new DipendenteDto();
		for (Dipendente dipendente : dipendenti) {
			dipDto.setId(dipendente.getId());
			dipDto.setNome(dipendente.getNome());
			dipDto.setCognome(dipendente.getCognome());
			dipDto.setLuogoNascita(dipendente.getLuogoNascita());
			dipDto.setDataNascita(dipendente.getDataNascita());
			dipDto.setCodiceFiscale(dipendente.getCodiceFiscale());
			dipDto.setSesso(dipendente.getSesso());
			dipDto.setStipendio(dipendente.getStipendio());
			for(TitoloStudio titolo : titoli) {
				if(titolo.getId()== dipendente.getIdTitolo()) {
					dipDto.setTitolo(titolo.getTitoloStudio());
					break;
				}
			}
			for(RuoloAziendale ruolo : ruoli) {
				if(ruolo.getId()==dipendente.getIdRuolo()) {
					dipDto.setRuolo(ruolo.getRuoloAziendale());
					break;
				}
			}
			schedaCompleta(dipDto);
		}
	}

	public Dipendente duplica(Dipendente dipOriginale){
		Dipendente dipCopia = new Dipendente(dipOriginale);
		return dipCopia;
	}

	public void mascheraModifica(Dipendente dipCopia, VistaUtilita vistaUtilita, DipendenteService dipendenteService, 
			ArrayList<RuoloAziendale> ruoli, ArrayList<TitoloStudio> titoli) {
		int scelta;
		do {
			System.out.println("\n--- MODIFICA DIPENDENTE ---");
			System.out.println("1) Nome");
			System.out.println("2) Cognome");
			System.out.println("3) Luogo di nascita");
			System.out.println("4) Data di nascita");
			System.out.println("5) Codice Fiscale");
			System.out.println("6) Sesso");
			System.out.println("7) Stipendio");
			System.out.println("8) Titolo di studio");
			System.out.println("9) Ruolo aziendale");
			System.out.println("0) Termina modifica");
			System.out.println("-----------------------------");
			scelta = vistaUtilita.leggiIntero("Scegli il campo da modificare: ");
			switch(scelta) {
			case 1:
				dipCopia.setNome(vistaUtilita.leggiStringa("Nuovo nome: "));
				break;
			case 2:
				dipCopia.setCognome(vistaUtilita.leggiStringa("Nuovo cognome: "));
				break;
			case 3:
				dipCopia.setLuogoNascita(vistaUtilita.leggiStringa("Nuovo luogo di nascita: "));
				break;
			case 4:
				dipCopia.setDataNascita(vistaUtilita.leggiStringa("Nuova data di nascita: "));
				break;
			case 5:
				dipCopia.setCodiceFiscale(vistaUtilita.leggiStringa("Nuovo codice fiscale: "));
				break;
			case 6:
				dipCopia.setSesso(vistaUtilita.leggiStringa("Nuovo sesso (m/f/a): "));
				break;
			case 7:
				dipCopia.setStipendio(vistaUtilita.leggiDecimale("Nuovo stipendio: "));
				break;
			case 8:
				System.out.println("----- SCEGLI NUOVO TITOLO DI STUDIO -----");
				   for(TitoloStudio titolo : titoli) {
	                    System.out.println(titolo.getId() + " - " + titolo.getTitoloStudio());
	                }
	                int idTitolo;
	                boolean titoloValido = false;
	                do {
	                    idTitolo = vistaUtilita.leggiIntero("Inserisci ID titolo scelto: ");
	                    for(TitoloStudio titolo : titoli) {
	                        if(titolo.getId() == idTitolo) {
	                            titoloValido = true;
	                            break;
	                        }
	                    }
	                    if(!titoloValido) System.out.println("Inserisci un ID valido!");
	                } while(!titoloValido);
	                dipCopia.setIdTitolo(idTitolo);
	                break;
	            case 9:
	                System.out.println("----- SCEGLI NUOVO RUOLO AZIENDALE -----");
	                for(RuoloAziendale r : ruoli) {
	                    System.out.println(r.getId() + " - " + r.getRuoloAziendale());
	                }
	                int idRuolo;
	                boolean ruoloValido = false;
	                do {
	                    idRuolo = vistaUtilita.leggiIntero("Inserisci ID ruolo scelto: ");
	                    for(RuoloAziendale r : ruoli) {
	                        if(r.getId() == idRuolo) {
	                            ruoloValido = true;
	                            break;
	                        }
	                    }
	                    if(!ruoloValido) System.out.println("Inserisci un ID valido!");
	                } while(!ruoloValido);
	                dipCopia.setIdRuolo(idRuolo);
	                break;
	            case 0:
	                System.out.println("Modifica terminata.");
	                break;
	            default:
	                System.out.println("Scelta non valida.");	        
			}
			System.out.println("\nScheda aggiornata del dipendente:");
	        scheda(dipCopia);
		}while(scelta != 0);
	}
}