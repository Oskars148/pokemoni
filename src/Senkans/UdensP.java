package Senkans;

public class UdensP extends Pokemons{
	public UdensP(String vards) {
		super(vards);
	}
	
	 public void udensVilnis() {
	        dziviba += 15;

	        if (dziviba > 100) {
	        	dziviba = 100;
	        }
	   }
}