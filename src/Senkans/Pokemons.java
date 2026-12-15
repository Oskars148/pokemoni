package Senkans;

public class Pokemons {
	public String vards;
	public int limenis;
	public int dziviba;
	
	public Pokemons(String vards){
		this.vards = vards;
		this.limenis = 1;
		this.dziviba = 100;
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
}
