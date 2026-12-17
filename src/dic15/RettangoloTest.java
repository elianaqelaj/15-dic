package dic15;

public class RettangoloTest {

	public static void main(String[] args) {
		Rettangolo mioRettangolo = new Rettangolo();
		
		mioRettangolo.impostaDimensioni(8, 4);
		mioRettangolo.stampaArea();
		mioRettangolo.disegnaRettangolo();
		
		
		Rettangolo tuoRettangolo = new Rettangolo(10, 5);
		tuoRettangolo.stampaArea();
		tuoRettangolo.disegnaRettangolo();
	}

}
