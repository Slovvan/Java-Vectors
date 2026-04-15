// Trame des TP d'AMG : algebre et modelisation geometrique
// BUT Info 3 - 2025/2026
// Source: Ph. Even, Universite de Lorraine / IUT de Saint-Die
//
// Objectif : programmer le deplacement du tonneau pour l'attacher a
//   l'extremite de la corde de la grue ET AUSSI l'orientation de
//   l'observateur pour suivre en continu le tonneau.
//
// Mise en oeuvre : completer la methode "nextStep" appelee en tache de
//   fond par l'application. Cette methode doit mettre dans le parametre
//   "pose" les positions successives du tonneau.
//
//   DE PLUS, il faut mettre a jour l'observateur a l'aide de la methode
//   "setView" de ExoScene qui retourne un tableau de 16 float correspondant
//   aux termes de la matrice de vue (a determiner).
//   Cette matrice donne la position/orientation de la scene par rapport
//   a l'observateur.
//
//   En plus des valeurs articulaires et de la geometrie de la grue,
//   on dispose de la position de l'observateur fournie par une methode
//   d'instance de ExoScene
//     - void getCameraPosition (float[] vp) :
//          place dans vp les coordonnees du centre de projection
//


package org.cible;
/** Third training session on model/view control. */
public class Exo7 extends CraneScene
{
  /** View matrix terms. */
  private float[] vis = new float[16];
    private float[] initialPos = {1.5f, 0.5f, 0.0f}; // Set a fixed start point
    private boolean isAttached = false;
    //barrel position
    private float bX, bY, bZ;

  /** Returns the next animation step pose.
   * @param pose Already allocated vector to fill in with new pose values.
   */
  public boolean nextStep (float[] pose)
  {
      float[] base = cranePos();
      float azimuth = (float) Math.toRadians(mastAngle());
      float elevation = (float) Math.toRadians(jibAngle());
      float shift = ropeShift();
      float length = ropeLength();

      float horiz = shift * (float) Math.cos(elevation);
      float vert = shift * (float) Math.sin(elevation);

      float hX = base[0] + (float) (horiz * Math.cos(azimuth + Math.PI / 2));
      float hY = base[1] + (float) (horiz * Math.sin(azimuth + Math.PI / 2));
      float hZ = mastHeight() + vert - length - hookThickness();

      // 2. Attachment Logic
      if (!isAttached) {
          float dx = hX - initialPos[0];
          float dy = hY - initialPos[1];
          float dz = hZ - (initialPos[2] + barrelHeight());
          float dist = (float) Math.sqrt(dx*dx + dy*dy + dz*dz);
          if (dist < 10f) isAttached = true; // Reduced from 10f for realism
      }

      if (isAttached) {
          bX = hX; bY = hY; bZ = hZ - barrelHeight();
      } else {
          bX = initialPos[0]; bY = initialPos[1]; bZ = initialPos[2];
      }

      updateMatrix(pose, bX, bY, bZ);
      return true;
  }

    private void updateMatrix(float[] pose, float x, float y, float z) {
        for (int i = 0; i < 16; i++) pose[i] = 0.0f;
        pose[0] = 1f; pose[5] = 1f; pose[10] = 1f; pose[15] = 1f;
        pose[3] = x; pose[7] = y; pose[11] = z;
    }

  /** Returns the viewing matrix to be immediately applied.
   * @param reverse Unused here.
   */
  public float[] setView (boolean reverse)
  {
      float[] eye = new float[3];
      getCameraPosition(eye); // Get where the camera is

      // Target is the barrel center (adjust Z to look at middle of barrel)
      float tX = bX, tY = bY, tZ = bZ + (barrelHeight() / 2.0f);

      // 1. Vector Z (Forward: Eye - Target)
      float zx = eye[0] - tX, zy = eye[1] - tY, zz = eye[2] - tZ;
      float lenZ = (float) Math.sqrt(zx*zx + zy*zy + zz*zz);
      zx /= lenZ; zy /= lenZ; zz /= lenZ;

      // 2. Vector X (Right: WorldUp cross Z)
      // World Up is (0,0,1)
      float xx = -zy, xy = zx, xz = 0;
      float lenX = (float) Math.sqrt(xx*xx + xy*xy + xz*xz);
      if (lenX > 0) { xx /= lenX; xy /= lenX; }

      // 3. Vector Y (Up: Z cross X)
      float yx = (zy * xz) - (zz * xy);
      float yy = (zz * xx) - (zx * xz);
      float yz = (zx * xy) - (zy * xx);

      // 4. Build Row-Major View Matrix
      // Row 0: Right vector + translation
      vis[0] = xx; vis[1] = xy; vis[2] = xz;
      vis[3] = -(xx * eye[0] + xy * eye[1] + xz * eye[2]);

      // Row 1: Up vector + translation
      vis[4] = yx; vis[5] = yy; vis[6] = yz;
      vis[7] = -(yx * eye[0] + yy * eye[1] + yz * eye[2]);

      // Row 2: Back vector + translation
      vis[8] = zx; vis[9] = zy; vis[10] = zz;
      vis[11] = -(zx * eye[0] + zy * eye[1] + zz * eye[2]);

      // Row 3: Standard
      vis[12] = 0; vis[13] = 0; vis[14] = 0; vis[15] = 1.0f;

      return vis;
  }

  /** Constructs the 3D scene used for training.
   * Prepares the intermediate storage objects.
   * @param p1 Type of the loaded scene.
   */
  private Exo7 (int p1)
  {
    super (p1, true);
      bX = initialPos[0]; bY = initialPos[1]; bZ = initialPos[2];
    // Preparation du mouvement
    // MATRICE DE VUE PAR DEFAUT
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
    new ExoFrame (7, new Exo7 (args.length == 1
                               && args[0].equals ("stop") ? 0 : 1));
  }
}
