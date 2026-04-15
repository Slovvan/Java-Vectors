package org.pixel;// Trame du TP sur les traces de base
// BUT Info 3 - 2025/2026
// Source: Ph. Even (Universite de Lorraine / IUT de Saint-Die, Dpt Info)
// Complete par X


/** Pixel de la grille.
 */
public class Pixel
{
  /** Abscisse du pixel. */
  protected int x;
  /** Ordonnee du pixel. */
  protected int y;


  /** Cree un pixel a partir de ses coordonnees.
   * @param x abscisse du pixel.
   * @param y ordonnee du pixel.
   */
  public Pixel (int x, int y)
  {
    this.x = x;
    this.y = y;
  }

  /** Fournit l'abscisse du pixel.
   * @return L'abscisse du pixel.
   */
  public int x ()
  {
    return (x);
  }

  /** Fournit l'ordonnee du pixel.
   * @return L'ordonnee du pixel.
   */
  public int y ()
  {
    return (y);
  }

  /** Fournit les pixels du segment joignant le pixel a un autre.
   * @param p Le pixel d'arrivee.
   * @return La sequence de pixels du segment.
   */
  public Pixel[] tracerSegment (Pixel p)
  {
    Pixel[] pts = {this, p};
    return (pts);
  }
  /** Fournit les pixels du segment joignant le pixel a un autre.
   * * @param p Le pixel d'arrivee.
   * @param eq Equilibrage du trace (0 = equilibre, -1 = inf, 1 = sup).
   * @return La sequence de pixels du segment.
   */
  public Pixel[] tracerSegment (Pixel p, int eq)
  {
        int x1 = this.x, y1 = this.y;
        int x2 = p.x, y2 = p.y;

        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);
        int sx = (x1 < x2) ? 1 : -1; // Direction X
        int sy = (y1 < y2) ? 1 : -1; // Direction Y

        Pixel[] pts = new Pixel[(dx > dy ? dx : dy) + 1];
        int count = 0;

        if (dx >= dy) {
            // Cas horizontal (Vecteur directeur sur X)
            // On utilise 'eq * dx' pour décaler le seuil de décision
            int e = dx + (eq * dx);
            for (int i = 0; i <= dx; i++) {
                pts[count++] = new Pixel(x1, y1);
                x1 += sx;
                e -= 2 * dy;
                if (e <= 0) {
                    y1 += sy;
                    e += 2 * dx;
                }
            }
        } else {
            // Cas vertical (Vecteur directeur sur Y)
            // On utilise 'eq * dy' pour décaler le seuil de décision
            int e = dy + (eq * dy);
            for (int i = 0; i <= dy; i++) {
                pts[count++] = new Pixel(x1, y1);
                y1 += sy;
                e -= 2 * dx;
                if (e <= 0) {
                    x1 += sx;
                    e += 2 * dy;
                }
            }
        }
        return pts;
  }
  /** Fournit les pixels du cercle dont ce pixel est le centre.
   * @param rayon rayon du cercle.
   * @return L'ensemble des pixels du cercle.
   */
  public Pixel[] tracerCercle (int rayon)
  {
    Pixel[] pts = {this, new Pixel (x + rayon, y)};
    return (pts);
  }
}
