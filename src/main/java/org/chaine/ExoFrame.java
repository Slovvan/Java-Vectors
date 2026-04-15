package org.chaine;

import java.awt.Color;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;

import com.jogamp.opengl.GLProfile;
import com.jogamp.opengl.GLCapabilities;
import com.jogamp.opengl.awt.GLJPanel;

/** Main window for training. */
public class ExoFrame extends JFrame
{
    /** Creates a Swing Frame with OpenGL context.
     * @param num Training identifier.
     * @param scene Scene to be displayed.
     */
    public ExoFrame(int num, ExoScene scene)
    {
        super("Chaines et cameras - Exo " + num);

        // Initialisation OpenGL (important sous Windows)
        GLProfile.initSingleton();
        GLProfile profile = GLProfile.get(GLProfile.GL2);
        GLCapabilities caps = new GLCapabilities(profile);

        // OpenGL display area (robuste)
        GLJPanel panel = new GLJPanel(caps);

        // View (OpenGL rendering)
        ExoView myView = new ExoView(scene);
        panel.addGLEventListener(myView);

        // Controller (keyboard, mouse, etc.)
        ExoController myController = new ExoController(panel, myView);
        panel.addKeyListener(myController);

        // Window closing behavior
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        // Frame setup
        add(panel);
        setSize(600, 600);
        setLocation(0, 0);
        getContentPane().setBackground(Color.white);
        setVisible(true);

        // Focus clavier
        panel.requestFocusInWindow();
    }
}