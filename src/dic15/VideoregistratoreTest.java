package dic15;

import java.util.Scanner;

public class VideoregistratoreTest {

	public static void main(String[] args) {
		Scanner input= new Scanner(System.in);
		 Videoregistratore mioVideo = new  Videoregistratore();
		do {
		// 1. Canale
			System.out.println("Inserisci il numero del canale (1 - 999):");
			int canale = input.nextInt();
			mioVideo.setCanale(canale);
		}while(mioVideo.getCanale()==0);
			
		
		do {	// 2. Giorno (chiesto prima del mese, come previsto dai tuoi setter!)
			System.out.println("Inserisci il giorno (1 - 31):");
			int giorno = input.nextInt();
			mioVideo.setGiorno(giorno);
		}while(mioVideo.getGiorno()==0);
			
			
		
		do {// 3. Mese	
			System.out.println("Inserisci il mese in lettere:");
			String mese = input.next().toLowerCase(); // .next() evita problemi con l'Invio e .toLowerCase() evita errori con le maiuscole
			mioVideo.setMese(mese);
		}while(mioVideo.getMese()==null);
		do {	// 4. Anno
			System.out.println("Inserisci l'anno corrente (2026):");
			int anno = input.nextInt();
			mioVideo.setAnno(anno);
		}while(mioVideo.getAnno()==0);
		// 5. Ora
			System.out.println("Inserisci l'ora di inizio (0 - 23):");
			int ora = input.nextInt();
			mioVideo.setOra(ora);

			// 6. Minuto
			System.out.println("Inserisci il minuto di inizio (0 - 59):");
			int minuto = input.nextInt();
			mioVideo.setMinuto(minuto);
	
			// 7. Durata
			System.out.println("Inserisci la durata della registrazione in minuti:");
			int durata = input.nextInt();
			mioVideo.setDurata(durata);
			// 8. Riepilogo finale
			System.out.println(); // riga vuota per separare l'output
			mioVideo.stampaProgramma();
			
			input.close(); // chiude lo Scanner 
		


			
	}
	}


