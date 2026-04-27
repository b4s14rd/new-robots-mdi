package gui;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import javax.swing.UIManager;

public class LocalizationTest {

    @BeforeAll
    public static void setup() {
        RobotsProgram.main(new String[]{});
    }

    @Test
    public void testOptionPaneLocalization() {
        Assertions.assertEquals("Да", UIManager.get("OptionPane.yesButtonText"));
        Assertions.assertEquals("Нет", UIManager.get("OptionPane.noButtonText"));
        Assertions.assertEquals("Отмена", UIManager.get("OptionPane.cancelButtonText"));
        Assertions.assertEquals("Готово", UIManager.get("OptionPane.okButtonText"));
    }

    @Test
    public void testInternalFrameMenuLocalization() {
        Assertions.assertEquals("Восстановить", UIManager.get("InternalFrameTitlePane.restoreButtonText"));
        Assertions.assertEquals("Переместить", UIManager.get("InternalFrameTitlePane.moveButtonText"));
        Assertions.assertEquals("Изменить размер", UIManager.get("InternalFrameTitlePane.sizeButtonText"));
        Assertions.assertEquals("Свернуть", UIManager.get("InternalFrameTitlePane.minimizeButtonText"));
        Assertions.assertEquals("Развернуть", UIManager.get("InternalFrameTitlePane.maximizeButtonText"));
        Assertions.assertEquals("Закрыть", UIManager.get("InternalFrameTitlePane.closeButtonText"));
    }

    @Test
    public void testInternalFrameToolTips() {
        Assertions.assertEquals("Закрыть", UIManager.get("InternalFrame.closeButtonToolTip"));
        Assertions.assertEquals("Развернуть", UIManager.get("InternalFrame.maximizeButtonToolTip"));
        Assertions.assertEquals("Свернуть", UIManager.get("InternalFrame.minimizeButtonToolTip"));
        Assertions.assertEquals("Восстановить", UIManager.get("InternalFrame.restoreButtonToolTip"));
    }
}