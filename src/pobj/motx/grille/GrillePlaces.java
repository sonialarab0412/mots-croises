package pobj.motx.grille;
import java.util.ArrayList;
import java.util.List;

public class GrillePlaces {
    
	private Grille grille;
    private List <Emplacement> places;
    private int nbHorizontal;

    public GrillePlaces(Grille grille) {
    	this.grille = grille;
        places = new ArrayList <Emplacement>();
        nbHorizontal = 0;

        for (int i = 0; i < grille.nbLig(); i++) {
            cherchePlaces(getLig(grille, i));
        }
        
        nbHorizontal = places.size();

        for (int j = 0; j < grille.nbCol(); j++) {
            cherchePlaces(getCol(grille, j));
        }
    }

    public Grille getGrille() {
        return this.grille;
    }
    
    public List <Emplacement> getPlaces() {
        return new ArrayList <Emplacement> (places); 
    }

    public int getNbHorizontal() {
        return nbHorizontal; 
    }

    private List <Case> getLig(Grille grille, int lig) {
        List <Case> ligne = new ArrayList <Case>();
        for (int j = 0; j < grille.nbCol(); j++) {
            ligne.add(grille.getCase(lig, j));
        }
        return ligne;
    }

    private List <Case> getCol(Grille grille, int col) {
        List <Case> colonne = new ArrayList <Case>();
        for (int i = 0; i < grille.nbLig(); i++) {
            colonne.add(grille.getCase(i, col));
        }
        return colonne;
    }

    private void cherchePlaces(List <Case> cases) {
        Emplacement emp = new Emplacement();
        for (Case c : cases) {
            if (!c.isPleine()) {
                emp.add(c);
            } else {
                if (emp.size() >= 2) {
                    places.add(emp);
                }
                emp = new Emplacement();
            } 
        }
        if (emp.size() >= 2) {
            places.add(emp);
        }
    }
    
    public GrillePlaces fixer(int m, String soluce) {
        Grille copieGrille = this.grille.copy();
        Emplacement emp = this.getPlaces().get(m);
        for (int j = 0; j < soluce.length(); j++) {
            int lig = emp.getCase(j).getLig();
            int col = emp.getCase(j).getCol();
            copieGrille.getCase(lig, col).setChar(soluce.charAt(j));
        }
         
        return new GrillePlaces(copieGrille);
    }
    
}