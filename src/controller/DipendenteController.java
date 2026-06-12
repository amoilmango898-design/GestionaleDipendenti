package controller;

import repository.DipendenteService;
import repository.RuoloService;
import repository.TitoloService;
import view.VistaDipendenti;
import view.VistaUtilita;

import java.util.ArrayList;

import model.Dipendente;

public class DipendenteController {

	private DipendenteService dipendenteService;
	private TitoloService titoloService;
	private RuoloService ruoloService;
	private VistaUtilita vistaUtilita;
	private VistaDipendenti vistaDipendenti;

	//serve a creare e inizializzare un oggetto.
	public DipendenteController(DipendenteService dipendenteService, TitoloService titoloService,
			RuoloService ruoloService, VistaUtilita vistaUtilita) {
		this.dipendenteService = dipendenteService;
		this.titoloService = titoloService;
		this.ruoloService = ruoloService;
		this.vistaUtilita = vistaUtilita;
	}

	public void avvia() {
		int scelta;
		Dipendente dipendente;
		vistaDipendenti = new VistaDipendenti();
		do {
			vistaDipendenti.menuDipendenti();
			scelta=vistaUtilita.leggiIntero("Scegli:");
			switch(scelta) {
			case 1: 
				//controllo sui titoli e sui ruoli
				if(titoloService.leggiTitolo().isEmpty()) {
					vistaUtilita.visualizzaMessaggio("Prima inserire almeno un Titolo di Studio.");
					vistaUtilita.leggiStringa("Premi un tasto per Continuare");
					return;
				}
				if(ruoloService.leggiRuolo().isEmpty()) {
					vistaUtilita.visualizzaMessaggio("Prima inserire almeno un Ruolo Aziendale");
					vistaUtilita.leggiStringa("Premi un tasto per Continuare");
					return;

				}
				//Creazione oggetto
				dipendente= new Dipendente();
				vistaDipendenti.mascheraInserimento(vistaUtilita, titoloService.leggiTitolo(), ruoloService.leggiRuolo(), dipendente);
				dipendenteService.inserisciDipendente(dipendente);
				vistaUtilita.visualizzaMessaggio("Dipendente inserito correttamente!");
				vistaUtilita.leggiStringa("Premi un tasto per Continuare");
				break;
			case 2:
				vistaDipendenti.visualizza(dipendenteService.leggiDipendente());
				break;
			case 3:
				vistaDipendenti.visualizzazioneCompleta(dipendenteService.leggiDipendente(), titoloService.leggiTitolo(), ruoloService.leggiRuolo());
				break;
			case 4:
				//
				int id = vistaUtilita.leggiIntero("Inserisci ID da cercare:");
				Dipendente trovato = dipendenteService.cercaPerId(id);
				if(trovato != null)
					vistaDipendenti.scheda(trovato);
				else
					vistaUtilita.visualizzaMessaggio("Dipendente non trovato.");
				vistaUtilita.leggiStringa("Per un tasto per Continuare");
				break;
			case 5:
				String ricerca = vistaUtilita.leggiStringa("Inserisci nome da cercare: ");	
				ArrayList<Dipendente> risultati = dipendenteService.cercaPerNome(ricerca);
				if (!risultati.isEmpty()) {
			        vistaUtilita.visualizzaMessaggio("Dipendente/i trovato/i");
			        vistaDipendenti.visualizza(risultati);
			    } else {
			        vistaUtilita.visualizzaMessaggio("Nessun dipendente trovato con questo nome.");
			    }
			    vistaUtilita.leggiStringa("Premi un tasto per continuare");
			    break;
				
				case 6:
					int idmod = vistaUtilita.leggiIntero("Inserisci ID da modificare: ");
					Dipendente originale = dipendenteService.cercaPerId(idmod);
					if(originale != null) {
						vistaDipendenti.scheda(originale);
						Dipendente dipCopia = vistaDipendenti.duplica(originale);
						vistaDipendenti.mascheraModifica(dipCopia, vistaUtilita, dipendenteService,
								ruoloService.leggiRuolo(),
								titoloService.leggiTitolo());
						String modifica;
						do {
							modifica = vistaUtilita.leggiStringa("Confermi le modifiche? (S/N): ").trim().toUpperCase();
							if (!modifica.equals("S") && !modifica.equals("N")) 
								System.out.println("Risposta non valida.");
						} while (!modifica.equals("S") && !modifica.equals("N"));

						if (modifica.equals("S")) {
							dipendenteService.modifica(dipCopia);
							vistaUtilita.visualizzaMessaggio("Modifiche salvate correttamente!");
						} else {
							vistaUtilita.visualizzaMessaggio("Modifiche annullate.");
						}

					} else {
						vistaUtilita.visualizzaMessaggio("Dipendente non trovato.");
						vistaUtilita.leggiStringa("Premi un tasto per continuare");
					}
					break;

				case 7:
					int idrem = vistaUtilita.leggiIntero("Inserisci ID da eliminare: ");
					Dipendente rimosso = dipendenteService.cercaPerId(idrem);

					if (rimosso != null) {
						vistaDipendenti.scheda(rimosso);

						String conferma;
						do {
							conferma = vistaUtilita.leggiStringa("Sei sicuro di voler eliminare questo dipendente? (S/N): ")
									.trim()
									.toUpperCase();
							if (!conferma.equals("S") && !conferma.equals("N")) {
								vistaUtilita.visualizzaMessaggio("Risposta non valida. Inserisci S o N.");
							}
						} while (!conferma.equals("S") && !conferma.equals("N"));

						if (conferma.equals("S")) {
							dipendenteService.rimuovi(rimosso);
							vistaUtilita.visualizzaMessaggio("Dipendente eliminato con successo!");

						} else {
							vistaUtilita.visualizzaMessaggio("Operazione annullata. Ritorno al menu dipendenti.");
							vistaUtilita.leggiStringa("Premi un tasto per continuare");
						}
					} else {
						vistaUtilita.visualizzaMessaggio("Dipendente non trovato.");
						vistaUtilita.leggiStringa("Premi un tasto per continuare");
					}
					break;


				case 8:
					vistaUtilita.visualizzaMessaggio("Ritorno al menu principale.");
					break;

				default:
					vistaUtilita.visualizzaMessaggio("Scelta non valida");
			}
		}
		while(scelta !=8);
	}



}
