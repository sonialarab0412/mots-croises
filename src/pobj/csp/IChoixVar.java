package pobj.csp;

/** Décide quelle variable fixer en premier. */
public interface IChoixVar {
	IVariable choisir(ICSP problem);
}
