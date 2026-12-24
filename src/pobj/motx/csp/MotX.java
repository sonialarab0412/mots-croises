package pobj.motx.csp;
import java.util.ArrayList;
import java.util.List;
import pobj.csp.ICSP;
import pobj.csp.IVariable;
import pobj.motx.grille.Emplacement;

public class MotX implements ICSP {
    
    private List<DicoVariable> variables; 
    private GrilleContrainte gc;
    
    public MotX(GrilleContrainte gc) {
        this.gc = gc;
        this.variables = new ArrayList<>();
        
        List<Emplacement> places = gc.getGrille().getPlaces();
        for (int i = 0; i < places.size(); i++) {
            if (places.get(i).hasCaseVide()) { 
                variables.add(new DicoVariable(i, gc)); 
            }
        }
    }
    
    @Override
    public List<IVariable> getVars() {
        return new ArrayList<IVariable>(variables);
    }
    
    @Override
    public boolean isConsistent() {
        return !gc.isDead();
    }
    
    @Override
    public ICSP assign(IVariable vi, String val) {
        if (vi instanceof DicoVariable) {
            DicoVariable dicoVar = (DicoVariable) vi;
            GrilleContrainte nouvelleGc = gc.fixer(dicoVar.getIndex(), val);
            return new MotX(nouvelleGc);
        }
        return null;
    }

    @Override
    public String toString() {
        return gc.getGrille().getGrille().toString();
    }
}
