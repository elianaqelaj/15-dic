package dic15;

public class Videoregistratore {
private int canale;
private int giorno, anno;
private int ora, minuto;
private String mese;
private int durata;

public int getCanale() {
	return canale;
}
public int getGiorno() {
	return giorno;
}
public int getAnno() {
	return anno;
}
public int getOra() {
	return ora;
}
public int getMinuto() {
	return minuto;
}
public int getDurata() {
	return durata;
}
public String getMese() {
	return mese;
}
public void setCanale(int canale) {
	
	if (canale < 1 || canale > 999) { // controllo per il numero di canale (nota aggiuntiva: sto tenendo come riferimento la numerazione del digitale terrestre italiano)
		System.out.println("Errore! Canale inesistente.");
	}else {
		this.canale = canale;
	}
	}// fine metodo setCanale()
	
public void setAnno(int anno) {
	if(anno <2026) { // impedisce di registrare nel passato
		System.out.println("Errore! Dato inserito non valido");
	}else {
		this.anno= anno;
	}
}
public void setGiorno(int giorno) { // inizio metodo setGiorno()

	if (giorno < 1 || giorno > 31) {
		System.out.println("Errore! Il giorno deve essere compreso tra 1 e 31.");
	} else {
		this.giorno = giorno;
	} // fine if/else
}// fine metodo
    		
public void setMese(String mese)  {  // inizio metodo setMese()	
	if (getGiorno() == 0) {
		System.out.println("Errore! Inserisci prima un giorno valido!");
	}   else if (!mese.equalsIgnoreCase("gennaio") &&
			 !mese.equalsIgnoreCase("febbraio") &&
			 !mese.equalsIgnoreCase("marzo") &&
			 !mese.equalsIgnoreCase("aprile") &&
			 !mese.equalsIgnoreCase("maggio") &&
			 !mese.equalsIgnoreCase("giugno") &&
			 !mese.equalsIgnoreCase("luglio") &&
			 !mese.equalsIgnoreCase("agosto") &&
			 !mese.equalsIgnoreCase("settembre") &&
			 !mese.equalsIgnoreCase("ottobre") &&
			 !mese.equalsIgnoreCase("novembre") &&
			 !mese.equalsIgnoreCase("dicembre")) {
    	
    		System.out.println("Data non valida");
    } else if (("febbraio".equalsIgnoreCase(mese) && getGiorno() > 28) ||
			   ("aprile".equalsIgnoreCase(mese) && getGiorno() > 30) ||
			   ("giugno".equalsIgnoreCase(mese) && getGiorno() > 30) ||
			   ("settembre".equalsIgnoreCase(mese) && getGiorno() > 30) ||
			   ("novembre".equalsIgnoreCase(mese) && getGiorno() > 30)) {
		System.out.println("Data non valida");
	} else {
    	this.mese= mese;
    }// fine if/else
	}// fine metodo setMese()

public void setOra(int ora) { // inizio metodo setOra
	if (ora < 0 || ora > 23) {
		System.out.println("Errore! Ora non valida (deve essere tra 0 e 23).");
	} else {
		this.ora = ora;
	}
}// fine metodo setOra()
public void setMinuto(int minuto) { // inizio metodo set minuti()
	if (minuto < 0 || minuto > 59) {
		System.out.println("Errore! Minuto non valido (deve essere tra 0 e 59).");
	} else {
		this.minuto = minuto;
	}
}// fine metodo setMinuti()

public void setDurata(int durata) { // inizio metodo setDurata()
	if (durata <= 0 || durata > 1440) { // massimo 24 ore (1440 minuti)
		System.out.println("Errore! Durata non valida (inserire tra 1 e 1440 minuti).");
	} else {
		this.durata = durata;
	}
}// fine metodo setDurata()


public void stampaProgramma() { // inizio metodo di stampa del programma
	System.out.println("Registrazione programmata sul canale " + getCanale() +
					   " per il giorno " + getGiorno() + " " + getMese() + " " + getAnno() +
					   " alle ore " + getOra() + ":" + getMinuto() +
					   " (durata: " + getDurata() + " minuti).");
}// fine metodo stampaProgramma


}// fine classe

