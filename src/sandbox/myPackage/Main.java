package sandbox.myPackage;

public class Main {
	
	public static void main(String[] args) {

	    // Ich brauche eine blaue Vase mit dem
	    // Volumen 5 Liter.

	    // Bitte konstruiere diese Vase
	    Vase meineVase = new Vase();
	    // Zugriff auf die Felder der Klasse
	    meineVase.setzeVolumen(5);
	    meineVase.farbe = "Blau";
	    // meineVase ist eine Instanz der Klasse Vase
	    // Die Klasse Vase hat das Feld farbe
	    // in meineVase.farbe ist farbe die Instanzvariable, d.h.
	    // Variable der Instanz meineVase

	    System.out.println(meineVase.farbe);
	   // --------------------------------------------
	   //In welchem Fall kann ich schreiben:
	    Vase.name = "schwarz";
	   // --------------------------------------------
	    System.out.println(meineVase.gebeVolumen());
	    // Bitte konstruiere eine gelbe Vase
	    // 10 Liter groß
	    
	    Vase vase1 = new Vase(10, "Yellow");
	    
	    // Rote Vase, 2 Liter 
	    Vase vase2 = new Vase(2);
	    vase2.farbe = "Rot";   // farbe ist eine Instanzvariable = Variable der Instanz vase2
	    
	    //Konstruiere einen Tisch und stelle die vase1 auf den Tisch
	    //Und zwar:
	    
	    Tisch tisch1 = new Tisch(vase1);
	    
	    // Konstruiere einen Tisch und stelle die meineVase aud den Tisch
	    // 1. Mithilfe einer Methodeja
	    
	    Tisch tisch2 = new Tisch();
	    
	    Tisch tisch = new Tisch();
	    Vase vase = new Vase();
	    
	    tisch.eineVase = vase; // eineVase ist das Feld der klasse Tisch
	    
	    // AnswerPanel answerPanel = new AnswerPanel();
	    // HeaderPanel headerPanel = new HeaderPanel();
	    
	    // answerPanel.listener = headerPanel; // listener ist das Feld der Klasse AnswerPanel
	    
	}

}



