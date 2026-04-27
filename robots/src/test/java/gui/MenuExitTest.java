package gui;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JMenuBar;

public class MenuExitTest {

    @Test
    public void testExitMenuPresence() {
        MainApplicationFrame frame = new MainApplicationFrame();
        MenuManager menuManager = new MenuManager(frame);
        JMenuBar menuBar = menuManager.generateMenuBar();

        JMenu exitMenu = null;
        for (int i = 0; i < menuBar.getMenuCount(); i++) {
            if ("Выход".equals(menuBar.getMenu(i).getText())) {
                exitMenu = menuBar.getMenu(i);
            }
        }

        Assertions.assertNotNull(exitMenu);

        JMenuItem exitItem = (JMenuItem) exitMenu.getMenuComponent(0);
        Assertions.assertEquals("Завершить работу", exitItem.getText());
    }
}