package gui;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import javax.swing.JFrame;
import java.awt.event.WindowListener;

public class MainFrameTest {

    @Test
    public void testWindowClosingPolicy() {
        MainApplicationFrame frame = new MainApplicationFrame();

        Assertions.assertEquals(JFrame.DO_NOTHING_ON_CLOSE, frame.getDefaultCloseOperation());

        WindowListener[] listeners = frame.getWindowListeners();
        Assertions.assertTrue(listeners.length > 0);
    }
}