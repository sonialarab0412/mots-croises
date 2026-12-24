package pobj.motx.mots;
import java.util.ArrayList;
import java.util.List;

public class EnsembleLettre {
	private List<Character> ensembleLettre = new ArrayList<Character> ();
	
	public void add(char c) {
		if (!ensembleLettre.contains(c)) {
			ensembleLettre.add(c);
		}
	}
	
	public int size() {
		return ensembleLettre.size();
	}
	
	public boolean contains (char c) {
		if(ensembleLettre.contains(c)) {
			return true;
		}
		return false;
	}
	
	public EnsembleLettre intersection (EnsembleLettre ensL) {
		EnsembleLettre inter =new EnsembleLettre();
		for (char c: ensembleLettre) {
			if (ensL.contains(c)) {
				inter.add(c);
			}
		}
		return inter;
	}

}
