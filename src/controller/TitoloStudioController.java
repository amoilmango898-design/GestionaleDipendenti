package controller;


import model.TitoloStudio;
import model.TitoloStudio;
import repository.TitoloService;
import view.VistaTitoli;
import view.VistaUtilita;

public class TitoloStudioController {

	private TitoloService titoloService;
	private VistaUtilita vistaUtilita;

	public TitoloStudioController(TitoloService titoloService, VistaUtilita vistaUtilita) {
		this.titoloService = titoloService;
		this.vistaUtilita = vistaUtilita;
	}

	public void avvio() {
		int scelta;
		TitoloStudio titolo;
		VistaTitoli vistaTitoli = new VistaTitoli(vistaUtilita);
		do {
			vistaTitoli.menuTitoli();
			scelta=vistaUtilita.leggiIntero("Scegli: ");
			switch(scelta) {
			case 1:
				titolo = new TitoloStudio();
				vistaTitoli.mascheraInserimento(titolo);
				titoloService.inserisciTitolo(titolo);
				vistaUtilita.visualizzaMessaggio("Titolo inserito correttamente.");
				vistaUtilita.leggiStringa("Premi un tasto per Continuare.");
				break;
			case 2:
				vistaTitoli.visualizza(titoloService.leggiTitolo());
				vistaUtilita.leggiStringa("Premi un tasto per Continuare.");
				break;
			case 3:
				int id = vistaUtilita.leggiIntero("Inserisci ID da cercare: ");
				TitoloStudio trovato = titoloService.cercaPerId(id);
				if (trovato != null)
					vistaTitoli.scheda(trovato);
				else
					vistaUtilita.visualizzaMessaggio("Titolo non trovato.");
					vistaUtilita.leggiStringa("Premi un tasto per Continuare.");
					break;
			case 4:
				int idrem = vistaUtilita.leggiIntero("Inserisci ruolo da eliminare: ");
				TitoloStudio rimosso = titoloService.cercaPerId(idrem);

				if (rimosso != null) {
					vistaTitoli.scheda(rimosso);

					String conferma;
					do {
						conferma = vistaUtilita.leggiStringa("Sei sicuro di voler eliminare questo titolo di studio? (S/N): ")
								.trim()
								.toUpperCase();
						if (!conferma.equals("S") && !conferma.equals("N")) {
							vistaUtilita.visualizzaMessaggio("Risposta non valida. Inserisci S o N.");
						}
					} while (!conferma.equals("S") && !conferma.equals("N"));

					if (conferma.equals("S")) {
						titoloService.rimuovi(rimosso);
						vistaUtilita.visualizzaMessaggio("Titolo di studio eliminato con successo!");
						
					} else {
						vistaUtilita.visualizzaMessaggio("Operazione annullata. Ritorno al menu dipendenti.");
						vistaUtilita.leggiStringa("Premi un tasto per continuare");
					}
				} else {
					vistaUtilita.visualizzaMessaggio("Dipendente non trovato.");
					vistaUtilita.leggiStringa("Premi un tasto per continuare");
				}
				break;
			case 5:
				vistaUtilita.visualizzaMessaggio("Ritorno al menu principale.");
				break;	
			default:
				vistaUtilita.visualizzaMessaggio("Scelta non valida");

			}

		}
		while(scelta != 5);
	}

}
