package pobj.csp;

/** Prend la variable qui a le moins de valeurs possibles : une erreur se voit plus tôt. */
public class PlusPetitDomaine implements IChoixVar {
	@Override
	public IVariable choisir(ICSP problem) {
		IVariable meilleure = null;
		int taille = Integer.MAX_VALUE;
		for (IVariable v : problem.getVars()) {
			int n = v.getDomain().size();
			if (n < taille) {
				taille = n;
				meilleure = v;
			}
		}
		return meilleure;
	}
}
