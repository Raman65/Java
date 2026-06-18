import java.applet.Applet;
import java.awt.Graphics; // <--- Changed from java.graphics to java.awt

/* <applet code="WelcomeApplet.class" width="400" height="200">
</applet>
*/

@SuppressWarnings("removal")
public class WelcomeApplet extends Applet {
    @Override
    public void paint(Graphics g) {
        g.drawString("Welcome to JavaProgramming!", 50, 100);
    }
}