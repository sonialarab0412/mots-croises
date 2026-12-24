package pobj.motx.csp;
import pobj.csp.IContrainte;
import pobj.motx.grille.GrillePotentiel;
import pobj.motx.mots.EnsembleLettre;

public class CroixContrainte implements IContrainte{
	
	private int c1, c2, m1, m2;
	
	public CroixContrainte(int m1, int c1, int m2, int c2) {
	    this.m1 = m1;
	    this.c1 = c1;
	    this.m2 = m2;
	    this.c2 = c2;
	}
	
	@Override
	public int reduce( GrillePotentiel grille) {
		EnsembleLettre l1 = grille.getMotsPot().get(m1).EnsembleLettresPossibles(c1);
        EnsembleLettre l2 = grille.getMotsPot().get(m2).EnsembleLettresPossibles(c2);
        EnsembleLettre s = l1.intersection(l2);
        
        int nbsupp = 0;
        
        if (l1.size() > s.size()) {
            nbsupp += grille.getMotsPot().get(m1).filtrePosition(c1, s);
        }
        
        if (l2.size() > s.size()) {
            nbsupp += grille.getMotsPot().get(m2).filtrePosition(c2, s);
        }
        
        return nbsupp;
		
	}
	
	public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CroixContrainte)) {
            return false;
        }
        CroixContrainte o = (CroixContrainte) other;
        return this.m1 == o.m1 && this.c1 == o.c1 && this.m2 == o.m2 && this.c2 == o.c2;
    }

}
