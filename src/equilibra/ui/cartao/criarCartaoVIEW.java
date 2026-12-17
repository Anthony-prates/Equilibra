package equilibra.ui.cartao;

import java.math.BigDecimal;
import equilibra.ui.SessaoUsuario;
import equilibra.util.MoedaUtil;
import equilibra.config.Servicos;
import equilibra.model.Cartao;
import equilibra.service.CartaoService;
import equilibra.ui.styles.UIStyles;

public class criarCartaoVIEW extends javax.swing.JFrame {

    private final cartoesVIEW telaCartoes;
    private final CartaoService cartaoService = Servicos.cartao();
    private final Cartao cartaoEdicao;

    public criarCartaoVIEW(cartoesVIEW telaCartoes, Cartao cartaoEdicao) {
        this.telaCartoes = telaCartoes;
        this.cartaoEdicao = cartaoEdicao;
        initComponents();
        UIStyles.configurarJanela(this);

        if (cartaoEdicao != null) {
            setTitle("Equilibra - Editar Cartão");
            lblSubtitulo.setText("Editar cartão");
            btnCadastrar.setText("Salvar");
            txtNome.setText(cartaoEdicao.getNome());
            txtTipo.setText(cartaoEdicao.getTipo());
            txtLimite.setText(MoedaUtil.formatarParaCampo(cartaoEdicao.getLimite()));
            txtVencimentoFatura.setText(String.valueOf(cartaoEdicao.getVencimentoFatura()));
            txtMelhorDiaCompra.setText(String.valueOf(cartaoEdicao.getMelhorDiaCompra()));
            UIStyles.aplicarCorPlaceholder(txtNome, false);
            UIStyles.aplicarCorPlaceholder(txtTipo, false);
            UIStyles.aplicarCorPlaceholder(txtLimite, false);
            UIStyles.aplicarCorPlaceholder(txtVencimentoFatura, false);
            UIStyles.aplicarCorPlaceholder(txtMelhorDiaCompra, false);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        txtTipo = new javax.swing.JTextField();
        txtLimite = new javax.swing.JTextField();
        txtVencimentoFatura = new javax.swing.JTextField();
        txtMelhorDiaCompra = new javax.swing.JTextField();
        btnCadastrar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Equilibra - Cadastro Cartão");

        UIStyles.estilizarMarca(lblTitulo);

        lblSubtitulo.setText("Cadastro cartão");
        UIStyles.estilizarSubtitulo(lblSubtitulo);

        configurarCampo(txtNome, "Nome");
        configurarCampo(txtTipo, "Tipo");
        configurarCampo(txtLimite, "Limite");
        configurarCampo(txtVencimentoFatura, "Vencimento fatura");
        configurarCampo(txtMelhorDiaCompra, "Melhor dia de compra");

        btnCadastrar.setText("Cadastrar");
        UIStyles.estilizarBotaoPrimario(btnCadastrar);
        btnCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarActionPerformed(evt);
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
                .addGap(501, 501, 501)
                .addComponent(lblSubtitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(405, 405, 405)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtNome, javax.swing.GroupLayout.DEFAULT_SIZE, 555, Short.MAX_VALUE)
                    .addComponent(txtTipo)
                    .addComponent(txtLimite)
                    .addComponent(txtVencimentoFatura)
                    .addComponent(txtMelhorDiaCompra))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(565, 565, 565)
                .addComponent(btnCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblTitulo)
                .addGap(95, 95, 95)
                .addComponent(lblSubtitulo)
                .addGap(42, 42, 42)
                .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(txtTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(txtLimite, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(txtVencimentoFatura, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(txtMelhorDiaCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed
        String nome = obterValor(txtNome, "Nome");
        String tipo = obterValor(txtTipo, "Tipo");
        String limiteTexto = obterValor(txtLimite, "Limite");
        String vencimentoTexto = obterValor(txtVencimentoFatura, "Vencimento fatura");
        String melhorDiaTexto = obterValor(txtMelhorDiaCompra, "Melhor dia de compra");

        BigDecimal limite;
        try {
            limite = MoedaUtil.converter(limiteTexto);
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Limite inválido.",
                    "Erro",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        int vencimento = 0;
        int melhorDia = 0;
        try {
            if (!vencimentoTexto.isEmpty()) {
                vencimento = Integer.parseInt(vencimentoTexto);
            }
            if (!melhorDiaTexto.isEmpty()) {
                melhorDia = Integer.parseInt(melhorDiaTexto);
            }
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Vencimento ou melhor dia inválido.",
                    "Erro",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            if (cartaoEdicao != null) {
                cartaoEdicao.setNome(nome);
                cartaoEdicao.setTipo(tipo);
                cartaoEdicao.setLimite(limite);
                cartaoEdicao.setVencimentoFatura(vencimento);
                cartaoEdicao.setMelhorDiaCompra(melhorDia);
                cartaoService.atualizar(cartaoEdicao);
            } else {
                cartaoService.criar(SessaoUsuario.getCarteiraSelecionada(), nome, tipo, limite, vencimento, melhorDia);
            }
            if (telaCartoes != null) {
                telaCartoes.carregarTabela();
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
    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        dispose();
    }//GEN-LAST:event_btnVoltarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTextField txtLimite;
    private javax.swing.JTextField txtMelhorDiaCompra;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtTipo;
    private javax.swing.JTextField txtVencimentoFatura;
    // End of variables declaration//GEN-END:variables
}
