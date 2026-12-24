package pobj.motx;

import pobj.csp.CSPSolver;
import pobj.csp.ICSP;
import pobj.csp.IChoixVar;
import pobj.csp.PlusPetitDomaine;
import pobj.csp.PremiereVariable;
import pobj.motx.csp.GrilleContrainte;
import pobj.motx.csp.MotX;
import pobj.motx.grille.GrilleLoader;
import pobj.motx.grille.GrillePlaces;
import pobj.motx.mots.Dictionnaire;

/** Usage : java pobj.motx.Main data/enonce.grl [premiere|min] [limite] */
public class Main {
	public static void main(String[] args) {
		String fichier = args.length > 0 ? args[0] : "data/enonce.grl";
		IChoixVar choix = args.length > 1 && args[1].equals("premiere") ? new PremiereVariable() : new PlusPetitDomaine();
		CSPSolver solver = new CSPSolver(choix);
		if (args.length > 2) {
			solver.setLimite(Long.parseLong(args[2]));
		}

		Dictionnaire dico = Dictionnaire.loadDictionnaire("data/frwords.txt");
		GrillePlaces places = new GrillePlaces(GrilleLoader.loadGrille(fichier));
		long debut = System.currentTimeMillis();
		ICSP solution = solver.solve(new MotX(new GrilleContrainte(places, dico)));
		long duree = System.currentTimeMillis() - debut;

		boolean resolue = solution.getVars().isEmpty() && solution.isConsistent();
		System.out.println(solution);
		System.out.println((resolue ? "Résolue" : "Pas de solution trouvée") + " : " + places.getPlaces().size() + " mots, "
				+ solver.getNoeuds() + " grilles explorées, " + duree + " ms");
	}
}
