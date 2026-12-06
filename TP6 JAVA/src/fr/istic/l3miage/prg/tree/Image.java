package fr.istic.l3miage.prg.tree;

import fr.istic.l3miage.prg.tree_util.Iterator;
import java.util.Scanner;

import fr.istic.l3miage.prg.tree_util.AbstractImage;
import fr.istic.l3miage.prg.tree_util.Node;

/**
 * @author CHEUKAP TATOUN Christian Regis et Enzo LEBAS
 * @version 5.0
 * @since 2023-09-23
 * 
 *        Classe décrivant les images en noir et blanc de 256 sur 256 pixels
 *        sous forme d'arbres binaires.
 * 
 */

public class Image extends AbstractImage {
	private static final Scanner standardInput = new Scanner(System.in);

	public Image() {
		super();
	}

	public static void closeAll() {
		standardInput.close();
	}

	/**
	 * this devient identique à image2.
	 *
	 * @param image2 image à copier
	 *
	 * @pre !image2.isEmpty()
	 */
	@Override
	public void affect(AbstractImage image2) {
		if (this != image2) {
			Iterator<Node> it1 = this.iterator();
			it1.clear();
			Iterator<Node> it2 = image2.iterator();
			affectAux(it1, it2);
		}
	}

	private void affectAux(Iterator<Node> it1, Iterator<Node> it2) {

		if (it2.getValue() == Node.TWO) {
			it1.addValue(it2.getValue());
			it1.goLeft();
			it2.goLeft();
			affectAux(it1, it2);
			it1.goUp();
			it2.goUp();
			it1.goRight();
			it2.goRight();
			affectAux(it1, it2);
			it1.goUp();
			it2.goUp();
		} else {
			it1.addValue(it2.getValue());
		}
	}

	/**
	 * this devient rotation de image2 à 180 degrés.
	 *
	 * @param image2 image pour rotation
	 * @pre !image2.isEmpty()
	 */
	@Override
	public void rotate180(AbstractImage image2) {
		Iterator<Node> it1 = this.iterator();
		it1.clear();
		Iterator<Node> it2 = image2.iterator();
		rotate180Aux(it1, it2);
	}

	private void rotate180Aux(Iterator<Node> it1, Iterator<Node> it2) {
		if (it2.getValue() != Node.TWO) {
			it1.addValue(it2.getValue());
		} else {
			it1.addValue(it2.getValue());
			it1.goLeft();
			it2.goRight();
			rotate180Aux(it1, it2);
			it1.goUp();
			it2.goUp();
			it1.goRight();
			it2.goLeft();
			rotate180Aux(it1, it2);
			it1.goUp();
			it2.goUp();
		}
	}

	/**
	 * this devient inverse vidéo de this, pixel par pixel.
	 *
	 * @pre !image.isEmpty()
	 */
	@Override
	public void videoInverse() {
		if (!this.isEmpty()) {
			Iterator<Node> it = this.iterator();
			videoInverseAux(it);
		}
	}

	private void videoInverseAux(Iterator<Node> it) {
		// Appliquer la verification plutot que it.getValue().state != 2 ou on peut
		// aussi utilser
		// it.getValue() != Node.TWO
		if (it.getValue() == Node.TWO) {
			it.goLeft();
			videoInverseAux(it);
			it.goUp();
			it.goRight();
			videoInverseAux(it);
			it.goUp();
		}
		if (it.getValue() == Node.ONE) {
			it.setValue(Node.ZERO);
			return;
		}
		if (it.getValue() == Node.ZERO) {
			it.setValue(Node.ONE);
		}
	}

	/**
	 * this devient image miroir verticale de image2.
	 *
	 * @param image2 image à agrandir
	 * @pre !image2.isEmpty()
	 */
	@Override
	public void mirrorV(AbstractImage image2) {
		Iterator<Node> it1 = this.iterator();
		it1.clear();
		Iterator<Node> it2 = image2.iterator();
		mirrorVAux(it1, it2, false);
	}

	/**
	 * @param it1      itérateur de this
	 * @param it2      itérateur de image2
	 * @param isMirror true si on est dans le un decoupage vertical, false pour le
	 *                 decoupage horizontal
	 */
	private void mirrorVAux(Iterator<Node> it1, Iterator<Node> it2, boolean isMirror) {
		Node value = it2.getValue();

		if (value != Node.TWO) {
			it1.addValue(value);
			return;
		}

		it1.addValue(Node.TWO);
		if (!isMirror) {
			it1.goRight();
			it2.goLeft();
			mirrorVAux(it1, it2, true);

			it1.goUp();
			it2.goUp();
			it1.goLeft();
			it2.goRight();
			mirrorVAux(it1, it2, true);
		} else {
			it1.goLeft();
			it2.goLeft();
			mirrorVAux(it1, it2, false);

			it1.goUp();
			it2.goUp();
			it1.goRight();
			it2.goRight();
			mirrorVAux(it1, it2, false);
		}

		it1.goUp();
		it2.goUp();
	}

	/**
	 * this devient image miroir horizontale de image2.
	 *
	 * @param image2 image à agrandir
	 * @pre !image2.isEmpty()
	 */
	@Override
	public void mirrorH(AbstractImage image2) {
		Iterator<Node> it1 = this.iterator();
		it1.clear();
		Iterator<Node> it2 = image2.iterator();
		mirrorHAux(it1, it2, true);
	}

	/**
	 * 
	 * @param it1      itérateur de this
	 * @param it2      itérateur de image2
	 * @param isMirror true si on est sur un decoupage vertical et false pour un
	 *                 decoupage horizontal
	 */
	private void mirrorHAux(Iterator<Node> it1, Iterator<Node> it2, boolean isMirror) {
		Node value = it2.getValue();

		if (value == Node.TWO) {
			it1.addValue(Node.TWO);

			if (!isMirror) {
				it1.goLeft();
				it2.goRight();
				mirrorHAux(it1, it2, true);

				it1.goUp();
				it2.goUp();
				it1.goRight();
				it2.goLeft();
				mirrorHAux(it1, it2, true);
			} else {
				it1.goLeft();
				it2.goLeft();
				mirrorHAux(it1, it2, false);

				it1.goUp();
				it2.goUp();
				it1.goRight();
				it2.goRight();
				mirrorHAux(it1, it2, false);
			}

			it1.goUp();
			it2.goUp();
		} else if (value == Node.ONE) {
			it1.addValue(Node.ONE);
		} else if (value == Node.ZERO) {
			it1.addValue(Node.ZERO);
		}
	}

	/**
	 * this devient quart supérieur gauche de image2.
	 *
	 * @param image2 image à agrandir
	 * 
	 * @pre !image2.isEmpty()
	 */
	@Override
	public void zoomIn(AbstractImage image2) {
		Iterator<Node> it1 = this.iterator();
		it1.clear();
		Iterator<Node> it2 = image2.iterator();
		zoomInAux(it1, it2, 1);
	}

	private void zoomInAux(Iterator<Node> it1, Iterator<Node> it2, int index) {
		if (it2.getValue() == Node.TWO) {
			if (index <= 2) {
				it2.goLeft();
				zoomInAux(it1, it2, index + 1);

			} else {
				it1.addValue(it2.getValue());
				it1.goLeft();
				it2.goLeft();
				zoomInAux(it1, it2, index + 1);
				it1.goUp();
				it2.goUp();
				it1.goRight();
				it2.goRight();
				zoomInAux(it1, it2, index + 1);
				it1.goUp();
				it2.goUp();
			}
		} else {
			if (it2.getValue() == Node.ZERO) {
				it1.addValue(Node.ZERO);
			}
			if (it2.getValue() == Node.ONE) {
				it1.addValue(Node.ONE);
			}
		}

	}

	/**
	 * Le quart supérieur gauche de this devient image2, le reste de this devient
	 * éteint.
	 * 
	 * @param image2 image à réduire
	 * @pre !image2.isEmpty()
	 */
	@Override
	public void zoomOut(AbstractImage image2) {
		Iterator<Node> it = image2.iterator();
		Iterator<Node> itthis = this.iterator();
		itthis.clear();

		itthis.addValue(Node.fromState(2));
		itthis.goRight();
		itthis.addValue(Node.fromState(0));
		itthis.goUp();

		itthis.goLeft();
		itthis.addValue(Node.fromState(2));
		itthis.goRight();
		itthis.addValue(Node.fromState(0));
		itthis.goUp();

		itthis.goLeft();
		int r = zoomOutAux(it, itthis, 0);

		// Image réduite éteinte : tout this est éteint, une seule feuille
		if (r == 0) {
			itthis.goUp();
			itthis.goUp();
			itthis.clear();
			itthis.addValue(Node.fromState(0));
		}
	}

	/**
	 * Écrit la réduction de it dans itthis et retourne la valeur du nœud écrit
	 * (0, 1 ou 2). itthis termine sur le nœud écrit, it sur le nœud de départ.
	 */
	private int zoomOutAux(Iterator<Node> it, Iterator<Node> itthis, int hauteur) {
		int s = it.getValue().state;
		if (s != 2) {
			itthis.addValue(Node.fromState(s));
			return s;
		}
		if (hauteur == 14) { // bloc 2x2 mixte -> un pixel
			int r = compteAllume(it, hauteur) >= 2 ? 1 : 0;
			itthis.addValue(Node.fromState(r));
			return r;
		}

		itthis.addValue(Node.fromState(2));

		it.goLeft();
		itthis.goLeft();
		int gauche = zoomOutAux(it, itthis, hauteur + 1);
		it.goUp();
		itthis.goUp();

		it.goRight();
		itthis.goRight();
		int droit = zoomOutAux(it, itthis, hauteur + 1);
		it.goUp();
		itthis.goUp();

		if (gauche == droit && gauche != 2) { // deux feuilles identiques -> une seule
			itthis.clear();
			itthis.addValue(Node.fromState(gauche));
			return gauche;
		}
		return 2;
	}

	private int compteAllume(Iterator<Node> it, int hauteur) {
		int s = it.getValue().state;
		if (s == 1)
			return 1 << (16 - hauteur);
		if (s == 0)
			return 0;
		it.goLeft();
		int n = compteAllume(it, hauteur + 1);
		it.goUp();
		it.goRight();
		n += compteAllume(it, hauteur + 1);
		it.goUp();
		return n;
	}

	/**
	 * this devient l'intersection de image1 et image2 au sens des pixels allumés.
	 * 
	 * @pre !image1.isEmpty() && !image2.isEmpty()
	 * 
	 * @param image1 premiere image
	 * @param image2 seconde image
	 */
	@Override
	public void intersection(AbstractImage image1, AbstractImage image2) {
		Iterator<Node> it1 = this.iterator();
		it1.clear();
		Iterator<Node> it2 = image1.iterator();
		Iterator<Node> it3 = image2.iterator();
		intersectionAux(it1, it2, it3);
	}

	private void intersectionAux(Iterator<Node> it1, Iterator<Node> it2, Iterator<Node> it3) {
		if (it2.getValue() == Node.ZERO || it3.getValue() == Node.ZERO) {
			it1.addValue(Node.ZERO);
			return;
		}
		if (it2.getValue() == Node.ONE) {
			affectAux(it1, it3);
			return;
		}
		if (it3.getValue() == Node.ONE) {
			affectAux(it1, it2);
			return;
		}

		it1.addValue(Node.TWO);
		it2.goLeft();
		it3.goLeft();
		it1.goLeft();
		intersectionAux(it1, it2, it3);
		it2.goUp();
		it3.goUp();
		it1.goUp();
		it2.goRight();
		it3.goRight();
		it1.goRight();
		intersectionAux(it1, it2, it3);
		it2.goUp();
		it3.goUp();
		it1.goUp();
		fusion(it1);
	}

	/**
	 * Fusionne les nœuds fils de it si leur valeur est identique.
	 * 
	 * @param it itérateur sur le nœud à fusionner
	 */
	private void fusion(Iterator<Node> it) {
		it.goLeft();
		Node left = it.getValue();
		it.goUp();
		it.goRight();
		Node right = it.getValue();
		it.goUp();

		if (left != Node.TWO && left == right) {
			it.clear();
			it.addValue(left);
		}
	}

	/**
	 * this devient l'union de image1 et image2 au sens des pixels allumés.
	 * 
	 * @pre !image1.isEmpty() && !image2.isEmpty()
	 * 
	 * @param image1 premiere image
	 * @param image2 seconde image
	 */
	@Override
	public void union(AbstractImage image1, AbstractImage image2) {
		Iterator<Node> it1 = this.iterator();
		it1.clear();
		Iterator<Node> it2 = image1.iterator();
		Iterator<Node> it3 = image2.iterator();
		unionAux(it1, it2, it3);
	}

	private void unionAux(Iterator<Node> it1, Iterator<Node> it2, Iterator<Node> it3) {
		if (it2.getValue() == Node.ONE || it3.getValue() == Node.ONE) {
			it1.addValue(Node.ONE);
			return;
		}
		if (it2.getValue() == Node.ZERO) {
			affectAux(it1, it3);
			return;
		}
		if (it3.getValue() == Node.ZERO) {
			affectAux(it1, it2);
			return;
		}

		it1.addValue(Node.TWO);
		it2.goLeft();
		it3.goLeft();
		it1.goLeft();
		unionAux(it1, it2, it3);
		it2.goUp();
		it3.goUp();
		it1.goUp();
		it2.goRight();
		it3.goRight();
		it1.goRight();
		unionAux(it1, it2, it3);
		it2.goUp();
		it3.goUp();
		it1.goUp();
		fusion(it1);
	}

	/**
	 * Attention : cette fonction ne doit pas utiliser la commande isPixelOn
	 * 
	 * @return true si tous les points de la forme (x, x) (avec 0 <= x <= 255)
	 *         sont allumés dans this, false sinon
	 */
	@Override
	public boolean testDiagonal() {
		Iterator<Node> it = this.iterator();
		return testDiagonalAux(it, 0, 0, 0, 255, 255);
	}

	private boolean testDiagonalAux(Iterator<Node> it, int rank, int xMin, int yMin, int xMax, int yMax) {
		if (Math.max(xMin, yMin) > Math.min(xMax, yMax)) {
			return true;
		}
		if (it.getValue() == Node.ONE) {
			return true;
		}
		if (it.getValue() == Node.ZERO) {
			return false;
		}

		boolean first;
		boolean second;
		if (rank % 2 == 0) {
			int yMiddle = (yMin + yMax) / 2;
			it.goLeft();
			first = testDiagonalAux(it, rank + 1, xMin, yMin, xMax, yMiddle);
			it.goUp();
			if (!first) {
				return false;
			}
			it.goRight();
			second = testDiagonalAux(it, rank + 1, xMin, yMiddle + 1, xMax, yMax);
			it.goUp();
		} else {
			int xMiddle = (xMin + xMax) / 2;
			it.goLeft();
			first = testDiagonalAux(it, rank + 1, xMin, yMin, xMiddle, yMax);
			it.goUp();
			if (!first) {
				return false;
			}
			it.goRight();
			second = testDiagonalAux(it, rank + 1, xMiddle + 1, yMin, xMax, yMax);
			it.goUp();
		}
		return second;
	}

	/**
	 * @param x abscisse du point
	 * @param y ordonnée du point
	 * @pre !this.isEmpty()
	 * @return true, si le point (x, y) est allumé dans this, false sinon
	 */
	@Override
	public boolean isPixelOn(int x, int y) {
		Iterator<Node> it = this.iterator();
		return isPixelOnAux(it, 0, x, y, 0, 0, 255, 255);
	}

	private boolean isPixelOnAux(Iterator<Node> it, int rank, int x, int y, int xMin, int yMin, int xMax, int yMax) {
		if (it.getValue() == Node.ONE) {
			return true;
		}
		if (it.getValue() == Node.ZERO) {
			return false;
		}
		if (rank % 2 == 0) {
			int yMiddle = (yMin + yMax) / 2;
			if (y <= yMiddle) {
				it.goLeft();
				return isPixelOnAux(it, rank + 1, x, y, xMin, yMin, xMax, yMiddle);
			} else {
				it.goRight();
				return isPixelOnAux(it, rank + 1, x, y, xMin, yMiddle + 1, xMax, yMax);
			}
		} else {
			int xMiddle = (xMin + xMax) / 2;
			if (x <= xMiddle) {
				it.goLeft();
				return isPixelOnAux(it, rank + 1, x, y, xMin, yMin, xMiddle, yMax);
			} else {
				it.goRight();
				return isPixelOnAux(it, rank + 1, x, y, xMiddle + 1, yMin, xMax, yMax);
			}
		}
	}

	/**
	 * @param x1 abscisse du premier point
	 * @param y1 ordonnée du premier point
	 * @param x2 abscisse du deuxième point
	 * @param y2 ordonnée du deuxième point
	 * @pre !this.isEmpty()
	 * @return true si les deux points (x1, y1) et (x2, y2) sont représentés par la
	 *         même feuille de this, false sinon
	 */
	@Override
	public boolean sameLeaf(int x1, int y1, int x2, int y2) {
		Iterator<Node> it = this.iterator();
		if (x1 == x2 && y1 == y2) {
			return true;
		}
		return sameLeafAux(it, 0, x1, y1, x2, y2, 0, 0, 255, 255);
	}

	private boolean sameLeafAux(Iterator<Node> it, int rank, int x1, int y1, int x2, int y2, int xMin, int yMin,
			int xMax, int yMax) {
		if (it.getValue() != Node.TWO) {
			return true;
		}
		if (rank % 2 == 0) {
			int yMiddle = (yMin + yMax) / 2;
			if (y1 <= yMiddle && y2 <= yMiddle) {
				it.goLeft();
				return sameLeafAux(it, rank + 1, x1, y1, x2, y2, xMin, yMin, xMax, yMiddle);
			} else if (y1 > yMiddle && y2 > yMiddle) {
				it.goRight();
				return sameLeafAux(it, rank + 1, x1, y1, x2, y2, xMin, yMiddle + 1, xMax, yMax);
			} else {
				return false;
			}
		} else {
			int xMiddle = (xMin + xMax) / 2;
			if (x1 <= xMiddle && x2 <= xMiddle) {
				it.goLeft();
				return sameLeafAux(it, rank + 1, x1, y1, x2, y2, xMin, yMin, xMiddle, yMax);
			} else if (x1 > xMiddle && x2 > xMiddle) {
				it.goRight();
				return sameLeafAux(it, rank + 1, x1, y1, x2, y2, xMiddle + 1, yMin, xMax, yMax);
			} else {
				return false;
			}
		}
	}

	/**
	 * @param image2 autre image
	 * @pre !this.isEmpty() && !image2.isEmpty()
	 * @return true si this est incluse dans image2 au sens des pixels allumés false
	 *         sinon
	 */
	@Override
	public boolean isIncludedIn(AbstractImage image2) {
		Iterator<Node> it1 = this.iterator();
		Iterator<Node> it2 = image2.iterator();
		return isIncludedInAux(it1, it2);
	}

	private boolean isIncludedInAux(Iterator<Node> it1, Iterator<Node> it2) {
		if (it1.getValue() == Node.ZERO) {
			return true;
		}
		if (it2.getValue() == Node.ONE) {
			return true;
		}
		if (it1.getValue() == Node.TWO && it2.getValue() == Node.TWO) {
			it1.goLeft();
			it2.goLeft();
			boolean leftPart = isIncludedInAux(it1, it2);
			it1.goUp();
			it2.goUp();
			it1.goRight();
			it2.goRight();
			boolean rightPart = isIncludedInAux(it1, it2);
			it1.goUp();
			it2.goUp();
			return leftPart && rightPart;
		}
		return false;
	}
}