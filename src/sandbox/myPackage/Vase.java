package sandbox.myPackage;

public class Vase {
	// wenn nichts steht steht extends Object
	
	public static String name;
	//Felder der Klasse
	private int volumen; // In Litern
	public String farbe; // Datakapselung  - farbe ist ein Feld der Klasse
	
	// Der Standardkonstruktor
	// Er hat keine Parameter
	public Vase() {
		// Aufruf des Konstruktors der Superklasse
		// Muss nicht unbedingt explizit hier stehen,
		// weil wird per Definition gemacht
		super();
	}
	
	// Sobald man einen Konstruktor
	// mit Parametern schreibt, MUSS auch
	// der Standardkonstruktor explizit
	// geschrieben werden
	public Vase(int v, String farbe) {
		volumen = v;
		this.farbe = farbe;
	}
	
	//Konstruktor, in dem nur die Volumen initialisiert wird
	public Vase(int volumen) {
		this.volumen = volumen;
	}
	
	// setze = set (engl.) =>
	// In Java ist es üblich setVolumen zu schreiben
	public void setzeVolumen(int liter) {
		volumen = liter;
	}
	
	// gebe = get (engl.) =>
	// In Java ist es üblich getVolumen zu schreiben
	public int gebeVolumen() {
		return volumen;
	}
	
}