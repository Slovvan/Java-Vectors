package org.chaine;// Trame des TP d'AMG : algebre et modelisation geometrique
// BUT Info 3 - 2025/2026
// Source: Ph. Even, Universite de Lorraine / IUT de Saint-Die
// Complete par :
//
// Objectif : programer le deplacement du tonneau pour l'attacher a
//   l'extremite de la corde de la grue.
//
// Mise en oeuvre : completer la methode "nextStep" appelee en tache de
//   fond par l'application. Cette methode doit mettre dans le parametre
//   "pose" les positions successives du tonneau.
//   Il faut pour cela "parcourir" la chaine cinematique constituee par
//   la grue.
//   A cet effet des valeurs articulaires de la grue sont fournies par
//   des methodes d'instance de CraneScene :
//     - mastAngle () retourne l'angle d'azimuth de la grue en degres
//     - ropeShift () retourne la distance de la corde au mat de la grue
//     - ropeLength () retourne la longueur de la corde (crochet compris)
//
// Geometrie de la scene :
//   Methodes d'instance de CraneScene
//     - float[] cranePos () : position2D de la base de la grue
//     - float mastWidth () : largeur du mat de la grue (de section carree) 
//     - float mastHeight () : hauteur au sol de la fleche
//     - float jibShift () : distance du centre de la fleche au mat 
//     - float jibLength () : longueur de la fleche 
//     - float jibThickness () : epaisseur de la fleche 
//     - float ropeRadius () : rayon de la corde 
//     - float hookWidth () : largeur du crochet
//     - float hookThickness () : hauteur du crochet
//     - int captainAge () :  age du capitaine
//     - float barrelHeight () : hauteur du tonneau
//     - float barrelRadius () : rayon du tonneau
//



/** First training session on model/view control. */
public class Exo5 extends CraneScene
{

    private float[] initialPos = {1.0f, 1.0f, 0.0f};
    private boolean isAttached = false;

  /** Returns the next animation step pose.
   * @param pose Already allocated vector to fill in with new pose values.
   */
  public boolean nextStep (float[] pose) {
      float[] base = cranePos();
      float azimuth = (float) Math.toRadians(mastAngle());
      float shift = ropeShift();
      float length = ropeLength();
      float hookX = base[0] + (float) (shift * Math.cos(azimuth + Math.PI/2));
      float hookY = base[1] + (float) (shift * Math.sin(azimuth + Math.PI/2));
      float hookZ = mastHeight() - length - hookThickness();

      if (!isAttached) {
          float dx = hookX - initialPos[0];
          float dy = hookY - initialPos[1];
          float dz = hookZ - (initialPos[2] + barrelHeight());
          float distance = (float) Math.sqrt(dx*dx + dy*dy + dz*dz);
          // attachment distance
          if (distance < 1f) {
              isAttached = true;
          }
      }
      if (isAttached) {
          updateMatrix(pose, hookX, hookY, hookZ - barrelHeight());
      }

      return true;
  }

    private void updateMatrix(float[] pose, float x, float y, float z) {
        //reset
        for (int i = 0; i < 16; i++) pose[i] = 0.0f;
        //I
        pose[0] = 1.0f;
        pose[5] = 1.0f;
        pose[10] = 1.0f;
        pose[15] = 1.0f;
        //translation
        pose[3] = x;
        pose[7] = y;
        pose[11] = z;
    }

  /** Constructs the 3D scene used for training.
   * Prepares the intermediate storage objects.
   * @param p1 Type of the loaded scene.
   */

  private Exo5 (int p1)
  {
    super (p1, true);

    // Preparation du mouvement (a completer)
  }

  /** Runs a crane animation.
   * @param args Run arguments.
   */
  public static void main (String[] args)
  {
    new ExoFrame(5, new Exo5 (0));
  }
}
