package Senkans;

public class Pokemons {
	private String vards;
	private int limenis;
	private int dziviba;
	
	public Pokemons(String vards){
		this.vards = vards;
		this.limenis = 1;
		this.dziviba = 100;
	}
	
	public void sanemtBojajumu(int bojajums) {
        dziviba -= bojajums;

        if (dziviba < 0) {
            dziviba = 0;
        }
    }
	
	public void trenet() {
        limenis++;
    }
	
	public String getVards() {
        return vards;
    }
	
	public int getLimenis() {
        return limenis;
    }
	
	public int getDziviba() {
        return dziviba;
    }
	
	public String iegutInformaciju() {
        return "Vards: " + vards
                + "\nLimenis: " + limenis
                + "\nDziviba: " + dziviba;
    }
	
	 public String toString() {
	        return vards + " (Limenis " + limenis + ")";
	    }
}
