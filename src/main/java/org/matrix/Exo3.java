package org.matrix;// Trame des TP d'AMG : transformations geometriques
// BUT Info 3 - 2025/2026
// Source: Ph. Even, Universite de Lorraine / IUT de Saint-Die
// Modifie par :
//
// Objectif : idem Exo2 + mouvement pendulaire :
//   Programer le deplacement de la cabine de telepherique
//   pour suivre le fil de sa position de depart a sa position d'arrivee.
//   Le mouvement est declenche par la barre d'espacement.
//   Il doit s'arreter a l'arrivee et reprendre depuis le point de depart
//   apres un nouvel appui de la barre d'espacement.
//
// EN PLUS D'EXO2 : Le trajet doit s'accompagner d'un mouvement pendulaire
//   autour du cable sous la forme de deux cycles sinusoidaux d'une
//   amplitude de 40 degres.
//
// Mise en oeuvre : idem Exo2 EN UTILISANT LA CLASSE MATRIX (A COMPLETER)
//   Completer la methode "nextStep" appelee en tache de
//   fond par l'application. Cette methode doit mettre dans le parametre
//   "pose" les positions successives de la cabine. Une position est codee
//   sous la forme d'une matrice homogene 4x4 avec une convention vecteur
//   colonne.
//   Le parametre "pose" vehicule les termes ligne par ligne de la matrice.
//   Quand la methode "nextStep" retourne "FAUX", le mouvement s'arrete.
//
//
// ATTENTION : IL FAUT COMMENCER PAR COMPLETER LA CLASSE MATRICE
//



/** Third training session on geometric transforms. */
public class Exo3 extends RopewayScene
{
  /** Roll motion amplitude (degrees). */
  private final float MAX_ROLL = 40.0f;
  /** Number of roll cycles. */
  private final int NB_CYCLES = 2;

  /** Ropeway run length. */
  private float distance = 0.0f;
  /** Cosine of roll angle. */
  private float cosTheta = 1.0f;
  /** Sine of roll angle. */
  private float sinTheta = 0.0f;


  /** Returns the next animation step pose.
   * @param pose Already allocated vector to fill in with new pose values.
   */
  public boolean nextStep (float[] pose)
  {
      // 1. Calcular la dirección del cable para la rotación inicial
      float[] start = cableStart();
      float[] inter = cableInter();
      float dx = inter[0] - start[0];
      float dy = inter[1] - start[1];
      float dist2D = (float) Math.sqrt(dx * dx + dy * dy);

      float cosYaw = dx / dist2D;
      float sinYaw = dy / dist2D;

      // 2. Incrementar distancia
      distance += ropewaySpeed();
      if (distance > cableLength()) {
          distance = 0.0f;
          return false; // Se detiene al final
      }

      // 3. Calcular ángulo pendular (Roll)
      // 2 ciclos = 4*PI. Ángulo = MAX_ROLL * sin(4 * PI * avance_relativo)
      float ratio = distance / cableLength();
      float rollAngle = MAX_ROLL * (float) Math.sin(NB_CYCLES * 2 * Math.PI * ratio);

      // 4. Componer la matriz final: T_inicio * R_cable * T_avance * R_pendular
      Matrix res = new Matrix(start[0], start[1], cableHeight()); // Llevar al inicio
      res.mult(new Matrix('Z', cosYaw, sinYaw));                  // Orientar con el cable
      res.mult(new Matrix(distance, 0, 0));                       // Avanzar por el cable (eje X local)
      res.mult(new Matrix('X', rollAngle));                       // Oscilación pendular

      res.toArray(pose);
      return true;
  }


  /** Constructs the 3D scene used for the present exercice.
   * Prepares temporary storage for cabin motion computation.
   * @param p1 Type of the loaded scene.
   * @param p2 Parameters of the loaded scene.
   */
  private Exo3 (int p1, String[] p2)
  {
    super (p1, true, p2);

    // Preparation du mouvement (a completer)
  }


  /** Runs a cabin animation.
   * @param args Run arguments.
   */
  public static void main (String[] args)
  {
    new ExoFrame(3, new Exo3 (1, args));
  }
}
