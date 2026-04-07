package one_to_two_till_six;

import java.util.ArrayList;

public class Team {
	// 1 Team - 2..6 Spieler
	// Mindestens 2, so das man ein team hat;
	private ArrayList<Spieler> spieler;

	public Team(Spieler s1, Spieler s2) {
		spieler.add(s1);
		spieler.add(s2);

	}

	public void hinzufugenSpieler(Spieler s) {
		if (spieler.size() < 6) {
			spieler.add(s);
		} else {
			System.out.println("Error:Der Team ist voll");
		}
	}

	public void entferneSpieler(Spieler s) {

		if (spieler.size() > 2) {
			spieler.remove(s);
		} else {
			System.out.println("Error:Der Team kann nicht weniger als 2 Spieler haben.");
		}

	}

	public void entferneSpieler(int index) {
		if (spieler.size() > 2) {
			spieler.remove(index);
		} else {
			System.out.println("Error:Der Team kann nicht weniger als 2 Spieler haben.");
		}
	}

	public Spieler getSpieler(int index) {
		return spieler.get(index);
	}

	public int teamGroesse() {
		return spieler.size();
	}

	public boolean containsSpieler(Spieler s) {
		return spieler.contains(s);
	}

	@Override
	public String toString() {
		return "Team [spieler=" + spieler + "]";
	}
	

}
