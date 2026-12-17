package equilibra.ui.carteira;

import equilibra.config.Servicos;
import equilibra.model.Carteira;
import equilibra.service.CarteiraService;
import equilibra.ui.SessaoUsuario;
import equilibra.ui.cartao.cartoesVIEW;
import equilibra.ui.login.loginVIEW;
import equilibra.ui.styles.UIStyles;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class carteiraVIEW extends javax.swing.JFrame {

    private final loginVIEW telaLogin;
    private final CarteiraService carteiraService = Servicos.carteira();
    private DefaultTableModel modeloTabela;
    private List<Carteira> carteiras = new ArrayList<>();

    public carteiraVIEW(loginVIEW telaLogin) {
        this.telaLogin = telaLogin;
        initComponents();
        UIStyles.configurarJanela(this);
        configurarTabela();
        carregarTabela();
    }

    public void carregarTabela() {
        modeloTabela.setRowCount(0);
        carteiras = carteiraService.listarDoUsuario(SessaoUsuario.getUsuarioLogado());
        for (Carteira carteira : carteiras) {
            modeloTabela.addRow(new Object[]{carteira.getNome()});
        }
    }

    private void configurarTabela() {
        modeloTabela = new DefaultTableModel(new Object[]{"Nome Carteira"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblCarteiras.setModel(modeloTabela);
        UIStyles.estilizarTabela(tblCarteiras);
        UIStyles.estilizarScrollPane(scrollCarteiras);
    }

    private Carteira obterCarteiraSelecionada() {
        int linha = tblCarteiras.getSelectedRow();
        if (linha < 0 || linha >= carteiras.size()) {
            return null;
        }
        return carteiras.get(linha);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        scrollCarteiras = new javax.swing.JScrollPane();
        tblCarteiras = new javax.swing.JTable();
        btnAcessarCarteira = new javax.swing.JButton();
        btnCriarCarteira = new javax.swing.JButton();
        btnEditarCarteira = new javax.swing.JButton();
        btnExcluirCarteira = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Equilibra - Carteira");

        UIStyles.estilizarMarca(lblTitulo);

        lblSubtitulo.setText("Carteira");
        UIStyles.estilizarSubtitulo(lblSubtitulo);

        tblCarteiras.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Nome Carteira"}
        ));
        scrollCarteiras.setViewportView(tblCarteiras);

        btnAcessarCarteira.setText("Acessar Carteira");
        UIStyles.estilizarBotaoPrimario(btnAcessarCarteira);
        btnAcessarCarteira.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAcessarCarteiraActionPerformed(evt);
            }
        });

        btnCriarCarteira.setText("Criar Carteira");
        UIStyles.estilizarBotaoSecundario(btnCriarCarteira);
        btnCriarCarteira.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCriarCarteiraActionPerformed(evt);
            }
        });

        btnEditarCarteira.setText("Editar");
        UIStyles.estilizarBotaoSecundario(btnEditarCarteira);
        btnEditarCarteira.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarCarteiraActionPerformed(evt);
            }
        });

        btnExcluirCarteira.setText("Excluir");
        UIStyles.estilizarBotaoSecundario(btnExcluirCarteira);
        btnExcluirCarteira.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirCarteiraActionPerformed(evt);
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
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblSubtitulo)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(scrollCarteiras, javax.swing.GroupLayout.PREFERRED_SIZE, 534, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnAcessarCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(btnCriarCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(btnEditarCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(btnExcluirCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblTitulo)
                .addGap(65, 65, 65)
                .addComponent(lblSubtitulo)
                .addGap(26, 26, 26)
                .addComponent(scrollCarteiras, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAcessarCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCriarCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditarCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExcluirCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(342, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAcessarCarteiraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAcessarCarteiraActionPerformed
        Carteira carteira = obterCarteiraSelecionada();
        if (carteira == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Selecione uma carteira para acessar.",
                    "Aviso",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        SessaoUsuario.setCarteiraSelecionada(carteira);
        this.setVisible(false);
        new cartoesVIEW(this).setVisible(true);
    }//GEN-LAST:event_btnAcessarCarteiraActionPerformed

    private void btnCriarCarteiraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCriarCarteiraActionPerformed
        new criarCarteiraVIEW(this, null).setVisible(true);
    }//GEN-LAST:event_btnCriarCarteiraActionPerformed

    private void btnEditarCarteiraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarCarteiraActionPerformed
        Carteira carteira = obterCarteiraSelecionada();
        if (carteira == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Selecione uma carteira para editar.",
                    "Aviso",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        new criarCarteiraVIEW(this, carteira).setVisible(true);
    }//GEN-LAST:event_btnEditarCarteiraActionPerformed

    private void btnExcluirCarteiraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirCarteiraActionPerformed
        Carteira carteira = obterCarteiraSelecionada();
        if (carteira == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Selecione uma carteira para excluir.",
                    "Aviso",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacao = javax.swing.JOptionPane.showConfirmDialog(this,
                "Deseja excluir a carteira \"" + carteira.getNome() + "\"?\n"
                + "Todos os cartões e despesas vinculados serão removidos.",
                "Confirmar exclusão",
                javax.swing.JOptionPane.YES_NO_OPTION);

        if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
            try {
                carteiraService.remover(carteira.getId());
                carregarTabela();
            } catch (RuntimeException ex) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        ex.getMessage(),
                        "Erro",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnExcluirCarteiraActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        SessaoUsuario.encerrarSessao();
        dispose();
        if (telaLogin != null) {
            telaLogin.exibirNovamente();
        }
    }//GEN-LAST:event_btnVoltarActionPerformed

    public void exibirNovamente() {
        carregarTabela();
        setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAcessarCarteira;
    private javax.swing.JButton btnCriarCarteira;
    private javax.swing.JButton btnEditarCarteira;
    private javax.swing.JButton btnExcluirCarteira;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane scrollCarteiras;
    private javax.swing.JTable tblCarteiras;
    // End of variables declaration//GEN-END:variables
}
