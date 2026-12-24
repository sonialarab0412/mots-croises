package pobj.motx.mots;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class Dictionnaire {
	private List<String> mots = new ArrayList<String> ();
	// Mots déjà triés par longueur, pour ne pas refiltrer tout le dictionnaire à chaque grille
	private Map<Integer, Dictionnaire> parLongueur = new HashMap<Integer, Dictionnaire> ();
	
	
	public void add (String mot) {
		mots.add(mot.toLowerCase());
		parLongueur.clear();
	}
	
	public int size () {
		return mots.size();
	}

	public String get(int i) {
		return mots.get(i);
	}
	
	public Dictionnaire copy() {
		Dictionnaire dictcopy = new Dictionnaire ();
		dictcopy.mots = new ArrayList<String> (mots);
		return dictcopy;
	}
	
	/** Copie du dictionnaire qui ne garde que les mots de cette longueur. */
	public Dictionnaire parLongueur (int len) {
		if (!parLongueur.containsKey(len)) {
			Dictionnaire d = copy();
			d.filtreLongueur(len);
			parLongueur.put(len, d);
		}
		return parLongueur.get(len).copy();
	}
	
	public int filtreLongueur (int len) {
		int nbsupp = 0;
		List<String> temp = new ArrayList<String> ();
		
		for (String mot : mots) {
			if (mot.length() == len) {
				temp.add(mot);
			}else {
				nbsupp++;
			}
		}
		mots = temp;
		return nbsupp;
	}
	
	public int filtreParLettre(char c, int i) {
		int nbsupp = 0;
		List<String> temp = new ArrayList<String>();

		for (String mot : mots) {
			if (mot.charAt(i) == c) {
				temp.add(mot);
			} else {
				nbsupp++;
			}
		}
		mots = temp;
		return nbsupp;
	}
	
	public static Dictionnaire loadDictionnaire (String path) {
		Dictionnaire dict = new Dictionnaire ();
		
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			for (String line = br.readLine() ; line != null ; line = br.readLine() ) {
				dict.add(line);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return dict;
	}
	
	public EnsembleLettre EnsembleLettresPossibles (int position) {
		EnsembleLettre l=new EnsembleLettre();
		for (String mot: mots) {
			l.add(mot.charAt(position));
		}
		return l;
	}
	
	public int filtrePosition (int i, EnsembleLettre l) {
		int nbsupp = 0;
		List<String> temp = new ArrayList<String> ();
		for(String mot: mots) {
			if(l.contains(mot.charAt(i))) {
				temp.add(mot);
			}else {
				nbsupp++;
			}
		}
		mots = temp;
		return nbsupp;
	}
	
}
