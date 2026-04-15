package Aula05;

import java.awt.Color;
import java.awt.Dimension;

public class Cadastro extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(Cadastro.class.getName());

    public Cadastro() {
        initComponents();
        aplicarTema();

        setLocationRelativeTo(null); // centraliza
        setSize(new Dimension(550, 400)); // 🔥 tela maior
    }

    // =========================
    // TEMA VISUAL
    // =========================
    private void aplicarTema() {

        getContentPane().setBackground(new Color(30, 30, 30));

        jLabel1.setForeground(Color.WHITE);
        jLabel2.setForeground(Color.WHITE);
        jLabel3.setForeground(Color.WHITE);

        txtNome.setBackground(new Color(50, 50, 50));
        txtNome.setForeground(Color.WHITE);

        txtIdade.setBackground(new Color(50, 50, 50));
        txtIdade.setForeground(Color.WHITE);

        chkPromo.setBackground(new Color(30, 30, 30));
        chkPromo.setForeground(Color.WHITE);

        btnCadastrar.setBackground(new Color(0, 120, 215));
        btnCadastrar.setForeground(Color.WHITE);
        btnCadastrar.setFocusPainted(false);

        // 🔥 LABEL RESULTADO MAIOR
        lblResultado.setForeground(Color.LIGHT_GRAY);
        lblResultado.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        lblResultado.setPreferredSize(new Dimension(450, 80));
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        txtIdade = new javax.swing.JTextField();
        chkPromo = new javax.swing.JCheckBox();
        btnCadastrar = new javax.swing.JButton();

        // 🔥 RESULTADO MAIOR
        lblResultado = new javax.swing.JLabel();
        lblResultado.setFont(new java.awt.Font("Segoe UI", 1, 16));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 28));
        jLabel1.setText("Cadastro Promocional");

        jLabel2.setText("Nome:");
        jLabel3.setText("Idade:");

        chkPromo.setText("Desejo receber mensagens promocionais");

        btnCadastrar.setText("Cadastrar-se");
        btnCadastrar.addActionListener(this::btnCadastrarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(40, 40, 40)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1)

                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel2)
                            .addGap(10)
                            .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))

                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel3)
                            .addGap(10)
                            .addComponent(txtIdade, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))

                        .addComponent(chkPromo)
                        .addComponent(btnCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)

                        // 🔥 RESULTADO MAIOR NA LARGURA
                        .addComponent(lblResultado, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE)
                    )
                    .addContainerGap(40, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(20)
                .addComponent(jLabel1)
                .addGap(20)

                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))

                .addGap(15)

                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtIdade, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))

                .addGap(20)
                .addComponent(chkPromo)
                .addGap(20)
                .addComponent(btnCadastrar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25)

                // 🔥 RESULTADO MAIS ALTO
                .addComponent(lblResultado, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)

                .addGap(20)
        );

        pack();
    }

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {

        String nome = txtNome.getText().trim();
        String idade = txtIdade.getText().trim();

        if (nome.isEmpty() || idade.isEmpty()) {
            lblResultado.setText("Preencha todos os campos.");
            lblResultado.setForeground(Color.RED);
        } else {

            String promoStatus = chkPromo.isSelected()
                    ? "Ativadas"
                    : "Desativadas";

            lblResultado.setText(
                    "Cadastro realizado: " + nome +
                    " | Idade: " + idade
            );

            lblResultado.setForeground(new Color(0, 200, 120));
        }
    }

    public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info :
                    javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new Cadastro().setVisible(true));
    }

    // Variables
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JCheckBox chkPromo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel lblResultado;
    private javax.swing.JTextField txtIdade;
    private javax.swing.JTextField txtNome;
}