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
		
		do {
		    // 2. Mese	
			System.out.println("Inserisci il mese: ");
			int mese = input.nextInt(); 
			mioVideo.setMese(mese);
		}while(mioVideo.getMese()==0);
		
		do {
			// 3. Giorno 
			System.out.println("Inserisci il giorno (1 - 31):");
			int giorno = input.nextInt();
			mioVideo.setGiorno(giorno);	
		}while(mioVideo.getGiorno()==0);
		
		do {
			// 4. Anno
			System.out.println("Inserisci l'anno (fino al 2026):");
			int anno = input.nextInt();
			mioVideo.setAnno(anno);
		}while(mioVideo.getAnno()==0);
		
		do {    // 5. Ora
			System.out.println("Inserisci l'ora di inizio (0 - 23):");
			int ora = input.nextInt();
			mioVideo.setOra(ora);
		}while(mioVideo.getOra()== -1);
		
		 do {   // 6. Minuto
			System.out.println("Inserisci il minuto di inizio (0 - 59):");
			int minuto = input.nextInt();
			mioVideo.setMinuto(minuto);
		 }while(mioVideo.getMinuto()== -1);
		do {
			// 7. Durata
			System.out.println("Inserisci la durata della registrazione in minuti:");
			int durata = input.nextInt();
			mioVideo.setDurata(durata);
		}while(mioVideo.getDurata()== 0);	
		
			
			// 8. Riepilogo finale
			System.out.println(); // riga vuota per separare l'output
			mioVideo.stampaProgramma();
			
			input.close(); // chiude lo Scanner 
		


			
	}
	}


