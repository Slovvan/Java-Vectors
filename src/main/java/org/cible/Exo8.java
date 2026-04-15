// Trame des TP d'AMG : algebre et modelisation geometrique
// BUT Info 3 - 2025/2026
// Source: Ph. Even, Universite de Lorraine / IUT de Saint-Die
// Complete par :
//
// Objectif : programmer le deplacement du tonneau pour l'attacher a
//   l'extremite de la corde de la grue ET AUSSI la position de l'observateur
//   qui doit filmer la scene depuis l'interieur de la cabine en visant
//   le tonneau.
//   On fera l'inverse, du tonneau vers la cabine, dans une deuxieme temps.
//   
//
// Mise en oeuvre : completer la methode "nextStep" appelee en tache de
//   fond par l'application. Cette methode doit mettre dans le parametre
//   "pose" les positions successives du tonneau.
//   DE PLUS, il faut mettre a jour l'observateur a l'aide de la methode
//   "setView" de ExoScene qui retourne un tableau de 16 float correspondant
//   aux termes de la matrice de vue (a determiner).
//   La vue doit etre inversee quand le parametre "reversed" est true.
//   La position de l'observateur dans la cabine peut etre recuperee
//   par la methode getCabinViewpoint ();
//


package org.cible;
/** Fourth training session on model/view control. */
public class Exo8 extends CraneScene
{
    private float[] vis = new float[16];
    private float[] initialPos = {1.5f, 0.5f, 0.0f};
    private boolean isAttached = false;

    private float bX, bY, bZ; // Barrel Position
    private float cX, cY, cZ; // Cabin Position

  /** View matrix terms. */



  /** Gets the next animation step pose.
   * @param pose Already allocated vector to fill in with new pose values.
   */
  public boolean nextStep (float[] pose)
  {
    // Deplacement du tonneau (reprendre Exo 3)
      float[] base = cranePos();
      float azimuth = (float) Math.toRadians(mastAngle());
      float elevation = (float) Math.toRadians(jibAngle());
      float shift = ropeShift();
      float length = ropeLength();

      float horizontalDist = shift * (float) Math.cos(elevation);
      float verticalGain = shift * (float) Math.sin(elevation);

      // Calculate current hook coordinates
      float hX = base[0] + (float) (horizontalDist * Math.cos(azimuth + Math.PI / 2));
      float hY = base[1] + (float) (horizontalDist * Math.sin(azimuth + Math.PI / 2));
      float hZ = mastHeight() + verticalGain - length - hookThickness();

      // 2. Attachment Logic
      if (!isAttached) {
          float dx = hX - initialPos[0];
          float dy = hY - initialPos[1];
          float dz = hZ - (initialPos[2] + barrelHeight());
          float distance = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
          if (distance < 10f) isAttached = true;
      }

      // 3. Update Barrel and Cabin tracking variables
      if (isAttached) {
          bX = hX; bY = hY; bZ = hZ - barrelHeight();
      } else {
          bX = initialPos[0]; bY = initialPos[1]; bZ = initialPos[2];
      }

      float[] cabin = getCabinViewpoint(); // Defined in RopewayScene
      if (cabin != null) {
          cX = cabin[0]; cY = cabin[1]; cZ = cabin[2];
      }

      updateBarrelMatrix(pose, bX, bY, bZ);
      return true;
  }
    private void updateMatrix(float[] pose, float x, float y, float z) {
        for (int i = 0; i < 16; i++) pose[i] = 0.0f;
        pose[0] = 1f; pose[5] = 1f; pose[10] = 1f; pose[15] = 1f;
        pose[3] = x; pose[7] = y; pose[11] = z;
    }

  /** Returns the viewing matrix to be immediately applied.
   * @param reverse Viewing sense: direct if false.
   */
  public float[] setView (boolean reverse)
  {
    // Fournit la matrice de vue
    // POUR L'INSTANT UNE MATRICE PAR DEFAUT
      float eyeX, eyeY, eyeZ;
      float targetX, targetY, targetZ;
      if (!reverse) {
          eyeX = cX; eyeY = cY; eyeZ = cZ;
          targetX = bX; targetY = bY; targetZ = bZ + (barrelHeight() / 2.0f);
      } else {
          eyeX = bX; eyeY = bY; eyeZ = bZ + (barrelHeight() / 2.0f);
          targetX = cX; targetY = cY; targetZ = cZ;
      }

      float zx = eyeX - targetX, zy = eyeY - targetY, zz = eyeZ - targetZ;
      float lenZ = (float) Math.sqrt(zx * zx + zy * zy + zz * zz);
      if (lenZ > 0) { zx /= lenZ; zy /= lenZ; zz /= lenZ; }
      float xx = -zy, xy = zx, xz = 0;
      float lenX = (float) Math.sqrt(xx * xx + xy * xy + xz * xz);
      if (lenX > 0) { xx /= lenX; xy /= lenX; }
      float yx = (zy * xz) - (zz * xy);
      float yy = (zz * xx) - (zx * xz);
      float yz = (zx * xy) - (zy * xx);
      vis[0] = xx; vis[1] = xy; vis[2] = xz;
      vis[3] = -(xx * eyeX + xy * eyeY + xz * eyeZ);
      vis[4] = yx; vis[5] = yy; vis[6] = yz;
      vis[7] = -(yx * eyeX + yy * eyeY + yz * eyeZ);

      vis[8] = zx; vis[9] = zy; vis[10] = zz;
      vis[11] = -(zx * eyeX + zy * eyeY + zz * eyeZ);

      vis[12] = 0; vis[13] = 0; vis[14] = 0; vis[15] = 1.0f;

      return vis;
  }
    private void updateBarrelMatrix(float[] pose, float x, float y, float z) {
        for (int i = 0; i < 16; i++) pose[i] = 0.0f;
        pose[0] = 1f; pose[5] = 1f; pose[10] = 1f; pose[15] = 1f; // Identity
        pose[3] = x; pose[7] = y; pose[11] = z; // Row-major translation
    }

  /** Constructs the 3D scene used for training.
   * Prepares the intermediate storage objects.
   * @param p1 Type of the loaded scene.
   * @param rw Type of the loaded scene.
   * @param xw Extension orientation.
   */
  private Exo8 (int p1, boolean rw, boolean xw)
  {
    super (p1, true);
    addRopeway (xw);

    // Preparation du mouvement
    // UNE MATRICE DE VUE PAR DEFAUT
    for (int i = 0; i < 16; i++) vis[i] = 0.f;
    vis[8] = 1.f;
    vis[1] = 1.f;
    vis[6] = 1.f;
    vis[7] = -1.5f;
    vis[11] = -5.f;
    vis[15] = 1.f;
  }

  /** Runs a crane animation.
   * @param args Run arguments.
   */
  public static void main (String[] args)
  {
    new ExoFrame (8, new Exo8 (args.length == 1
                               && args[0].equals ("stop") ? 0 : 1,
                               true, false));
  }
}
