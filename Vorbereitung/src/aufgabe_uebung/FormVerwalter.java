package aufgabe_uebung;

public class FormVerwalter {

	private Form[] formen;

	public FormVerwalter() {
		this.formen = new Form[10];
	}

	public void ausgabenInof() {
		for (int i = 0; i < formen.length; i++) {
			if (formen[i] != null) {
				System.out.println(formen[i].getInfo());
			} else {
				break;
			}
		}

		System.out.println("Gesamt flache alle formen:" + getGesamtflaeche());
	}

	public int getGesamtflaeche() {
		int flaeche = 0;

		for (int i = 0; i < formen.length; i++) {
			if (formen[i] != null) {
				flaeche += formen[i].getFlaeche();
			} else {
				break;
			}

		}

		return flaeche;
	}

	public void addForm(Form form) {
		for (int i = 0; i < formen.length; i++) {
			if (formen[i] == null) {
				formen[i] = form;
				break;
			}
		}
	}

}
