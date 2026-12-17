package equilibra.ui.carteira;

import equilibra.ui.SessaoUsuario;
import equilibra.config.Servicos;
import equilibra.model.Carteira;
import equilibra.service.CarteiraService;
import equilibra.ui.styles.UIStyles;

public class criarCarteiraVIEW extends javax.swing.JFrame {

    private final carteiraVIEW telaCarteira;
    private final CarteiraService carteiraService = Servicos.carteira();
    private final Carteira carteiraEdicao;

    public criarCarteiraVIEW(carteiraVIEW telaCarteira, Carteira carteiraEdicao) {
        this.telaCarteira = telaCarteira;
        this.carteiraEdicao = carteiraEdicao;
        initComponents();
        UIStyles.configurarJanela(this);
        UIStyles.aplicarCorPlaceholder(txtNomeCarteira, true);

        if (carteiraEdicao != null) {
            setTitle("Equilibra - Editar Carteira");
            lblSubtitulo.setText("Editar carteira");
            btnCriarCarteira.setText("Salvar");
            txtNomeCarteira.setText(carteiraEdicao.getNome());
            UIStyles.aplicarCorPlaceholder(txtNomeCarteira, false);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        txtNomeCarteira = new javax.swing.JTextField();
        btnCriarCarteira = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Equilibra - Cadastro Carteira");

        UIStyles.estilizarMarca(lblTitulo);

        lblSubtitulo.setText("Cadastro carteira");
        UIStyles.estilizarSubtitulo(lblSubtitulo);

        txtNomeCarteira.setText("Nome carteira");
        UIStyles.estilizarCampoPequeno(txtNomeCarteira);
        txtNomeCarteira.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtNomeCarteiraFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtNomeCarteiraFocusLost(evt);
            }
        });

        btnCriarCarteira.setText("Criar Carteira");
        UIStyles.estilizarBotaoPrimario(btnCriarCarteira);
        btnCriarCarteira.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCriarCarteiraActionPerformed(evt);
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
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTitulo)
                .addGap(37, 37, 37))
            .addGroup(layout.createSequentialGroup()
                .addGap(485, 485, 485)
                .addComponent(lblSubtitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(478, 478, 478)
                .addComponent(txtNomeCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(538, 538, 538)
                .addComponent(btnCriarCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblTitulo)
                .addGap(121, 121, 121)
                .addComponent(lblSubtitulo)
                .addGap(37, 37, 37)
                .addComponent(txtNomeCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCriarCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(518, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNomeCarteiraFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNomeCarteiraFocusGained
        if ("Nome carteira".equals(txtNomeCarteira.getText())) {
            txtNomeCarteira.setText("");
        }
        UIStyles.aplicarCorPlaceholder(txtNomeCarteira, false);
    }//GEN-LAST:event_txtNomeCarteiraFocusGained

    private void txtNomeCarteiraFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNomeCarteiraFocusLost
        if (txtNomeCarteira.getText().trim().isEmpty()) {
            txtNomeCarteira.setText("Nome carteira");
            UIStyles.aplicarCorPlaceholder(txtNomeCarteira, true);
        }
    }//GEN-LAST:event_txtNomeCarteiraFocusLost

    private void btnCriarCarteiraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCriarCarteiraActionPerformed
        String nome = txtNomeCarteira.getText().trim();
        if ("Nome carteira".equals(nome)) {
            nome = "";
        }

        try {
            if (carteiraEdicao != null) {
                carteiraEdicao.setNome(nome);
                carteiraService.atualizar(carteiraEdicao);
            } else {
                carteiraService.criar(SessaoUsuario.getUsuarioLogado(), nome);
            }
            if (telaCarteira != null) {
                telaCarteira.carregarTabela();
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
    }//GEN-LAST:event_btnCriarCarteiraActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        dispose();
    }//GEN-LAST:event_btnVoltarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCriarCarteira;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTextField txtNomeCarteira;
    // End of variables declaration//GEN-END:variables
}
