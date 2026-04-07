package linkedlist_verketeteliste;

public class Main {

	public static void main(String[] args) {

		VKListe vk = new VKListe();

		vk.anhengen(new Inhalt("Bannene"));
		vk.anhengen(new Inhalt("Tomatte"));
		vk.anhengen(new Inhalt("Wassermelone"));
		vk.anhengen(new Inhalt("Apfel"));
		vk.anhengen(new Inhalt("Orange"));

		//vk.einfuegeVorne(new Inhalt("Mandarine"));
		vk.entferne(4);
		vk.ersetze(0,new Inhalt("Gurke"));
		System.out.println();
		vk.ausgebenListe();
		
		System.out.println(vk.enthealt("Wassermelone"));
	}

}
