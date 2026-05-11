package sandbox.myPackage;

public class Tisch {
	
	Vase eineVase;
	
	public Tisch() {
		super();
	}
	
	public Tisch(Vase vase) {
		eineVase = vase;
			
	}
	
	public void stellVase(Vase vase) {
	eineVase = vase;
	}

}
