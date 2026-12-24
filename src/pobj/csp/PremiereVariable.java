package pobj.csp;

/** Prend les variables dans l'ordre de la grille. */
public class PremiereVariable implements IChoixVar {
	@Override
	public IVariable choisir(ICSP problem) {
		return problem.getVars().get(0);
	}
}
