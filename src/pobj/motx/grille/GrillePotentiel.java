package pobj.motx.grille;

import java.util.ArrayList;
import java.util.List;
import pobj.motx.mots.Dictionnaire;

public class GrillePotentiel {
	private GrillePlaces grille;
	private Dictionnaire dicoComplet;
	private List<Dictionnaire> motsPot;

	public GrillePotentiel(GrillePlaces grille, Dictionnaire dicoComplet) {
		this.grille = grille;
		this.dicoComplet = dicoComplet;
		this.motsPot = new ArrayList<Dictionnaire>();

		for (int i = 0; i < grille.getPlaces().size(); i++) {
			motsPot.add(dicoComplet.parLongueur(grille.getPlaces().get(i).size()));
		}
		
		for (int i = 0; i < grille.getPlaces().size(); i++) {
			Emplacement emp = grille.getPlaces().get(i);
			for (int j = 0; j < emp.size(); j++) {
				Case c = emp.getCase(j);
				if (!c.isVide() && !c.isPleine()) {
					motsPot.get(i).filtreParLettre(c.getChar(), j);
				}
			}
		}
		
	}
	
	public GrillePlaces getGrille() {
		return this.grille;
	}
	
	public Dictionnaire getDicoComplet() {
		return this.dicoComplet;
	}
	
	public List<Dictionnaire> getMotsPot (){
		return this.motsPot;
		
	} 

	public boolean isDead() {
		for (int i = 0; i < motsPot.size(); i++) {
			if (motsPot.get(i).size() == 0) {
				return true;
			}
		}
		return false;
	}
	
	public GrillePotentiel fixer (int m, String soluce) {
		GrillePlaces nouvelleGrillePlaces = this.grille.fixer(m, soluce);
        return new GrillePotentiel(nouvelleGrillePlaces, this.dicoComplet);
	} 

}
