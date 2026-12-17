package dic15;

public class Rettangolo {

		int base; 
		int altezza;
		
		public Rettangolo() { // costruttore vuoto per la prima istanza
			
		}
		public Rettangolo(int base, int altezza) { // costruttore per la seconda istanza
			this.base= base;
			this.altezza = altezza;
		}
	
		public void impostaDimensioni(int base, int altezza) { // metodo per impostare le dimensioni
			this.base = base;
			this.altezza = altezza;
		}
		
		public void stampaArea() { // metodo per stampare l'area
			int area = base * altezza;
			
			System.out.println("L'area del rettangolo è: " + area);
		}
		
		
		public void disegnaRettangolo() { // metodo per disegnare il rettangolo
			for(int i = 0; i < altezza; i++ ) { // ciclo esterno per l'altezza 
				for(int b = 0; b < base; b++) { // ciclo interno per la base
					System.out.print("~");
				}
				System.out.println();
			}
		}
		
		
		
		
		
		
		
	
}

