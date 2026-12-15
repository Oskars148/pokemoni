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
			
			switch(atbilde) {
			case "Izveidot pokemonu":
				
				break;
			case "Apskatīt pokemonus":
				
				break;	
			case "Trenēt pokemonus":
				
				break;
			case "Atjaunot dzīvību":
				
				break;
			case "Pokemonu cīņas":
				
				break;
			case "Iziet":
				JOptionPane.showMessageDialog(null, "Paldies par sistēmas apmeklējumu!");
				break;
			}
			
		}while(!atbilde.equals("Iziet"));
		}
	}