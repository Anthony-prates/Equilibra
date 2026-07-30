package equilibra.ui.styles;

import equilibra.util.FontLoader;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.text.JTextComponent;

public class UIStyles {

    static {
        FontLoader.inicializar();
    }

    public static void configurarJanela(JFrame frame) {
        frame.setSize(1366, 828);
        frame.setLocationRelativeTo(null);
        aplicarFundo(frame);
        aplicarFundo(frame.getContentPane());
    }

    public static void aplicarFundo(Container container) {
        container.setBackground(UIColors.FUNDO);
        if (container instanceof JComponent) {
            ((JComponent) container).setOpaque(true);
        }
    }

    public static void estilizarMarca(JLabel lbl) {
        lbl.setFont(FontLoader.getOutfitBold(48f));
        lbl.setForeground(UIColors.TEXTO_PRIMARIO);
        lbl.setBackground(UIColors.FUNDO);
        lbl.setOpaque(false);
        lbl.setText("Equilibra");
    }

    public static void estilizarSubtitulo(JLabel lbl) {
        lbl.setFont(FontLoader.getOutfitBold(48f));
        lbl.setForeground(UIColors.TEXTO_PRIMARIO);
        lbl.setBackground(UIColors.FUNDO);
        lbl.setOpaque(false);
        lbl.setHorizontalAlignment(JLabel.CENTER);
    }

    public static void estilizarDescricao(JLabel lbl) {
        lbl.setFont(FontLoader.getSoraLight(24f));
        lbl.setForeground(UIColors.TEXTO_PRIMARIO);
        lbl.setBackground(UIColors.FUNDO);
        lbl.setOpaque(false);
        lbl.setHorizontalAlignment(JLabel.CENTER);
    }

    public static void estilizarRotulo(JLabel lbl) {
        lbl.setFont(FontLoader.getSoraRegular(16f));
        lbl.setForeground(UIColors.TEXTO_PRIMARIO);
        lbl.setBackground(UIColors.FUNDO);
        lbl.setOpaque(false);
    }

    public static void estilizarRotuloResumo(JLabel lbl, int largura) {
        estilizarRotulo(lbl);
        lbl.setPreferredSize(new Dimension(largura, 24));
        lbl.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    }

    public static void estilizarValorResumo(JLabel lbl) {
        estilizarValorResumo(lbl, 178, 32);
    }

    public static void estilizarValorResumo(JLabel lbl, int largura, int altura) {
        lbl.setFont(FontLoader.getSoraRegular(16f));
        lbl.setForeground(UIColors.TEXTO_PRIMARIO);
        lbl.setBackground(UIColors.VALOR_FUNDO);
        lbl.setOpaque(true);
        lbl.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIColors.BORDA),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        lbl.setPreferredSize(new Dimension(largura, altura));
        lbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    }

    public static void estilizarBotaoPrimario(JButton btn) {
        estilizarBotaoAzul(btn, new Dimension(145, 42));
    }

    public static void estilizarBotaoSecundario(JButton btn) {
        estilizarBotaoAzul(btn, new Dimension(145, 42));
    }

    public static void estilizarBotaoVerde(JButton btn) {
        estilizarBotao(btn, UIColors.BOTAO_VERDE, new Dimension(145, 42));
    }

    public static void estilizarBotaoCompacto(JButton btn) {
        estilizarBotao(btn, UIColors.BOTAO_AZUL, new Dimension(130, 34));
    }

    private static void estilizarBotaoAzul(JButton btn, Dimension tamanho) {
        estilizarBotao(btn, UIColors.BOTAO_AZUL, tamanho);
    }

    private static void estilizarBotao(JButton btn, Color corFundo, Dimension tamanhoMinimo) {
        btn.setBackground(corFundo);
        btn.setForeground(UIColors.TEXTO_PRIMARIO);
        btn.setFont(FontLoader.getSoraRegular(16f));
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(true);

        int larguraTexto = btn.getFontMetrics(btn.getFont()).stringWidth(btn.getText());
        int largura = Math.max(tamanhoMinimo.width, larguraTexto + 48);
        btn.setPreferredSize(new Dimension(largura, tamanhoMinimo.height));
    }

    public static void estilizarCampo(JComponent field) {
        field.setPreferredSize(new Dimension(555, 50));
        aplicarEstiloCampo(field);
    }

    public static void estilizarCampoPequeno(JComponent field) {
        field.setPreferredSize(new Dimension(410, 38));
        aplicarEstiloCampo(field);
    }

    public static void estilizarCampoBusca(JComponent field) {
        field.setPreferredSize(new Dimension(178, 32));
        aplicarEstiloCampo(field);
    }

    private static void aplicarEstiloCampo(JComponent field) {
        field.setBackground(UIColors.CAMPO_FUNDO);
        field.setForeground(UIColors.TEXTO_PRIMARIO);
        field.setFont(FontLoader.getSoraRegular(14f));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIColors.BORDA),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        field.setOpaque(true);

        if (field instanceof JTextComponent) {
            JTextComponent textComponent = (JTextComponent) field;
            textComponent.setCaretColor(UIColors.TEXTO_PRIMARIO);
            textComponent.setSelectedTextColor(UIColors.FUNDO);
            textComponent.setSelectionColor(UIColors.BOTAO_AZUL);
        }

        if (field instanceof JComboBox) {
            @SuppressWarnings("unchecked")
            JComboBox<Object> combo = (JComboBox<Object>) field;
            combo.setRenderer(new javax.swing.DefaultListCellRenderer() {
                @Override
                public Component getListCellRendererComponent(
                        javax.swing.JList<?> list, Object value, int index,
                        boolean isSelected, boolean cellHasFocus) {
                    Component c = super.getListCellRendererComponent(
                            list, value, index, isSelected, cellHasFocus);
                    c.setBackground(isSelected ? UIColors.BOTAO_AZUL : UIColors.CAMPO_FUNDO);
                    c.setForeground(UIColors.TEXTO_PRIMARIO);
                    c.setFont(FontLoader.getSoraRegular(14f));
                    return c;
                }
            });
        }
    }

    public static void aplicarCorPlaceholder(JTextComponent campo, boolean placeholderAtivo) {
        campo.setForeground(placeholderAtivo ? UIColors.TEXTO_PLACEHOLDER : UIColors.TEXTO_PRIMARIO);
    }

    public static void estilizarCheckbox(JCheckBox checkbox) {
        checkbox.setFont(FontLoader.getSoraRegular(16f));
        checkbox.setForeground(UIColors.TEXTO_PRIMARIO);
        checkbox.setBackground(UIColors.FUNDO);
        checkbox.setOpaque(false);
        checkbox.setFocusPainted(false);
    }

    public static void estilizarScrollPane(JScrollPane scroll) {
        scroll.getViewport().setBackground(UIColors.FUNDO);
        scroll.setBackground(UIColors.FUNDO);
        scroll.setBorder(BorderFactory.createLineBorder(UIColors.BORDA));
        scroll.getViewport().setOpaque(true);
        scroll.setOpaque(true);
    }

    public static void estilizarTabela(JTable table) {
        table.setRowHeight(27);
        table.setBackground(UIColors.TABELA_LINHA_CLARA);
        table.setForeground(UIColors.TEXTO_PRIMARIO);
        table.setGridColor(UIColors.BORDA);
        table.setShowVerticalLines(true);
        table.setShowHorizontalLines(true);
        table.setFont(FontLoader.getSoraRegular(16f));
        table.setSelectionBackground(UIColors.BOTAO_AZUL);
        table.setSelectionForeground(UIColors.TEXTO_PRIMARIO);
        table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        JTableHeader header = table.getTableHeader();
        header.setBackground(UIColors.TABELA_CABECALHO);
        header.setForeground(UIColors.TEXTO_PRIMARIO);
        header.setFont(FontLoader.getSoraRegular(16f));
        header.setReorderingAllowed(false);
        header.setOpaque(true);

        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable tbl, Object value, boolean isSelected, boolean hasFocus,
                    int row, int column) {
                Component c = super.getTableCellRendererComponent(
                        tbl, value, isSelected, hasFocus, row, column);
                c.setBackground(UIColors.TABELA_CABECALHO);
                c.setForeground(UIColors.TEXTO_PRIMARIO);
                c.setFont(FontLoader.getSoraRegular(16f));
                setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, UIColors.BORDA));
                setHorizontalAlignment(JLabel.CENTER);
                return c;
            }
        };
        header.setDefaultRenderer(headerRenderer);

        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable tbl, Object value, boolean isSelected, boolean hasFocus,
                    int row, int column) {
                Component c = super.getTableCellRendererComponent(
                        tbl, value, isSelected, hasFocus, row, column);
                if (isSelected) {
                    c.setBackground(UIColors.BOTAO_AZUL);
                    c.setForeground(UIColors.TEXTO_PRIMARIO);
                } else {
                    c.setBackground(row % 2 == 0 ? UIColors.TABELA_LINHA_CLARA : UIColors.TABELA_LINHA_ESCURA);
                    c.setForeground(UIColors.TEXTO_PRIMARIO);
                }
                c.setFont(FontLoader.getSoraRegular(16f));
                setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, UIColors.BORDA));
                return c;
            }
        };
        cellRenderer.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }
    }
}
