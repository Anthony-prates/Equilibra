package equilibra;

import equilibra.ui.login.loginVIEW;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new loginVIEW().setVisible(true));
    }
}
