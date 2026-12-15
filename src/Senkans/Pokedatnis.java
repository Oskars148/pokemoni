package Senkans;

import java.util.ArrayList;
import java.util.Random;

import javax.swing.JOptionPane;

public class Pokedatnis {
	static Random random = new Random();
	static ArrayList<Pokemons> pokemoni = new ArrayList<>();

	public static void main(String[] args) {
		
		String atbilde = "";
		String[] izvele = {"Izveidot pokemonu", "Apskatīt pokemonus",
				"Trenēt pokemonus",  "Pokemonu cīņas", "Iziet"};
		
		
		do {
			
			atbilde = (String) JOptionPane.showInputDialog(null, "===Pokemonu programma===\n"
					+ "Izvēlies darbību:", "Pkemonu programma",
					JOptionPane.QUESTION_MESSAGE, null, izvele, izvele[0]);
			
			switch(atbilde) {
			case "Izveidot pokemonu":
				izveidotPokemonu();
				
				break;
			case "Apskatīt pokemonus":
				apskatitPokemonus();
				
				break;	
			case "Trenēt pokemonus":
				trenetPokemonu();
				
				break;
			case "Pokemonu cīņas":
				
				cinas();
				break;
			case "Iziet":
				JOptionPane.showMessageDialog(null, "Paldies par sistēmas apmeklējumu!");
				break;
			}
			
		}while(atbilde != null && !atbilde.equals("Iziet"));	
	}
		
		public static void izveidotPokemonu() {
			String vards = (String) JOptionPane.showInputDialog(null, "Ievadi pokemona vārdu:");
			if(vards==null)
				return;
			
			if (vards.isEmpty() || !vards.matches("[\\p{L} ]+")) {
	            JOptionPane.showMessageDialog(null, "Vards drikst saturēt tikai burtus!",
	            		null, JOptionPane.ERROR_MESSAGE, null);
	            return;
			}
			
			String[] PokTipi = {"Elektriskais pokemons", "Ūdens pokemons"};
			String PokTips = (String) JOptionPane.showInputDialog(null, "Izvelies Pokemona tipu:",
					"Pokemonu tips", JOptionPane.QUESTION_MESSAGE, null, PokTipi, PokTipi[0]);
			if (PokTips == null) {
	            return;
	        }
			
			if (PokTips.equals("Elektriskais pokemons")) {
				ElektriskaisP jaunais = new ElektriskaisP(vards);
	            pokemoni.add(jaunais);
			}else {
				UdensP jaunais = new UdensP(vards);
	            pokemoni.add(jaunais);
			}
			JOptionPane.showMessageDialog(null, "Pokemons izveidots!");
			
		}
		
		public static void apskatitPokemonus() {			//mākslīgais
			if(pokemoni.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Vispirms izveido pokemonu!");
				return;
			}
			
			String informacija = "";
			
			for (int i = 0; i < pokemoni.size(); i++) {		

			    Pokemons p = pokemoni.get(i);

			    informacija += p.iegutInformaciju();

			    if (p instanceof ElektriskaisP) {
			        informacija += "\nTips: Elektriskais";
			        informacija += "\nUzbrukums: "
			                + (18 + p.getLimenis() * 3);
			    }

			    else if (p instanceof UdensP) {
			        informacija += "\nTips: Udens";
			        informacija += "\nUzbrukums: "
			                + (15 + p.getLimenis() * 2);
			    }

			    informacija += "\n-------------------\n";
			}

			JOptionPane.showMessageDialog(null, informacija);
			
		}
		
		public static Pokemons izveletiesPokemonu() {
			if(pokemoni.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Vispirms izveido pokemonu!");
				return null;
			}
			Object[] saraksts = pokemoni.toArray();
			
			Object izvele = JOptionPane.showInputDialog(null, "Izvēlies pokemonu:",
					"Pokemonu izvēle", JOptionPane.QUESTION_MESSAGE, null, saraksts, saraksts[0]);
			if(izvele == null) {
				return null;
			}
			
			return (Pokemons) izvele;
		}
		
		public static void trenetPokemonu() {
			Pokemons p = izveletiesPokemonu();
			
		if(p == null) {
			return;
		}
		
		p.trenet();
		
		JOptionPane.showMessageDialog(null, p.getVards() + " tagad ir "
		+ p.getLimenis()+ ". līmeņa pokemons!");
	}
		public static int iegutUzbrukumu(Pokemons p) {

	        int bojajums = 0;

	        if (p instanceof ElektriskaisP) {
	            bojajums = 18 + p.getLimenis() * 3;
	        }

	        else if (p instanceof UdensP) {
	            bojajums = 15 + p.getLimenis() * 2;
	        }

	        return bojajums;
	    }
		
		public static void cinas() {
			if (pokemoni.size() < 2) {
	            JOptionPane.showMessageDialog(null, "Cinam nepieciesami vismaz 2 Pokemoni!");
	            return;
	        }
			
			Pokemons p1 = izveletiesPokemonu();
			
			if (p1 == null) {
	            return;
	        }
			
			Pokemons p2 = izveletiesPokemonu();
			
			if (p2 == null) {
	            return;
	        }
			
			if (p1 == p2) {
	            JOptionPane.showMessageDialog(null, "Izvelies divus dazadus Pokemonus!");
	            return;
	        }
			
			if (p1.getDziviba() == 0 || p2.getDziviba() == 0) {
				JOptionPane.showMessageDialog(null, "Abiem Pokemoniem jabut ar dzivibu!");
	            return;
	        }
			
			String rezultats = "";
			
			while (p1.getDziviba() > 0 && p2.getDziviba() > 0) {

	            int bojajums1 = iegutUzbrukumu(p1)
	                    + random.nextInt(6);

	            p2.sanemtBojajumu(bojajums1);

	            rezultats += p1.getVards()
	                    + " uzbruka! Bojajums: " + bojajums1
	                    + "\n" + p2.getVards()
	                    + " dziviba: " + p2.getDziviba()
	                    + "\n\n";

	            if (p2.getDziviba() <= 0) {
	                break;
	            }

	            int bojajums2 = iegutUzbrukumu(p2)
	                    + random.nextInt(6);

	            p1.sanemtBojajumu(bojajums2);

	            rezultats += p2.getVards()
	                    + " uzbruka! Bojajums: " + bojajums2
	                    + "\n" + p1.getVards()
	                    + " dziviba: " + p1.getDziviba()
	                    + "\n\n";
	        }

	        Pokemons uzvaretajs;

	        if (p1.getDziviba() > 0) {
	            uzvaretajs = p1;
	        } else {
	            uzvaretajs = p2;
	        }

	        JOptionPane.showMessageDialog(
	                null,
	                rezultats + "\nUZVARETAJS: "
	                        + uzvaretajs.getVards(),
	                "Cinas rezultats",
	                JOptionPane.INFORMATION_MESSAGE
	        );

		}
}