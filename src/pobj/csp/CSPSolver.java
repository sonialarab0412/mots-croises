package pobj.csp;

/**
 * Résout un problème de satisfaction de contraintes par retour sur trace :
 * on fixe une variable, on continue, et on revient en arrière si la branche ne mène à rien.
 */
public class CSPSolver {

	private final IChoixVar choix;
	private long noeuds = 0;
	private long limite = Long.MAX_VALUE;

	public CSPSolver() {
		this(new PremiereVariable());
	}

	public CSPSolver(IChoixVar choix) {
		this.choix = choix;
	}

	/** Arrête la recherche après ce nombre de grilles explorées. */
	public void setLimite(long limite) {
		this.limite = limite;
	}

	/** Nombre de grilles explorées pendant la recherche. */
	public long getNoeuds() {
		return noeuds;
	}

	public ICSP solve(ICSP problem) {
		noeuds++;
		// Succès (plus rien à remplir), échec sur cette branche, ou limite atteinte
		if (problem.getVars().isEmpty() || !problem.isConsistent() || noeuds >= limite) {
			return problem;
		}
		IVariable vi = choix.choisir(problem);
		ICSP next = null;
		for (String val : vi.getDomain()) {
			next = solve(problem.assign(vi, val));
			if (next.isConsistent() || noeuds >= limite) {
				return next;
			}
		}
		return next; // aucune valeur ne convient : retour en arrière
	}
}
