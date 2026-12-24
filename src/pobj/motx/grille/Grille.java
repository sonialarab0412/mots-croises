package pobj.motx.grille;

public class Grille {
	private Case [][] cases;
	
	public Grille( int hauteur, int largeur) {
		cases = new Case[hauteur][largeur];
		for(int i=0; i<hauteur; i++) {
			for (int j=0; j<largeur; j++) {
				cases[i][j]= new Case (i,j,' ');
			}
		}
	}
	
	public Case getCase(int lig, int col) {
		return cases[lig][col];
	}
	
	
	 @Override
	public String toString() {
		return GrilleLoader.serialize (this, false);		
	}
	
	public int nbLig () {
		return cases.length;
	}
	
	public int nbCol() {
		return cases[0].length;
	}
	
	public Grille copy() {
		Grille gcopy = new Grille(this.nbLig(), this.nbCol());
		for(int i=0; i<this.nbLig(); i++) {
			for (int j=0; j<this.nbCol(); j++) {
				gcopy.cases[i][j].setChar((getCase(i,j).getChar()));
			}
		}
		return gcopy;
	}
	
}
