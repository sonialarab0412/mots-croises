package pobj.motx.csp;
import java.util.ArrayList;
import java.util.List;
import pobj.csp.IVariable;
import pobj.motx.mots.Dictionnaire;

public class DicoVariable implements IVariable {
    
    private int index;
    private GrilleContrainte gp;
    
    public DicoVariable(int index, GrilleContrainte gp) {
        this.index = index;
        this.gp = gp;
    }
    
    @Override
    public List<String> getDomain() {
        List<String> domain = new ArrayList<>();
        Dictionnaire dico = gp.getMotsPot().get(index);
        for (int i = 0; i < dico.size(); i++) {
            domain.add(dico.get(i));
        }
        return domain;
    }
    
    public int getIndex() {
        return index;
    }
    
    @Override
    public String toString() {
        return "Variable " + index;
    }
    
}