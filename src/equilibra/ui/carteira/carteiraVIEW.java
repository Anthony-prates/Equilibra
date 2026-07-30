package equilibra.ui.carteira;

import equilibra.model.Carteira;
import equilibra.service.CarteiraService;
import equilibra.session.SessaoUsuario;
import equilibra.ui.cartao.cartoesVIEW;
import equilibra.ui.login.loginVIEW;
import equilibra.ui.styles.UIStyles;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class carteiraVIEW extends javax.swing.JFrame {

    private final loginVIEW telaLogin;
    private final CarteiraService carteiraService = new CarteiraService();
    private DefaultTableModel modeloTabela;

    public carteiraVIEW(loginVIEW telaLogin) {
        this.telaLogin = telaLogin;
        initComponents();
        UIStyles.configurarJanela(this);
        configurarTabela();
        carregarTabela();
    }

    public void carregarTabela() {
        modeloTabela.setRowCount(0);
        for (Carteira carteira : carteiraService.listarDoUsuario()) {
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTitulo)
                .addGap(37, 37, 37))
            .addGroup(layout.createSequentialGroup()
                .addGap(589, 589, 589)
                .addComponent(lblSubtitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(416, 416, 416)
                .addComponent(scrollCarteiras, javax.swing.GroupLayout.PREFERRED_SIZE, 534, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(571, 571, 571)
                .addComponent(btnAcessarCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44)
                .addComponent(btnCriarCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                    .addComponent(btnCriarCarteira, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(342, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAcessarCarteiraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAcessarCarteiraActionPerformed
        int linha = tblCarteiras.getSelectedRow();
        if (linha < 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Selecione uma carteira para acessar.",
                    "Aviso",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<Carteira> carteiras = carteiraService.listarDoUsuario();
        Carteira carteira = carteiras.get(linha);
        SessaoUsuario.setCarteiraSelecionada(carteira);

        this.setVisible(false);
        new cartoesVIEW(this).setVisible(true);
    }//GEN-LAST:event_btnAcessarCarteiraActionPerformed

    private void btnCriarCarteiraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCriarCarteiraActionPerformed
        new criarCarteiraVIEW(this).setVisible(true);
    }//GEN-LAST:event_btnCriarCarteiraActionPerformed

    public void exibirNovamente() {
        carregarTabela();
        setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAcessarCarteira;
    private javax.swing.JButton btnCriarCarteira;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane scrollCarteiras;
    private javax.swing.JTable tblCarteiras;
    // End of variables declaration//GEN-END:variables
}
