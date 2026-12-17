package equilibra.ui.fatura;

import java.time.format.DateTimeFormatter;
import equilibra.config.Servicos;
import equilibra.model.Cartao;
import equilibra.model.DespesaFatura;
import equilibra.service.FaturaService;
import equilibra.ui.SessaoUsuario;
import equilibra.ui.cartao.cartoesVIEW;
import equilibra.ui.styles.UIStyles;
import equilibra.util.MoedaUtil;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class historicoFinanceiroVIEW extends javax.swing.JFrame {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final cartoesVIEW telaCartoes;
    private final FaturaService faturaService = Servicos.fatura();
    private DefaultTableModel modeloTabela;
    private List<DespesaFatura> despesas = new ArrayList<>();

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

        List<DespesaFatura> resultado = faturaService.buscar(
                SessaoUsuario.getCartaoSelecionado(), filtro);
        despesas = resultado;

        for (DespesaFatura despesa : despesas) {
            modeloTabela.addRow(new Object[]{
                despesa.getDescricao(),
                MoedaUtil.formatar(despesa.getValor()),
                MoedaUtil.formatar(despesa.getValorParcela()),
                despesa.getParcelas(),
                despesa.getCategoria(),
                despesa.getData().format(FORMATO_DATA)
            });
        }
    }

    private void atualizarResumo() {
        Cartao cartao = SessaoUsuario.getCartaoSelecionado();
        if (cartao == null) {
            return;
        }

        lblValorLimiteCartao.setText(MoedaUtil.formatar(cartao.getLimite()));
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

        tblDespesas.getColumnModel().getColumn(0).setPreferredWidth(180);
        tblDespesas.getColumnModel().getColumn(1).setPreferredWidth(120);
        tblDespesas.getColumnModel().getColumn(2).setPreferredWidth(120);
        tblDespesas.getColumnModel().getColumn(3).setPreferredWidth(80);
        tblDespesas.getColumnModel().getColumn(4).setPreferredWidth(120);
        tblDespesas.getColumnModel().getColumn(5).setPreferredWidth(120);
    }

    private DespesaFatura obterDespesaSelecionada() {
        int linha = tblDespesas.getSelectedRow();
        if (linha < 0 || linha >= despesas.size()) {
            return null;
        }
        return despesas.get(linha);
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
        btnEditarDespesa = new javax.swing.JButton();
        btnExcluirDespesa = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Equilibra - Fatura");

        UIStyles.estilizarMarca(lblTitulo);

        lblSubtitulo.setText("Fatura");
        UIStyles.estilizarSubtitulo(lblSubtitulo);

        lblLimiteCartao.setText("Limite Cartão");
        UIStyles.estilizarRotuloResumo(lblLimiteCartao, 155);
        lblValorLimiteCartao.setText("R$ 0,00");
        UIStyles.estilizarValorResumo(lblValorLimiteCartao, 178, 32);

        lblLimiteDisponivel.setText("Limite Disponível");
        UIStyles.estilizarRotuloResumo(lblLimiteDisponivel, 155);
        lblValorLimiteDisponivel.setText("R$ 0,00");
        UIStyles.estilizarValorResumo(lblValorLimiteDisponivel, 178, 32);

        lblLimiteUtilizado.setText("Limite Utilizado");
        UIStyles.estilizarRotuloResumo(lblLimiteUtilizado, 155);
        lblValorLimiteUtilizado.setText("R$ 0,00");
        UIStyles.estilizarValorResumo(lblValorLimiteUtilizado, 178, 32);

        lblVencimento.setText("Vencimento");
        UIStyles.estilizarRotuloResumo(lblVencimento, 100);
        lblValorVencimento.setText("00");
        UIStyles.estilizarValorResumo(lblValorVencimento, 50, 32);

        lblMelhorDia.setText("Melhor dia");
        UIStyles.estilizarRotuloResumo(lblMelhorDia, 100);
        lblValorMelhorDia.setText("00");
        UIStyles.estilizarValorResumo(lblValorMelhorDia, 50, 32);

        txtBuscar.setText("Buscar Por ....");
        UIStyles.estilizarCampoBusca(txtBuscar);
        UIStyles.aplicarCorPlaceholder(txtBuscar, true);
        txtBuscar.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtBuscarFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtBuscarFocusLost(evt);
            }
        });

        btnBuscar.setText("Buscar");
        UIStyles.estilizarBotaoCompacto(btnBuscar);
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
        UIStyles.estilizarScrollPane(scrollDespesas);

        btnRegistrarDespesa.setText("Registrar Despesa");
        UIStyles.estilizarBotaoPrimario(btnRegistrarDespesa);
        btnRegistrarDespesa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarDespesaActionPerformed(evt);
            }
        });

        btnEditarDespesa.setText("Editar");
        UIStyles.estilizarBotaoSecundario(btnEditarDespesa);
        btnEditarDespesa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarDespesaActionPerformed(evt);
            }
        });

        btnExcluirDespesa.setText("Excluir");
        UIStyles.estilizarBotaoSecundario(btnExcluirDespesa);
        btnExcluirDespesa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirDespesaActionPerformed(evt);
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

        javax.swing.GroupLayout.SequentialGroup buscaRowH = layout.createSequentialGroup()
                .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6)
                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.ParallelGroup buscaRowV = layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.SequentialGroup limiteCartaoH = layout.createSequentialGroup()
                .addComponent(lblLimiteCartao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8)
                .addComponent(lblValorLimiteCartao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.ParallelGroup limiteCartaoV = layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(lblLimiteCartao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblValorLimiteCartao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.SequentialGroup limiteDisponivelH = layout.createSequentialGroup()
                .addComponent(lblLimiteDisponivel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8)
                .addComponent(lblValorLimiteDisponivel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.ParallelGroup limiteDisponivelV = layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(lblLimiteDisponivel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblValorLimiteDisponivel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.SequentialGroup limiteUtilizadoH = layout.createSequentialGroup()
                .addComponent(lblLimiteUtilizado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8)
                .addComponent(lblValorLimiteUtilizado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.ParallelGroup limiteUtilizadoV = layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(lblLimiteUtilizado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblValorLimiteUtilizado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.ParallelGroup limitesColH = layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(limiteCartaoH)
                .addGroup(limiteDisponivelH)
                .addGroup(limiteUtilizadoH);

        javax.swing.GroupLayout.SequentialGroup limitesColV = layout.createSequentialGroup()
                .addGroup(limiteCartaoV)
                .addGap(7)
                .addGroup(limiteDisponivelV)
                .addGap(8)
                .addGroup(limiteUtilizadoV);

        javax.swing.GroupLayout.SequentialGroup vencimentoH = layout.createSequentialGroup()
                .addComponent(lblVencimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8)
                .addComponent(lblValorVencimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.ParallelGroup vencimentoV = layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(lblVencimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblValorVencimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.SequentialGroup melhorDiaH = layout.createSequentialGroup()
                .addComponent(lblMelhorDia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8)
                .addComponent(lblValorMelhorDia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.ParallelGroup melhorDiaV = layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(lblMelhorDia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblValorMelhorDia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.ParallelGroup datasColH = layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(vencimentoH)
                .addGroup(melhorDiaH);

        javax.swing.GroupLayout.SequentialGroup datasColV = layout.createSequentialGroup()
                .addGroup(vencimentoV)
                .addGap(7)
                .addGroup(melhorDiaV)
                .addGap(8)
                .addGap(32);

        javax.swing.GroupLayout.SequentialGroup topBarH = layout.createSequentialGroup()
                .addGroup(buscaRowH)
                .addGap(40)
                .addGroup(limitesColH)
                .addGap(40)
                .addGroup(datasColH);

        javax.swing.GroupLayout.ParallelGroup topBarV = layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addGroup(buscaRowV)
                .addGroup(limitesColV)
                .addGroup(datasColV);

        javax.swing.GroupLayout.SequentialGroup botoesRowH = layout.createSequentialGroup()
                .addComponent(btnRegistrarDespesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(btnEditarDespesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(btnExcluirDespesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

        javax.swing.GroupLayout.ParallelGroup botoesRowV = layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnRegistrarDespesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnEditarDespesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnExcluirDespesa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE);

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
                .addGroup(topBarH)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(scrollDespesas, javax.swing.GroupLayout.PREFERRED_SIZE, 861, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(botoesRowH)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblTitulo)
                .addGap(15, 15, 15)
                .addComponent(lblSubtitulo)
                .addGap(40, 40, 40)
                .addGroup(topBarV)
                .addGap(18, 18, 18)
                .addComponent(scrollDespesas, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(botoesRowV)
                .addContainerGap(180, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtBuscarFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBuscarFocusGained
        if ("Buscar Por ....".equals(txtBuscar.getText())) {
            txtBuscar.setText("");
        }
        UIStyles.aplicarCorPlaceholder(txtBuscar, false);
    }//GEN-LAST:event_txtBuscarFocusGained

    private void txtBuscarFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBuscarFocusLost
        if (txtBuscar.getText().trim().isEmpty()) {
            txtBuscar.setText("Buscar Por ....");
            UIStyles.aplicarCorPlaceholder(txtBuscar, true);
        }
    }//GEN-LAST:event_txtBuscarFocusLost

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        aplicarFiltro();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnRegistrarDespesaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarDespesaActionPerformed
        new criarDespesaVIEW(this, null).setVisible(true);
    }//GEN-LAST:event_btnRegistrarDespesaActionPerformed

    private void btnEditarDespesaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarDespesaActionPerformed
        DespesaFatura despesa = obterDespesaSelecionada();
        if (despesa == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Selecione uma despesa para editar.",
                    "Aviso",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        new criarDespesaVIEW(this, despesa).setVisible(true);
    }//GEN-LAST:event_btnEditarDespesaActionPerformed

    private void btnExcluirDespesaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirDespesaActionPerformed
        DespesaFatura despesa = obterDespesaSelecionada();
        if (despesa == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Selecione uma despesa para excluir.",
                    "Aviso",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacao = javax.swing.JOptionPane.showConfirmDialog(this,
                "Deseja excluir a despesa \"" + despesa.getDescricao() + "\"?",
                "Confirmar exclusão",
                javax.swing.JOptionPane.YES_NO_OPTION);

        if (confirmacao == javax.swing.JOptionPane.YES_OPTION) {
            try {
                faturaService.removerDespesa(despesa.getId());
                carregarTabela();
            } catch (RuntimeException ex) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        ex.getMessage(),
                        "Erro",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnExcluirDespesaActionPerformed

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
    private javax.swing.JButton btnEditarDespesa;
    private javax.swing.JButton btnExcluirDespesa;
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
