package Senkans;

import javax.swing.JOptionPane;

public class Pokedatnis {

	public static void main(String[] args) {
		
		String atbilde = "";
		String[] izvele = {"Izveidot pokemonu", "Apskatīt pokemonus",
				"Trenēt pokemonus", "Atjaunot dzīvību", "Pokemonu cīņas", "Iziet"};
		
		
		do {
			
			atbilde = (String) JOptionPane.showInputDialog(null, "===Pokemonu programma===\n"
					+ "Izvēlies darbību:", "Pkemonu programma",
					JOptionPane.QUESTION_MESSAGE, null, izvele, izvele[0]);
			
		}while(!atbilde.equals("Iziet"));
		}
	}