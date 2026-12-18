package dic15;



public class Videoregistratore {
private int canale;
private int giorno, mese, anno;
private int ora = -1, minuto = -1;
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
public int getMese() {
	return mese;
}
public void setCanale(int canale) {
	
	if (canale < 1 || canale > 999) { // controllo per il numero di canale (nota aggiuntiva: sto tenendo come riferimento la numerazione del digitale terrestre italiano)
		System.out.println("Errore! Canale inesistente.");
		return;
	}else {
		this.canale = canale;
	}
	}
	
public void setAnno(int anno) {
	if(anno < 2026 ||anno > 2036) { // registra dall'anno corrente
		System.out.println("Errore! Anno di registrazione inserito non valido (inserire tra 2026 e 2036).");
	}else {
		this.anno= anno;
	}
}

    		
public void setMese(int mese)  {  // inizio metodo setMese()	
	
   if (mese <=0 || mese > 12) {
    		System.out.println("Errore! Mese inserito non valido");
    	return;
	} else {
    	this.mese= mese;
    }
	}

public void setGiorno(int giorno) { // inizio metodo setGiorno()

	if (giorno < 1 
			||( getMese() == 2 && giorno > 28 )
			||( (getMese() == 4 || getMese() == 6 || getMese() == 9 || getMese() == 11 )&& giorno > 30)
			|| giorno > 31 ) {
		System.out.println("Errore! Giorno inserito non valido");
	} else {
		this.giorno = giorno;
	} 
}

public void setOra(int ora) { 
	if (ora < 0 || ora > 23) {
		System.out.println("Errore! Ora non valida (deve essere tra 0 e 23).");
		return;
	} else {
		this.ora = ora;
	}
}

public void setMinuto(int minuto) { 
	if (minuto < 0 || minuto > 59) {
		System.out.println("Errore! Minuto non valido (deve essere tra 0 e 59).");
		return;
	} else {
		this.minuto = minuto;
	}
}

public void setDurata(int durata) { 
	if (durata <= 0 || durata > 300) { // massimo  5ore (300 minuti)
		System.out.println("Errore! Durata non valida. Inserire tra 1 e 300 minuti (5 ore).");
		return;
	} else {
		this.durata = durata;
	}
}


public void stampaProgramma() { // inizio metodo di stampa del programma
	System.out.println("Registrazione programmata sul canale " + getCanale() +
					   " il giorno " + getGiorno() + "/" + getMese() + "/" + getAnno() +
					   " alle ore " + getOra() + ":" + getMinuto() +
					   " (durata: " + getDurata() + " minuti).");
}


}

