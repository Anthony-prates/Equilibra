package equilibra.ui.cartao;

import equilibra.util.MoedaUtil;
import equilibra.config.Servicos;
import equilibra.model.Cartao;
import equilibra.service.CartaoService;
import equilibra.ui.SessaoUsuario;
import equilibra.ui.carteira.carteiraVIEW;
import equilibra.ui.fatura.historicoFinanceiroVIEW;
import equilibra.ui.styles.UIStyles;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class cartoesVIEW extends javax.swing.JFrame {

    private final carteiraVIEW telaCarteira;
    private final CartaoService cartaoService = Servicos.cartao();
    private DefaultTableModel modeloTabela;
    private List<Cartao> cartoes = new ArrayList<>();

    public cartoesVIEW(carteiraVIEW telaCarteira) {
        this.telaCarteira = telaCarteira;
        initComponents();
        UIStyles.configurarJanela(this);
        configurarTabela();
        carregarTabela();
    }

    public void carregarTabela() {
        modeloTabela.setRowCount(0);
        cartoes = cartaoService.listarDaCarteira(SessaoUsuario.getCarteiraSelecionada());
        for (Cartao cartao : cartoes) {
            modeloTabela.addRow(new Object[]{
                cartao.getNome(),
                cartao.getTipo(),
                MoedaUtil.formatar(cartao.getLimite())
            });
        }
    }

    private void configurarTabela() {
        modeloTabela = new DefaultTableModel(
                new Object[]{"Nome Cartão", "Tipo", "Limite"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblCartoes.setModel(modeloTabela);
        UIStyles.estilizarTabela(tblCartoes);
        UIStyles.estilizarScrollPane(scrollCartoes);
    }

    private Cartao obterCartaoSelecionado() {
        int linha = tblCartoes.getSelectedRow();
        if (linha < 0 || linha >= cartoes.size()) {
            return null;
        }
        return cartoes.get(linha);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        scrollCartoes = new javax.swing.JScrollPane();
        tblCartoes = new javax.swing.JTable();
        btnAcessarCartao = new javax.swing.JButton();
        btnCriarCartao = new javax.swing.JButton();
        btnEditarCartao = new javax.swing.JButton();
        btnExcluirCartao = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Equilibra - Cartões");

        UIStyles.estilizarMarca(lblTitulo);

        lblSubtitulo.setText("Cartões");
        UIStyles.estilizarSubtitulo(lblSubtitulo);

        tblCartoes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Nome Cartão", "Tipo", "Limite"}
        ));
        scrollCartoes.setViewportView(tblCartoes);

        btnAcessarCartao.setText("Acessar Cartão");
        UIStyles.estilizarBotaoPrimario(btnAcessarCartao);
        btnAcessarCartao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAcessarCartaoActionPerformed(evt);
            }
        });

        btnCriarCartao.setText("Criar Cartão");
        UIStyles.estilizarBotaoSecundario(btnCriarCartao);
        btnCriarCartao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCriarCartaoActionPerformed(evt);
            }
        });

        btnEditarCartao.setText("Editar");
        UIStyles.estilizarBotaoSecundario(btnEditarCartao);
        btnEditarCartao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarCartaoActionPerformed(evt);
            }
        });

        btnExcluirCartao.setText("Excluir");
        UIStyles.estilizarBotaoSecundario(btnExcluirCartao);
        btnExcluirCartao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirCartaoActionPerformed(evt);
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
                .addComponent(scrollCartoes, javax.swing.GroupLayout.PREFERRED_SIZE, 534, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnAcessarCartao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(btnCriarCartao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(btnEditarCartao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(btnExcluirCartao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(scrollCartoes, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAcessarCartao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCriarCartao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditarCartao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExcluirCartao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(342, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAcessarCartaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAcessarCartaoActionPerformed
        Cartao cartao = obterCartaoSelecionado();
        if (cartao == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Selecione um cartão para acessar.",
                    "Aviso",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        SessaoUsuario.setCartaoSelecionado(cartao);
        historicoFinanceiroVIEW telaFatura = new historicoFinanceiroVIEW(this);
        setVisible(false);
        telaFatura.setVisible(true);
    }//GEN-LAST:event_btnAcessarCartaoActionPerformed

    private void btnCriarCartaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCriarCartaoActionPerformed
        new criarCartaoVIEW(this, null).setVisible(true);
    }//GEN-LAST:event_btnCriarCartaoActionPerformed

    private void btnEditarCartaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarCartaoActionPerformed
        Cartao cartao = obterCartaoSelecionado();
        if (cartao == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Selecione um cartão para editar.",
                    "Aviso",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        new criarCartaoVIEW(this, cartao).setVisible(true);
    }//GEN-LAST:event_btnEditarCartaoActionPerformed

    private void btnExcluirCartaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirCartaoActionPerformed
        Cartao cartao = obterCartaoSelecionado();
        if (cartao == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Selecione um cartão para excluir.",
                    "Aviso",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacao = javax.swing.JOptionPane.showConfirmDialog(this,
                "Deseja excluir o cartão \"" + cartao.getNome() + "\"?\n"
                + "Todas as despesas vinculadas serão removidas.",
                "Confirmar exclusão",
                javax.swing.JOptionPane.YES_NO_OPTION);

        if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
            try {
                cartaoService.remover(cartao.getId());
                carregarTabela();
            } catch (RuntimeException ex) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        ex.getMessage(),
                        "Erro",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnExcluirCartaoActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        dispose();
        if (telaCarteira != null) {
            telaCarteira.exibirNovamente();
        }
    }//GEN-LAST:event_btnVoltarActionPerformed

    public void exibirNovamente() {
        carregarTabela();
        setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAcessarCartao;
    private javax.swing.JButton btnCriarCartao;
    private javax.swing.JButton btnEditarCartao;
    private javax.swing.JButton btnExcluirCartao;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane scrollCartoes;
    private javax.swing.JTable tblCartoes;
    // End of variables declaration//GEN-END:variables
}
