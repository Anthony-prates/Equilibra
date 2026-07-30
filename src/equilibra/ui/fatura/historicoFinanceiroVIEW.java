package equilibra.ui.fatura;

import equilibra.model.Cartao;
import equilibra.model.dto.DespesaFatura;
import equilibra.service.FaturaService;
import equilibra.session.SessaoUsuario;
import equilibra.ui.cartao.cartoesVIEW;
import equilibra.ui.styles.UIStyles;
import equilibra.util.MoedaUtil;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class historicoFinanceiroVIEW extends javax.swing.JFrame {

    private final cartoesVIEW telaCartoes;
    private final FaturaService faturaService = new FaturaService();
    private DefaultTableModel modeloTabela;

    public historicoFinanceiroVIEW(cartoesVIEW telaCartoes) {
        this.telaCartoes = telaCartoes;
        initComponents();
        UIStyles.configurarJanela(this);
        configurarTabela();
        atualizarResumo();
        carregarTabela();
    }

    public void carregarTabela() {
        aplicarFiltro();
        atualizarResumo();
    }

    private void aplicarFiltro() {
        modeloTabela.setRowCount(0);
        String filtro = txtBuscar.getText().trim();
        if ("Buscar Por ....".equals(filtro)) {
            filtro = "";
        }

        List<DespesaFatura> despesas = faturaService.buscar(
                SessaoUsuario.getCartaoSelecionado(), filtro);

        for (DespesaFatura despesa : despesas) {
            modeloTabela.addRow(new Object[]{
                despesa.getDescricao(),
                despesa.getValorFormatado(),
                despesa.getValorParcelaFormatado(),
                despesa.getParcelas(),
                despesa.getCategoria(),
                despesa.getData()
            });
        }
    }

    private void atualizarResumo() {
        Cartao cartao = SessaoUsuario.getCartaoSelecionado();
        if (cartao == null) {
            return;
        }

        lblValorLimiteCartao.setText(faturaService.formatarLimite(cartao));
        lblValorLimiteDisponivel.setText(MoedaUtil.formatar(faturaService.calcularLimiteDisponivel(cartao)));
        lblValorLimiteUtilizado.setText(MoedaUtil.formatar(faturaService.calcularLimiteUtilizado(cartao)));
        lblValorVencimento.setText(String.valueOf(cartao.getVencimentoFatura()));
        lblValorMelhorDia.setText(String.format("%02d", cartao.getMelhorDiaCompra()));
    }

    private void configurarTabela() {
        modeloTabela = new DefaultTableModel(
                new Object[]{"Descrição Despesa", "Valor", "Valor Parcela", "Parcelas", "Categoria", "Data"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblDespesas.setModel(modeloTabela);
        UIStyles.estilizarTabela(tblDespesas);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblLimiteCartao = new javax.swing.JLabel();
        lblValorLimiteCartao = new javax.swing.JLabel();
        lblLimiteDisponivel = new javax.swing.JLabel();
        lblValorLimiteDisponivel = new javax.swing.JLabel();
        lblLimiteUtilizado = new javax.swing.JLabel();
        lblValorLimiteUtilizado = new javax.swing.JLabel();
        lblVencimento = new javax.swing.JLabel();
        lblValorVencimento = new javax.swing.JLabel();
        lblMelhorDia = new javax.swing.JLabel();
        lblValorMelhorDia = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        scrollDespesas = new javax.swing.JScrollPane();
        tblDespesas = new javax.swing.JTable();
        btnRegistrarDespesa = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Equilibra - Fatura");

        UIStyles.estilizarMarca(lblTitulo);

        lblSubtitulo.setText("Fatura");
        UIStyles.estilizarSubtitulo(lblSubtitulo);

        lblLimiteCartao.setText("Limite Cartão");
        lblValorLimiteCartao.setText("R$ 0,00");

        lblLimiteDisponivel.setText("Limite Disponível");
        lblValorLimiteDisponivel.setText("R$ 0,00");

        lblLimiteUtilizado.setText("Limite Utilizado");
        lblValorLimiteUtilizado.setText("R$ 0,00");

        lblVencimento.setText("Vencimento");
        lblValorVencimento.setText("00");

        lblMelhorDia.setText("Melhor dia");
        lblValorMelhorDia.setText("00");

        txtBuscar.setText("Buscar Por ....");
        txtBuscar.setPreferredSize(new java.awt.Dimension(178, 32));
        txtBuscar.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtBuscarFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtBuscarFocusLost(evt);
            }
        });

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        tblDespesas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"Descrição Despesa", "Valor", "Valor Parcela", "Parcelas", "Categoria", "Data"}
        ));
        scrollDespesas.setViewportView(tblDespesas);

        btnRegistrarDespesa.setText("Registrar Despesa");
        UIStyles.estilizarBotaoPrimario(btnRegistrarDespesa);
        btnRegistrarDespesa.setPreferredSize(new java.awt.Dimension(162, 42));
        btnRegistrarDespesa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarDespesaActionPerformed(evt);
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
                .addGap(608, 608, 608)
                .addComponent(lblSubtitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(295, 295, 295)
                .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnBuscar)
                .addGap(57, 57, 57)
                .addComponent(lblLimiteCartao)
                .addGap(18, 18, 18)
                .addComponent(lblValorLimiteCartao)
                .addGap(40, 40, 40)
                .addComponent(lblVencimento)
                .addGap(18, 18, 18)
                .addComponent(lblValorVencimento)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(652, 652, 652)
                .addComponent(lblLimiteDisponivel)
                .addGap(18, 18, 18)
                .addComponent(lblValorLimiteDisponivel)
                .addGap(40, 40, 40)
                .addComponent(lblMelhorDia)
                .addGap(18, 18, 18)
                .addComponent(lblValorMelhorDia)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(652, 652, 652)
                .addComponent(lblLimiteUtilizado)
                .addGap(18, 18, 18)
                .addComponent(lblValorLimiteUtilizado)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(289, 289, 289)
                .addComponent(scrollDespesas, javax.swing.GroupLayout.PREFERRED_SIZE, 861, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(537, 537, 537)
                .addComponent(btnRegistrarDespesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblTitulo)
                .addGap(15, 15, 15)
                .addComponent(lblSubtitulo)
                .addGap(86, 86, 86)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar)
                    .addComponent(lblLimiteCartao)
                    .addComponent(lblValorLimiteCartao)
                    .addComponent(lblVencimento)
                    .addComponent(lblValorVencimento))
                .addGap(7, 7, 7)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblLimiteDisponivel)
                    .addComponent(lblValorLimiteDisponivel)
                    .addComponent(lblMelhorDia)
                    .addComponent(lblValorMelhorDia))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblLimiteUtilizado)
                    .addComponent(lblValorLimiteUtilizado))
                .addGap(18, 18, 18)
                .addComponent(scrollDespesas, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrarDespesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(180, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtBuscarFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBuscarFocusGained
        if ("Buscar Por ....".equals(txtBuscar.getText())) {
            txtBuscar.setText("");
        }
    }//GEN-LAST:event_txtBuscarFocusGained

    private void txtBuscarFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBuscarFocusLost
        if (txtBuscar.getText().trim().isEmpty()) {
            txtBuscar.setText("Buscar Por ....");
        }
    }//GEN-LAST:event_txtBuscarFocusLost

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        aplicarFiltro();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnRegistrarDespesaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarDespesaActionPerformed
        new criarDespesaVIEW(this).setVisible(true);
    }//GEN-LAST:event_btnRegistrarDespesaActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        dispose();
        if (telaCartoes != null) {
            telaCartoes.exibirNovamente();
        }
    }//GEN-LAST:event_btnVoltarActionPerformed

    public void exibirNovamente() {
        carregarTabela();
        setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnRegistrarDespesa;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel lblLimiteCartao;
    private javax.swing.JLabel lblLimiteDisponivel;
    private javax.swing.JLabel lblLimiteUtilizado;
    private javax.swing.JLabel lblMelhorDia;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblValorLimiteCartao;
    private javax.swing.JLabel lblValorLimiteDisponivel;
    private javax.swing.JLabel lblValorLimiteUtilizado;
    private javax.swing.JLabel lblValorMelhorDia;
    private javax.swing.JLabel lblValorVencimento;
    private javax.swing.JLabel lblVencimento;
    private javax.swing.JScrollPane scrollDespesas;
    private javax.swing.JTable tblDespesas;
    private javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
}
