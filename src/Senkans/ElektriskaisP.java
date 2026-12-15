package Senkans;

public class ElektriskaisP extends Pokemons{
	public ElektriskaisP(String vards) {
		super(vards);
	}
	
	public void zibens() {
        dziviba += 10;

        if (dziviba > 100) {
            dziviba = 100;
        }
    }
}