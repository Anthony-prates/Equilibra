package equilibra.ui.styles;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTable;

public class UIStyles {

    public static void configurarJanela(JFrame frame) {
        frame.setSize(1366, 828);
        frame.setLocationRelativeTo(null);
    }

    public static void estilizarMarca(JLabel lbl) {
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        lbl.setText("Equilibra");
    }

    public static void estilizarSubtitulo(JLabel lbl) {
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lbl.setHorizontalAlignment(JLabel.CENTER);
    }

    public static void estilizarDescricao(JLabel lbl) {
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lbl.setHorizontalAlignment(JLabel.CENTER);
    }

    public static void estilizarBotaoPrimario(JButton btn) {
        btn.setBackground(Color.BLACK);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(145, 42));
    }

    public static void estilizarBotaoSecundario(JButton btn) {
        btn.setPreferredSize(new Dimension(145, 42));
        btn.setFocusPainted(false);
    }

    public static void estilizarCampo(JComponent field) {
        field.setPreferredSize(new Dimension(555, 50));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }

    public static void estilizarCampoPequeno(JComponent field) {
        field.setPreferredSize(new Dimension(410, 38));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }

    public static void estilizarTabela(JTable table) {
        table.setRowHeight(27);
        table.getTableHeader().setBackground(new Color(220, 220, 220));
        table.getTableHeader().setReorderingAllowed(false);
        table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    }
}
