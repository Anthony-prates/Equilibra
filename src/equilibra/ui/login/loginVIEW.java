package equilibra.ui.login;

import equilibra.ui.SessaoUsuario;
import equilibra.config.Servicos;
import equilibra.model.Usuario;
import equilibra.service.AuthService;
import equilibra.ui.carteira.carteiraVIEW;
import equilibra.ui.styles.UIStyles;

public class loginVIEW extends javax.swing.JFrame {

    private final AuthService authService = Servicos.auth();

    public loginVIEW() {
        initComponents();
        UIStyles.configurarJanela(this);
        UIStyles.aplicarCorPlaceholder(txtLogin, true);
        UIStyles.aplicarCorPlaceholder(txtSenha, true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblDescricao = new javax.swing.JLabel();
        txtLogin = new javax.swing.JTextField();
        txtSenha = new javax.swing.JPasswordField();
        btnEntrar = new javax.swing.JButton();
        btnCadastrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Equilibra - Login");

        UIStyles.estilizarMarca(lblTitulo);

        lblSubtitulo.setText("Login");
        UIStyles.estilizarSubtitulo(lblSubtitulo);

        lblDescricao.setText("Use seu nome de usuário e senha para acessar.");
        UIStyles.estilizarDescricao(lblDescricao);

        txtLogin.setText("Nome ou E-mail:");
        UIStyles.estilizarCampo(txtLogin);
        txtLogin.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtLoginFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtLoginFocusLost(evt);
            }
        });

        txtSenha.setText("Senha");
        txtSenha.setEchoChar((char) 0);
        UIStyles.estilizarCampo(txtSenha);
        txtSenha.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtSenhaFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtSenhaFocusLost(evt);
            }
        });

        btnEntrar.setText("Entrar");
        UIStyles.estilizarBotaoVerde(btnEntrar);
        btnEntrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEntrarActionPerformed(evt);
            }
        });

        btnCadastrar.setText("Cadastrar");
        UIStyles.estilizarBotaoSecundario(btnCadastrar);
        btnCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarActionPerformed(evt);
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
                .addGap(405, 405, 405)
                .addComponent(lblSubtitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(382, 382, 382)
                .addComponent(lblDescricao)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(405, 405, 405)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtLogin, javax.swing.GroupLayout.DEFAULT_SIZE, 555, Short.MAX_VALUE)
                    .addComponent(txtSenha))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(552, 552, 552)
                .addComponent(btnEntrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(btnCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblTitulo)
                .addGap(66, 66, 66)
                .addComponent(lblSubtitulo)
                .addGap(18, 18, 18)
                .addComponent(lblDescricao)
                .addGap(24, 24, 24)
                .addComponent(txtLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(txtSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(63, 63, 63)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEntrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(418, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtLoginFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtLoginFocusGained
        if ("Nome ou E-mail:".equals(txtLogin.getText())) {
            txtLogin.setText("");
        }
        UIStyles.aplicarCorPlaceholder(txtLogin, false);
    }//GEN-LAST:event_txtLoginFocusGained

    private void txtLoginFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtLoginFocusLost
        if (txtLogin.getText().trim().isEmpty()) {
            txtLogin.setText("Nome ou E-mail:");
            UIStyles.aplicarCorPlaceholder(txtLogin, true);
        }
    }//GEN-LAST:event_txtLoginFocusLost

    private void txtSenhaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtSenhaFocusGained
        if (String.valueOf(txtSenha.getPassword()).equals("Senha")) {
            txtSenha.setText("");
            txtSenha.setEchoChar('*');
        }
        UIStyles.aplicarCorPlaceholder(txtSenha, false);
    }//GEN-LAST:event_txtSenhaFocusGained

    private void txtSenhaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtSenhaFocusLost
        if (txtSenha.getPassword().length == 0) {
            txtSenha.setEchoChar((char) 0);
            txtSenha.setText("Senha");
            UIStyles.aplicarCorPlaceholder(txtSenha, true);
        }
    }//GEN-LAST:event_txtSenhaFocusLost

    private void btnEntrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEntrarActionPerformed
        String login = txtLogin.getText();
        String senha = String.valueOf(txtSenha.getPassword());

        if ("Nome ou E-mail:".equals(login)) {
            login = "";
        }
        if ("Senha".equals(senha)) {
            senha = "";
        }

        Usuario usuario = authService.login(login, senha);

        if (usuario != null) {
            SessaoUsuario.iniciarSessao(usuario);
            this.setVisible(false);
            new carteiraVIEW(this).setVisible(true);
        } else {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Login ou senha inválidos.",
                    "Erro",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEntrarActionPerformed

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed
        this.setVisible(false);
        new cadastroUsuarioVIEW(this).setVisible(true);
    }//GEN-LAST:event_btnCadastrarActionPerformed

    public void exibirNovamente() {
        txtLogin.setText("Nome ou E-mail:");
        UIStyles.aplicarCorPlaceholder(txtLogin, true);
        txtSenha.setEchoChar((char) 0);
        txtSenha.setText("Senha");
        UIStyles.aplicarCorPlaceholder(txtSenha, true);
        setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnEntrar;
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTextField txtLogin;
    private javax.swing.JPasswordField txtSenha;
    // End of variables declaration//GEN-END:variables
}
