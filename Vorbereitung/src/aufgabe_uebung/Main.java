package aufgabe_uebung;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		FormVerwalter f = new FormVerwalter();
		f.addForm(new Dreieck(12));
		f.addForm(new Quadrat(10));
		f.addForm(new Rechteck(12,10));
		f.addForm(new Kreis(15));
		f.addForm(new Quadrat(5));
		f.addForm(new Dreieck(2));
		f.addForm(new Quadrat(1));
		f.addForm(new Quadrat(1));
		f.addForm(new Quadrat(10));
		f.addForm(new Quadrat(1));
		f.ausgabenInof();
		
		
	}

}
