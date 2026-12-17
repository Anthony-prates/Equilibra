package equilibra.ui.fatura;

import java.math.BigDecimal;
import equilibra.util.MoedaUtil;
import equilibra.config.Servicos;
import equilibra.model.DespesaFatura;
import equilibra.service.FaturaService;
import equilibra.ui.SessaoUsuario;
import equilibra.ui.styles.UIStyles;

public class criarDespesaVIEW extends javax.swing.JFrame {

    private final historicoFinanceiroVIEW telaFatura;
    private final FaturaService faturaService = Servicos.fatura();
    private final DespesaFatura despesaEdicao;

    public criarDespesaVIEW(historicoFinanceiroVIEW telaFatura, DespesaFatura despesaEdicao) {
        this.telaFatura = telaFatura;
        this.despesaEdicao = despesaEdicao;
        initComponents();
        UIStyles.configurarJanela(this);
        txtQuantidadeParcelas.setEnabled(false);

        if (despesaEdicao != null) {
            setTitle("Equilibra - Editar Despesa");
            lblSubtitulo.setText("Editar despesa");
            btnGerarDespesa.setText("Salvar");
            txtDescricao.setText(despesaEdicao.getDescricao());
            txtValor.setText(MoedaUtil.formatarParaCampo(despesaEdicao.getValor()));
            cmbCategoria.setSelectedItem(despesaEdicao.getCategoria());
            boolean parcelada = despesaEdicao.getParcelas() > 1;
            chkDespesaParcelada.setSelected(parcelada);
            txtQuantidadeParcelas.setEnabled(parcelada);
            txtQuantidadeParcelas.setText(String.valueOf(despesaEdicao.getParcelas()));
            UIStyles.aplicarCorPlaceholder(txtDescricao, false);
            UIStyles.aplicarCorPlaceholder(txtValor, false);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        txtDescricao = new javax.swing.JTextField();
        txtValor = new javax.swing.JTextField();
        cmbCategoria = new javax.swing.JComboBox<>();
        chkDespesaParcelada = new javax.swing.JCheckBox();
        lblQuantidadeParcelas = new javax.swing.JLabel();
        txtQuantidadeParcelas = new javax.swing.JTextField();
        btnGerarDespesa = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Equilibra - Cadastrar Despesa");

        UIStyles.estilizarMarca(lblTitulo);

        lblSubtitulo.setText("Cadastrar despesa");
        UIStyles.estilizarSubtitulo(lblSubtitulo);

        configurarCampo(txtDescricao, "Descrição despesa");
        configurarCampo(txtValor, "Valor");

        cmbCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {
            "Compra", "Moradia", "Alimentação", "Transporte", "Lazer"
        }));
        UIStyles.estilizarCampo(cmbCategoria);

        chkDespesaParcelada.setText("Despesa parcelada");
        UIStyles.estilizarCheckbox(chkDespesaParcelada);
        chkDespesaParcelada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkDespesaParceladaActionPerformed(evt);
            }
        });

        lblQuantidadeParcelas.setText("Quantidade de parcelas");
        UIStyles.estilizarRotulo(lblQuantidadeParcelas);

        txtQuantidadeParcelas.setText("0");
        UIStyles.estilizarCampoPequeno(txtQuantidadeParcelas);
        txtQuantidadeParcelas.setPreferredSize(new java.awt.Dimension(44, 50));

        btnGerarDespesa.setText("Gerar despesa");
        UIStyles.estilizarBotaoPrimario(btnGerarDespesa);
        btnGerarDespesa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGerarDespesaActionPerformed(evt);
            }
        });

        btnVoltar.setText("Voltar");
        UIStyles.estilizarBotaoSecundario(btnVoltar);
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        javax.swing.GroupLayout.SequentialGroup parcelasRowH = layout.createSequentialGroup()
                .addComponent(chkDespesaParcelada)
                .addGap(72)
                .addComponent(lblQuantidadeParcelas)
                .addGap(25)
                .addComponent(txtQuantidadeParcelas, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.ParallelGroup parcelasRowV = layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(chkDespesaParcelada)
                .addComponent(lblQuantidadeParcelas)
                .addComponent(txtQuantidadeParcelas, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTitulo)
                .addGap(37, 37, 37))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblSubtitulo)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtDescricao, javax.swing.GroupLayout.DEFAULT_SIZE, 555, Short.MAX_VALUE)
                    .addComponent(txtValor)
                    .addComponent(cmbCategoria)
                    .addGroup(parcelasRowH))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnGerarDespesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblTitulo)
                .addGap(93, 93, 93)
                .addComponent(lblSubtitulo)
                .addGap(44, 44, 44)
                .addComponent(txtDescricao, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(txtValor, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(cmbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addGroup(parcelasRowV)
                .addGap(91, 91, 91)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGerarDespesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(262, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void configurarCampo(javax.swing.JTextField campo, String placeholder) {
        campo.setText(placeholder);
        UIStyles.estilizarCampo(campo);
        UIStyles.aplicarCorPlaceholder(campo, true);
        campo.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (placeholder.equals(campo.getText())) {
                    campo.setText("");
                }
                UIStyles.aplicarCorPlaceholder(campo, false);
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (campo.getText().trim().isEmpty()) {
                    campo.setText(placeholder);
                    UIStyles.aplicarCorPlaceholder(campo, true);
                }
            }
        });
    }

    private String obterValor(javax.swing.JTextField campo, String placeholder) {
        String valor = campo.getText().trim();
        return placeholder.equals(valor) ? "" : valor;
    }

    private void chkDespesaParceladaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkDespesaParceladaActionPerformed
        txtQuantidadeParcelas.setEnabled(chkDespesaParcelada.isSelected());
        if (!chkDespesaParcelada.isSelected()) {
            txtQuantidadeParcelas.setText("0");
        }
    }//GEN-LAST:event_chkDespesaParceladaActionPerformed

    private void btnGerarDespesaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGerarDespesaActionPerformed
        String descricao = obterValor(txtDescricao, "Descrição despesa");
        String valorTexto = obterValor(txtValor, "Valor");
        String categoria = (String) cmbCategoria.getSelectedItem();

        BigDecimal valor;
        try {
            valor = MoedaUtil.converter(valorTexto);
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Valor inválido.",
                    "Erro",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        int parcelas = 1;
        if (chkDespesaParcelada.isSelected()) {
            try {
                parcelas = Integer.parseInt(txtQuantidadeParcelas.getText().trim());
            } catch (NumberFormatException ex) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Quantidade de parcelas inválida.",
                        "Erro",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        try {
            if (despesaEdicao != null) {
                faturaService.atualizarDespesa(
                        despesaEdicao, descricao, valor, categoria,
                        chkDespesaParcelada.isSelected(), parcelas);
            } else {
                faturaService.registrarDespesa(
                        SessaoUsuario.getCartaoSelecionado(),
                        descricao, valor, categoria,
                        chkDespesaParcelada.isSelected(), parcelas);
            }

            if (telaFatura != null) {
                telaFatura.carregarTabela();
            }
            dispose();
        } catch (IllegalArgumentException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Aviso",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Erro",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnGerarDespesaActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        dispose();
    }//GEN-LAST:event_btnVoltarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGerarDespesa;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JCheckBox chkDespesaParcelada;
    private javax.swing.JComboBox<String> cmbCategoria;
    private javax.swing.JLabel lblQuantidadeParcelas;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTextField txtDescricao;
    private javax.swing.JTextField txtQuantidadeParcelas;
    private javax.swing.JTextField txtValor;
    // End of variables declaration//GEN-END:variables
}
