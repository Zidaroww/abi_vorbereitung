package pack1;

import java.util.ArrayList;

public class main {

	public static void main(String[] args) {
		String myname = "Aleks";
		Cat cat1 = new Cat("Pisana", 2, myname);
		Cat cat2 = new Cat("Felix", 3, "Daniel");

//		Cat[] cats = new Cat[3];
//		cats[0] = cat1;
//		cats[1] = cat2;
//		for (int i = 0; i < cats.length; i++) {
//			System.out.println(cats[i]);
//		}
//
//		for (Cat cat : cats) {
//			System.out.println(cat);
//		}

		ArrayList<Cat> cats = new ArrayList();
		cats.add(cat1);
		cats.add(cat2);
		System.out.println("size:" + cats.size());
//		for(int i = 0;i<cats.size();i++) {
//			System.out.print("index:"+i);
//			System.out.println(cats.get(i));
//		}
		for (Cat cat : cats) {
			System.out.println(cat);
		}

		int[] numbers = { 1, 2, 3, 12, 2 };
		for (int i : numbers) {
			System.out.println(i);
		}

		double[] numbers2 = { 1.23, 2.23, 3, 12, 2 };
		for (double i : numbers2) {
			System.out.println(i);
		}

		int i = 0;

		switch (i) {
		case 0:
			System.out.println(i);
			break;
		case 1:
			System.out.println(i);
			break;
		case 2:
			System.out.println(i);
			break;
		default:
			System.out.println("default");

		}

//		ArrayList<String> strings = new ArrayList<>(); //// !!!!!!!!!!!!! String ->String double/int->Double/Integer
//		ArrayList<Integer> GZ = new ArrayList<>();							boolean/char ->Boolean/Character
//		ArrayList<Double> FKZ = new ArrayList<>();
//		ArrayList<Boolean> booleans = new ArrayList<>();
//		ArrayList<Character> characters = new ArrayList<>();

		// 6e^3x +2 ==[6*1/3*e^3x + 2x] = 2e^3x +2x =>2[e^3x +2x]
	}

}
