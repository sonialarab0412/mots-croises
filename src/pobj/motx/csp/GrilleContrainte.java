package pobj.motx.csp;
import java.util.ArrayList;
import java.util.List;
import pobj.csp.IContrainte;
import pobj.motx.grille.Emplacement;
import pobj.motx.grille.GrillePlaces;
import pobj.motx.grille.GrillePotentiel;
import pobj.motx.mots.Dictionnaire;

public class GrilleContrainte extends GrillePotentiel{

	private List<IContrainte> contraintes;
	
	public GrilleContrainte(GrillePlaces grille, Dictionnaire dicoComplet) {
        super(grille, dicoComplet);
        contraintes = new ArrayList<>();
        
        List<Emplacement> places = grille.getPlaces();
        int nbHor = grille.getNbHorizontal();
        
        for (int i = 0; i < nbHor; i++) {
            for (int j = nbHor; j < places.size(); j++) {
                Emplacement hor = places.get(i);
                Emplacement ver = places.get(j);
                
                for (int c1 = 0; c1 < hor.size(); c1++) {
                    for (int c2 = 0; c2 < ver.size(); c2++) {
                        if (hor.getCase(c1).getLig() == ver.getCase(c2).getLig() &&
                            hor.getCase(c1).getCol() == ver.getCase(c2).getCol()) {
                            
                            if (hor.getCase(c1).isVide()) {
                                contraintes.add(new CroixContrainte(i, c1, j, c2));
                            }
                        }
                    }
                }
            }
        }
        propage();
    }
	
	public List<IContrainte> getContraintes (){
		return this.contraintes;
	}

	@Override
    public GrilleContrainte fixer(int m, String soluce) {
        GrillePlaces nouvelleGrillePlaces = this.getGrille().fixer(m, soluce);
        return new GrilleContrainte(nouvelleGrillePlaces, this.getDicoComplet());
    }
	
	private boolean propage() {
        while (true) {
            int motsFiltres = 0;
            for (IContrainte c : contraintes) {
                motsFiltres += c.reduce(this);
            }
            
            if (this.isDead()) {
                return false;
            }
            if (motsFiltres == 0) {
                return true;
            }
        }
    }
	
}
