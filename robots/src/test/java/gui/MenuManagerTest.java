package gui;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import javax.swing.JMenuBar;

public class MenuManagerTest {
    @Test
    public void testGenerateMenuBar() {
        MainApplicationFrame frame = new MainApplicationFrame();
        MenuManager menuManager = new MenuManager(frame);
        JMenuBar menuBar = menuManager.generateMenuBar();

        Assertions.assertNotNull(menuBar);
        Assertions.assertTrue(menuBar.getMenuCount() > 0);
    }
}