package gui;

import java.awt.Frame;
import java.util.Locale;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class RobotsProgram {
    public static void main(String[] args) {
        try {
            Locale.setDefault(new Locale("ru", "RU"));

            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");

            UIManager.put("OptionPane.yesButtonText", "Да");
            UIManager.put("OptionPane.noButtonText", "Нет");
            UIManager.put("OptionPane.cancelButtonText", "Отмена");
            UIManager.put("OptionPane.okButtonText", "Готово");

            UIManager.put("InternalFrameTitlePane.restoreButtonText", "Восстановить");
            UIManager.put("InternalFrameTitlePane.moveButtonText", "Переместить");
            UIManager.put("InternalFrameTitlePane.sizeButtonText", "Изменить размер");
            UIManager.put("InternalFrameTitlePane.minimizeButtonText", "Свернуть");
            UIManager.put("InternalFrameTitlePane.maximizeButtonText", "Развернуть");
            UIManager.put("InternalFrameTitlePane.closeButtonText", "Закрыть");

            UIManager.put("InternalFrame.closeButtonToolTip", "Закрыть");
            UIManager.put("InternalFrame.maximizeButtonToolTip", "Развернуть");
            UIManager.put("InternalFrame.minimizeButtonToolTip", "Свернуть");
            UIManager.put("InternalFrame.restoreButtonToolTip", "Восстановить");

        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            MainApplicationFrame frame = new MainApplicationFrame();
            frame.pack();
            frame.setVisible(true);
            frame.setExtendedState(Frame.MAXIMIZED_BOTH);
        });
    }
}