package pobj.motx.grille;
import java.util.List; 
import java.util.ArrayList;

public class Emplacement {
	
	private List <Case> lettres = new ArrayList <Case> ();
	private EmplacementType type = EmplacementType.VID ;
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
        for (Case c : lettres) {
            sb.append(c.getChar());
        }
        return sb.toString();	
	}
	
	public int size() {
		return lettres.size();
	}
	
	public Case getCase(int i) {
		return lettres.get(i);
	}

	public void add(Case e) {
		lettres.add(e);
		
		if (lettres.size() == 1) {
			type = EmplacementType.UNE;
		} else {
			boolean isHor = true;
			boolean isVer = true;
			
			for (int k = 1; k < lettres.size(); k++) {
				Case prev = lettres.get(k - 1);
				Case curr = lettres.get(k);
				
				if (curr.getLig() != prev.getLig() || curr.getCol() != prev.getCol() + 1) {
					isHor = false;
				}
				if (curr.getCol() != prev.getCol() || curr.getLig() != prev.getLig() + 1) {
					isVer = false;
				}
			}
			
			if (isHor) {
				type = EmplacementType.HOR;
			} else if (isVer) {
				type = EmplacementType.VER;
			} else {
				type = EmplacementType.INC;
			}
		}
	}
	
	public EmplacementType getType() {
		return type;
	}
	
	public boolean hasCaseVide() {
        for (Case c : lettres) {
            if (c.isVide()) {
                return true;
            }
        }
        return false;
    }
	
}
