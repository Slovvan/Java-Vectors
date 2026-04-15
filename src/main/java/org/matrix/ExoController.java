package org.matrix;

import com.jogamp.opengl.GLAutoDrawable;
import com.jogamp.opengl.util.FPSAnimator;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/** Event handler for OpenGL training. */
public class ExoController implements KeyListener
{
    /** Controlled OpenGL drawable (GLCanvas or GLJPanel). */
    private final GLAutoDrawable drawable;

    /** Controlled OpenGL context. */
    private final ExoView myView;

    /** Background animation task. */
    private final FPSAnimator animator;

    /** Constructs the event handler.
     * @param drawable OpenGL drawable (GLCanvas or GLJPanel)
     * @param myView OpenGL rendering context
     */
    public ExoController(GLAutoDrawable drawable, ExoView myView)
    {
        this.drawable = drawable;
        this.myView = myView;

        // Animator Ã  60 FPS
        animator = new FPSAnimator(drawable, 60, true);
        animator.start();
    }

    /** Invoked when a key has been pressed. */
    @Override
    public void keyPressed(KeyEvent e) {
        processKeyEvent(e, true);
    }

    /** Invoked when a key has been released. */
    @Override
    public void keyReleased(KeyEvent e) {
        processKeyEvent(e, false);
    }

    /** Invoked when a key has been typed. */
    @Override
    public void keyTyped(KeyEvent e) {
        switch (e.getKeyChar()) {
            case 'f': myView.scene().switchFrame(); break;
            case 's': myView.toggleSense(); break;
            case 'w': myView.scene().switchWind(); break;
            case 'z': myView.observer().zoomIn(); break;
            case 'Z': myView.observer().zoomOut(); break;
            case '+': myView.gear(1); break;
            case '-': myView.gear(-1); break;
            case '0': myView.gear(0); break;
        }
    }

    /** Local processing for pressed/released keys. */
    private void processKeyEvent(KeyEvent e, boolean pressed) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_Q:
            case KeyEvent.VK_ESCAPE:
                if (!pressed) System.exit(0);
                break;
            case KeyEvent.VK_SPACE:
                if (!pressed) myView.toggleAnimation();
                break;
            case KeyEvent.VK_HOME:
                if (!pressed) myView.observer().resetProjection();
                break;
            case KeyEvent.VK_UP:
                if (pressed)
                    if (e.isControlDown()) myView.observer().move(Observer.MOVE_FRONT);
                    else myView.observer().move(Observer.TURN_UP);
                else {
                    myView.observer().move(Observer.NO_FRONT_BACK_MOVE);
                    myView.observer().move(Observer.NO_UP_DOWN_TURN);
                }
                break;
            case KeyEvent.VK_DOWN:
                if (pressed)
                    if (e.isControlDown()) myView.observer().move(Observer.MOVE_BACK);
                    else myView.observer().move(Observer.TURN_DOWN);
                else {
                    myView.observer().move(Observer.NO_FRONT_BACK_MOVE);
                    myView.observer().move(Observer.NO_UP_DOWN_TURN);
                }
                break;
            case KeyEvent.VK_LEFT:
                if (pressed)
                    if (e.isControlDown()) myView.observer().move(Observer.MOVE_LEFT);
                    else myView.observer().move(Observer.TURN_LEFT);
                else {
                    myView.observer().move(Observer.NO_RIGHT_LEFT_MOVE);
                    myView.observer().move(Observer.NO_RIGHT_LEFT_TURN);
                }
                break;
            case KeyEvent.VK_RIGHT:
                if (pressed)
                    if (e.isControlDown()) myView.observer().move(Observer.MOVE_RIGHT);
                    else myView.observer().move(Observer.TURN_RIGHT);
                else {
                    myView.observer().move(Observer.NO_RIGHT_LEFT_MOVE);
                    myView.observer().move(Observer.NO_RIGHT_LEFT_TURN);
                }
                break;
            case KeyEvent.VK_PAGE_UP:
                if (pressed) myView.observer().move(Observer.MOVE_UP);
                else myView.observer().move(Observer.NO_UP_DOWN_MOVE);
                break;
            case KeyEvent.VK_PAGE_DOWN:
                if (pressed) myView.observer().move(Observer.MOVE_DOWN);
                else myView.observer().move(Observer.NO_UP_DOWN_MOVE);
                break;
        }
    }
}