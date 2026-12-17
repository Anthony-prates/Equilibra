package equilibra;

import equilibra.testes.TestesRegrasNegocio;
import equilibra.ui.login.loginVIEW;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        if (args.length > 0 && "--testes".equals(args[0])) {
            System.exit(TestesRegrasNegocio.executar() ? 0 : 1);
        }
        SwingUtilities.invokeLater(() -> new loginVIEW().setVisible(true));
    }
}
