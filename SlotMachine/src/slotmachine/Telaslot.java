/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package slotmachine;

import javax.swing.JLabel;
import java.awt.Color;
import java.awt.event.ActionEvent;

/**
 *
 * @author Proprietario
 */
public class Telaslot extends javax.swing.JFrame {

    private final Jogador jogador = new Jogador("Jogador", 50);
    private final MaquinaSlot maquina = new MaquinaSlot(jogador);
    private final JLabel[][] celulas;
    private final PainelLinhasPremio camadaLinhas = new PainelLinhasPremio();

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Telaslot.class.getName());

    /**
     * Creates new form Telaslot
     */
    public Telaslot() {
        initComponents();
        this.setTitle("Slot Mobile");
        this.setResizable(false);

        // Paleta de cores inspirada na imagem
        Color bgPrincipal = new Color(16, 17, 26);       // Fundo azul-escuro profundo
        Color bgCard = new Color(28, 30, 44);            // Fundo dos cards e pílulas
        Color bgBotaoSec = new Color(42, 45, 64);        // Botões 1/2, 2x, Max
        Color verdeSpin = new Color(76, 187, 102);       // Verde vibrante do Spin e '+'
        Color roxoDestaque = new Color(116, 114, 245);   // Roxo/lilás dos símbolos
        Color textoBranco = new Color(242, 244, 250);
        Color textoCinza = new Color(150, 155, 175);

        celulas = new JLabel[][]{
            {lbl00, lbl01, lbl02},
            {lbl10, lbl11, lbl12},
            {lbl20, lbl21, lbl22}
        };
        camadaLinhas.setCelulas(celulas);

        // --- 1. TOPO: Pílula de Saldo + Botão '+' verde ---
        javax.swing.JPanel painelTopo = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 16, 16));
        painelTopo.setBackground(bgPrincipal);

        PainelArredondado pilulaSaldo = new PainelArredondado(20, bgCard);
        pilulaSaldo.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 6));

        lblSaldo.setForeground(textoBranco);
        lblSaldo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
        lblSaldo.setIcon(criarIconeMoeda());
        lblSaldo.setIconTextGap(8); // Espaço entre a moeda e o "R$"
        lblSaldo.setText(String.format("R$ %.2f", jogador.getSaldo()));

        BotaoArredondado btnMais = new BotaoArredondado("+", 14, verdeSpin, Color.WHITE);
        btnMais.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        btnMais.setPreferredSize(new java.awt.Dimension(34, 30));
        btnMais.addActionListener(e -> {
            jogador.creditar(50.0);
            lblSaldo.setText(String.format("◉  R$ %.2f", jogador.getSaldo()));
            lblMensagem.setText("Recarga de R$ 50,00 adicionada!");
        });

        pilulaSaldo.add(lblSaldo);
        pilulaSaldo.add(btnMais);
        painelTopo.add(pilulaSaldo);

        // --- 2. CENTRO: Grade 3x3 limpa com símbolos em destaque ---
        javax.swing.JPanel painelGrade = new javax.swing.JPanel(new java.awt.GridLayout(3, 3, 14, 14));
        painelGrade.setBackground(bgPrincipal);
        painelGrade.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 28, 15, 28));

        for (int i = 0; i < 3; i++) {
            for (int n = 0; n < 3; n++) {
                celulas[i][n].setOpaque(false);
                celulas[i][n].setForeground(roxoDestaque);
                celulas[i][n].setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
                celulas[i][n].setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                celulas[i][n].setBorder(null);
                painelGrade.add(celulas[i][n]);
            }
        }

        // --- 3. BASE: Balão de Mensagem + Painel de Controles Arredondado ---
        javax.swing.JPanel containerInferior = new javax.swing.JPanel();
        containerInferior.setLayout(new javax.swing.BoxLayout(containerInferior, javax.swing.BoxLayout.Y_AXIS));
        containerInferior.setBackground(bgPrincipal);
        containerInferior.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 16, 18, 16));

        PainelArredondado balaoMsg = new PainelArredondado(16, bgCard);
        balaoMsg.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 16, 8));
        balaoMsg.setMaximumSize(new java.awt.Dimension(290, 38));
        lblMensagem.setForeground(textoCinza);
        lblMensagem.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        lblMensagem.setText("Toque em \"Spin\" para iniciar");
        balaoMsg.add(lblMensagem);

        PainelArredondado cardControles = new PainelArredondado(28, bgCard);
        cardControles.setLayout(new java.awt.GridLayout(2, 1, 10, 12));
        cardControles.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));

        btnGirar.setText("Spin");
        btnGirar.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        btnGirar.setForeground(Color.WHITE);
        btnGirar.setBackground(verdeSpin);
        btnGirar.setContentAreaFilled(false);
        btnGirar.setOpaque(false);
        btnGirar.setFocusPainted(false);
        btnGirar.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 0, 12, 0));
        btnGirar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGirar.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(java.awt.Graphics g, javax.swing.JComponent c) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(c.getBackground());
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 22, 22);
                g2.dispose();
                super.paint(g, c);
            }
        });

        PainelArredondado barraAposta = new PainelArredondado(18, new Color(20, 22, 33));
        barraAposta.setLayout(new java.awt.BorderLayout(8, 0));
        barraAposta.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 12, 6, 8));

        txtAposta.setBackground(new Color(20, 22, 33));
        txtAposta.setForeground(textoBranco);
        txtAposta.setCaretColor(verdeSpin);
        txtAposta.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
        txtAposta.setBorder(null);
        txtAposta.setText("10");

        javax.swing.JPanel grupoMultiplicadores = new javax.swing.JPanel(new java.awt.GridLayout(1, 3, 6, 0));
        grupoMultiplicadores.setOpaque(false);

        BotaoArredondado btnMeio = new BotaoArredondado("1/2", 12, bgBotaoSec, textoBranco);
        BotaoArredondado btnDobro = new BotaoArredondado("2x", 12, bgBotaoSec, textoBranco);
        BotaoArredondado btnMax = new BotaoArredondado("Max", 12, bgBotaoSec, textoBranco);

        btnMeio.addActionListener(e -> ajustarAposta(0.5));
        btnDobro.addActionListener(e -> ajustarAposta(2.0));
        btnMax.addActionListener(e -> txtAposta.setText(String.format("%.2f", jogador.getSaldo()).replace(",", ".")));

        grupoMultiplicadores.add(btnMeio);
        grupoMultiplicadores.add(btnDobro);
        grupoMultiplicadores.add(btnMax);

        barraAposta.add(txtAposta, java.awt.BorderLayout.CENTER);
        barraAposta.add(grupoMultiplicadores, java.awt.BorderLayout.EAST);

        cardControles.add(btnGirar);
        cardControles.add(barraAposta);

        containerInferior.add(balaoMsg);
        containerInferior.add(javax.swing.Box.createVerticalStrut(10));
        containerInferior.add(cardControles);

        // --- 4. Monta a janela final ---
        javax.swing.JPanel containerGrade = new javax.swing.JPanel();
        containerGrade.setLayout(new javax.swing.OverlayLayout(containerGrade));
        containerGrade.setBackground(bgPrincipal);

        painelGrade.setAlignmentX(0.5f);
        painelGrade.setAlignmentY(0.5f);
        camadaLinhas.setAlignmentX(0.5f);
        camadaLinhas.setAlignmentY(0.5f);

        containerGrade.add(camadaLinhas); // Camada transparente na frente
        containerGrade.add(painelGrade);  // Grade com os ícones atrás

        this.getContentPane().removeAll();
        this.getContentPane().setLayout(new java.awt.BorderLayout());
        this.getContentPane().setBackground(bgPrincipal);
        this.getContentPane().add(painelTopo, java.awt.BorderLayout.NORTH);
        this.getContentPane().add(containerGrade, java.awt.BorderLayout.CENTER); // <-- Aqui entra containerGrade
        this.getContentPane().add(containerInferior, java.awt.BorderLayout.SOUTH);

        this.setSize(375, 650);
        this.setLocationRelativeTo(null);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbl00 = new javax.swing.JLabel();
        lbl11 = new javax.swing.JLabel();
        lbl01 = new javax.swing.JLabel();
        lbl02 = new javax.swing.JLabel();
        lbl10 = new javax.swing.JLabel();
        lbl12 = new javax.swing.JLabel();
        lbl21 = new javax.swing.JLabel();
        lbl20 = new javax.swing.JLabel();
        lbl22 = new javax.swing.JLabel();
        lblSaldo = new javax.swing.JLabel();
        txtAposta = new javax.swing.JTextField();
        btnGirar = new javax.swing.JButton();
        lblMensagem = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lbl00.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl00.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl00.setText("----");
        lbl00.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lbl00.setMaximumSize(new java.awt.Dimension(100, 40));
        lbl00.setMinimumSize(new java.awt.Dimension(100, 40));
        lbl00.setPreferredSize(new java.awt.Dimension(60, 40));

        lbl11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl11.setText("----");
        lbl11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lbl11.setMaximumSize(new java.awt.Dimension(100, 40));
        lbl11.setMinimumSize(new java.awt.Dimension(100, 40));
        lbl11.setPreferredSize(new java.awt.Dimension(60, 40));

        lbl01.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl01.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl01.setText("----");
        lbl01.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lbl01.setMaximumSize(new java.awt.Dimension(100, 40));
        lbl01.setMinimumSize(new java.awt.Dimension(100, 40));
        lbl01.setPreferredSize(new java.awt.Dimension(60, 40));

        lbl02.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl02.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl02.setText("----");
        lbl02.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lbl02.setMaximumSize(new java.awt.Dimension(100, 40));
        lbl02.setMinimumSize(new java.awt.Dimension(100, 40));
        lbl02.setPreferredSize(new java.awt.Dimension(60, 40));

        lbl10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl10.setText("----");
        lbl10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lbl10.setMaximumSize(new java.awt.Dimension(100, 40));
        lbl10.setMinimumSize(new java.awt.Dimension(100, 40));
        lbl10.setPreferredSize(new java.awt.Dimension(60, 40));

        lbl12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl12.setText("----");
        lbl12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lbl12.setMaximumSize(new java.awt.Dimension(100, 40));
        lbl12.setMinimumSize(new java.awt.Dimension(100, 40));
        lbl12.setPreferredSize(new java.awt.Dimension(60, 40));

        lbl21.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl21.setText("----");
        lbl21.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lbl21.setMaximumSize(new java.awt.Dimension(100, 40));
        lbl21.setMinimumSize(new java.awt.Dimension(100, 40));
        lbl21.setPreferredSize(new java.awt.Dimension(60, 40));

        lbl20.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl20.setText("----");
        lbl20.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lbl20.setMaximumSize(new java.awt.Dimension(100, 40));
        lbl20.setMinimumSize(new java.awt.Dimension(100, 40));
        lbl20.setPreferredSize(new java.awt.Dimension(60, 40));

        lbl22.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl22.setText("----");
        lbl22.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lbl22.setMaximumSize(new java.awt.Dimension(100, 40));
        lbl22.setMinimumSize(new java.awt.Dimension(100, 40));
        lbl22.setPreferredSize(new java.awt.Dimension(60, 40));

        lblSaldo.setText(" Saldo R$ 100,00");

        btnGirar.setText("Girar");
        btnGirar.addActionListener(this::btnGirarActionPerformed);

        lblMensagem.setText("Faça sua Aposta");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(167, 167, 167)
                        .addComponent(lblSaldo))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(220, 220, 220)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lbl20, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(lbl21, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(lbl22, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lbl00, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(lbl01, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(lbl02, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lbl10, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(lbl11, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(lbl12, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(154, 154, 154)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMensagem)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnGirar)
                                .addGap(32, 32, 32)
                                .addComponent(txtAposta, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(169, Short.MAX_VALUE))
        );

        layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {lbl00, lbl01, lbl02, lbl10, lbl11, lbl12, lbl20, lbl21, lbl22});

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(lblSaldo)
                .addGap(91, 91, 91)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl00, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl01, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl02, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGirar)
                    .addComponent(txtAposta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblMensagem)
                .addContainerGap(34, Short.MAX_VALUE))
        );

        layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {lbl00, lbl01, lbl02, lbl10, lbl11, lbl12, lbl20, lbl21, lbl22});

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGirarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGirarActionPerformed
        try {
            double aposta = Double.parseDouble(txtAposta.getText().replace(",", "."));

            if (!jogador.debitar(aposta)) {
                lblMensagem.setText("Saldo insuficiente ou valor inválido!");
                return;
            }

            // 1. Prepara o início do giro e já realiza o sorteio oficial (guardado para revelar por coluna)
            limparCoresGrade();
            lblSaldo.setText(String.format("◉  R$ %.2f", jogador.getSaldo()));
            lblMensagem.setText("Girando...");
            btnGirar.setEnabled(false);

            maquina.sortearGrade();
            // Faz uma cópia segura da matriz oficial antes de embaralhar a tela
            String[][] resultadoFinal = new String[3][3];
            for (int i = 0; i < 3; i++) {
                System.arraycopy(maquina.getGrade()[i], 0, resultadoFinal[i], 0, 3);
            }

            // 2. Timer rodando a cada 60ms (22 passos no total)
            javax.swing.Timer timerGiro = new javax.swing.Timer(60, null);
            final int[] passos = {0};

            timerGiro.addActionListener((ActionEvent e) -> {
                passos[0]++;

                // Vai aumentando o intervalo (freando o giro) conforme chega perto do fim
                if (passos[0] == 10) {
                    timerGiro.setDelay(85);
                }
                if (passos[0] == 16) {
                    timerGiro.setDelay(120);
                }

                // Sorteia símbolos temporários apenas para o efeito visual das colunas que ainda giram
                maquina.sortearGrade();
                String[][] embaralhado = maquina.getGrade();

                for (int linha = 0; linha < 3; linha++) {
                    for (int col = 0; col < 3; col++) {
                        // Define em qual passo cada coluna trava (Col 0 -> 10, Col 1 -> 16, Col 2 -> 22)
                        boolean colunaParou = (col == 0 && passos[0] >= 10)
                                || (col == 1 && passos[0] >= 16)
                                || (col == 2 && passos[0] >= 22);

                        String simboloExibido = colunaParou ? resultadoFinal[linha][col] : embaralhado[linha][col];
                        celulas[linha][col].setText("");
                        celulas[linha][col].setIcon(criarIcone(simboloExibido));
                    }
                }

                // 3. Quando a última coluna parar (passo 22), restaura a matriz oficial e calcula o prêmio
                if (passos[0] >= 22) {
                    timerGiro.stop();

                    for (int i = 0; i < 3; i++) {
                        System.arraycopy(resultadoFinal[i], 0, maquina.getGrade()[i], 0, 3);
                    }

                    double premio = maquina.calcularPremio(aposta);
                    destacarVitoria(resultadoFinal);

                    if (premio > 0) {
                        jogador.creditar(premio);
                        lblMensagem.setText(String.format("PARABÉNS! Ganhou R$ %.2f!", premio));
                    } else {
                        lblMensagem.setText("Não foi dessa vez!");
                    }

                    lblSaldo.setText(String.format("◉  R$ %.2f", jogador.getSaldo()));
                    btnGirar.setEnabled(true);
                }
            });

            timerGiro.start();

        } catch (NumberFormatException e) {
            lblMensagem.setText("Digite um valor válido na aposta!");
        }

        // TODO add your handling code here:
    }//GEN-LAST:event_btnGirarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Telaslot().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGirar;
    private javax.swing.JLabel lbl00;
    private javax.swing.JLabel lbl01;
    private javax.swing.JLabel lbl02;
    private javax.swing.JLabel lbl10;
    private javax.swing.JLabel lbl11;
    private javax.swing.JLabel lbl12;
    private javax.swing.JLabel lbl20;
    private javax.swing.JLabel lbl21;
    private javax.swing.JLabel lbl22;
    private javax.swing.JLabel lblMensagem;
    private javax.swing.JLabel lblSaldo;
    private javax.swing.JTextField txtAposta;
    // End of variables declaration//GEN-END:variables

    private void ajustarAposta(double fator) {
        try {
            double atual = Double.parseDouble(txtAposta.getText().replace(",", "."));
            double novo = Math.max(1.0, atual * fator);
            txtAposta.setText(String.format("%.2f", novo).replace(",", "."));
        } catch (NumberFormatException ignored) {
            txtAposta.setText("10");
        }
    }

    private void limparCoresGrade() {
        camadaLinhas.limpar();
        for (int i = 0; i < 3; i++) {
            for (int n = 0; n < 3; n++) {
                celulas[i][n].setBorder(null);
            }
        }
        this.repaint();
    }

    private void destacarVitoria(String[][] g) {
        javax.swing.border.Border bordaVitoria = javax.swing.BorderFactory.createLineBorder(new Color(76, 217, 100), 3, true);
        camadaLinhas.limpar();

        // Linhas horizontais (0, 1 e 2)
        for (int i = 0; i < 3; i++) {
            if (g[i][0].equals(g[i][1]) && g[i][1].equals(g[i][2])) {
                celulas[i][0].setBorder(bordaVitoria);
                celulas[i][1].setBorder(bordaVitoria);
                celulas[i][2].setBorder(bordaVitoria);
                camadaLinhas.adicionarRisca(celulas[i][0], celulas[i][2]);
            }
        }
        // Diagonal Principal (\)
        if (g[0][0].equals(g[1][1]) && g[1][1].equals(g[2][2])) {
            celulas[0][0].setBorder(bordaVitoria);
            celulas[1][1].setBorder(bordaVitoria);
            celulas[2][2].setBorder(bordaVitoria);
            camadaLinhas.adicionarRisca(celulas[0][0], celulas[2][2]);
        }
        // Diagonal Secundária (/)
        if (g[0][2].equals(g[1][1]) && g[1][1].equals(g[2][0])) {
            celulas[0][2].setBorder(bordaVitoria);
            celulas[1][1].setBorder(bordaVitoria);
            celulas[2][0].setBorder(bordaVitoria);
            camadaLinhas.adicionarRisca(celulas[0][2], celulas[2][0]);
        }
        // Colunas verticais (0, 1 e 2)
        for (int n = 0; n < 3; n++) {
            if (g[0][n].equals(g[1][n]) && g[1][n].equals(g[2][n])) {
                celulas[0][n].setBorder(bordaVitoria);
                celulas[1][n].setBorder(bordaVitoria);
                celulas[2][n].setBorder(bordaVitoria);
                camadaLinhas.adicionarRisca(celulas[0][n], celulas[2][n]);
            }
        }
        this.repaint();
    }

    private static class PainelArredondado extends javax.swing.JPanel {

        private final int raio;
        private final Color corFundo;

        public PainelArredondado(int raio, Color corFundo) {
            this.raio = raio;
            this.corFundo = corFundo;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(java.awt.Graphics g) {
            java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
            g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(corFundo);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), raio, raio);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static class BotaoArredondado extends javax.swing.JButton {

        private final int raio;
        private final Color corFundo;

        public BotaoArredondado(String texto, int raio, Color corFundo, Color corTexto) {
            super(texto);
            this.raio = raio;
            this.corFundo = corFundo;
            setForeground(corTexto);
            setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 10, 6, 10));
            setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(java.awt.Graphics g) {
            java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
            g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(corFundo);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), raio, raio);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private javax.swing.Icon criarIcone(String simbolo) {
        return new javax.swing.Icon() {
            @Override
            public int getIconWidth() {
                return 68;
            }

            @Override
            public int getIconHeight() {
                return 68;
            }

            @Override
            public void paintIcon(java.awt.Component c, java.awt.Graphics g, int x, int y) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                g2.translate(x, y);

                if (simbolo.equalsIgnoreCase("TIGRE")) {
                    // Medalha Laranja/Dourada com cara de Tigre
                    g2.setColor(new Color(255, 140, 0));
                    g2.fillRoundRect(6, 6, 56, 56, 20, 20);
                    g2.setColor(new Color(255, 215, 0));
                    g2.setStroke(new java.awt.BasicStroke(3));
                    g2.drawRoundRect(6, 6, 56, 56, 20, 20);
                    // Olhos e focinho
                    g2.setColor(new Color(30, 20, 10));
                    g2.fillOval(20, 24, 7, 7);
                    g2.fillOval(41, 24, 7, 7);
                    g2.fillPolygon(new int[]{30, 38, 34}, new int[]{35, 35, 41}, 3);
                    // Listras na testa
                    g2.fillRect(32, 11, 4, 9);
                    g2.fillRect(23, 13, 4, 7);
                    g2.fillRect(41, 13, 4, 7);

                } else if (simbolo.equalsIgnoreCase("OURO")) {
                    // Moeda de Ouro brilhante
                    g2.setColor(new Color(255, 193, 7));
                    g2.fillOval(8, 8, 52, 52);
                    g2.setColor(new Color(255, 240, 130));
                    g2.setStroke(new java.awt.BasicStroke(3));
                    g2.drawOval(13, 13, 42, 42);
                    g2.setColor(new Color(160, 100, 0));
                    g2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
                    g2.drawString("$", 27, 43);

                } else if (simbolo.equalsIgnoreCase("SINO")) {
                    // Sino Dourado com badalo vermelho
                    g2.setColor(new Color(241, 196, 15));
                    g2.fillArc(16, 12, 36, 40, 0, 180);
                    g2.fillRect(16, 30, 36, 16);
                    g2.fillRoundRect(11, 43, 46, 8, 6, 6);
                    g2.setColor(new Color(231, 76, 60));
                    g2.fillOval(29, 49, 10, 10);

                } else {
                    // Carta de Baralho (Vermelha e Branca com Naipe)
                    g2.setColor(new Color(245, 246, 250));
                    g2.fillRoundRect(14, 8, 40, 52, 10, 10);
                    g2.setColor(new Color(231, 76, 60));
                    g2.setStroke(new java.awt.BasicStroke(2));
                    g2.drawRoundRect(14, 8, 40, 52, 10, 10);
                    g2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
                    g2.drawString("♦", 26, 43);
                }

                g2.dispose();
            }
        };
    }      

    private javax.swing.Icon criarIconeMoeda() {
        return new javax.swing.Icon() {
            @Override
            public int getIconWidth() {
                return 20;
            }

            @Override
            public int getIconHeight() {
                return 20;
            }

            @Override
            public void paintIcon(java.awt.Component c, java.awt.Graphics g, int x, int y) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                g2.translate(x, y);

                // Círculo dourado externo
                g2.setColor(new Color(255, 193, 7));
                g2.fillOval(1, 1, 18, 18);

                // Borda interna brilhante
                g2.setColor(new Color(255, 240, 130));
                g2.setStroke(new java.awt.BasicStroke(1.5f));
                g2.drawOval(3, 3, 14, 14);

                // Símbolo '$' centralizado
                g2.setColor(new Color(140, 85, 0));
                g2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
                g2.drawString("$", 7, 14);

                g2.dispose();
            }
        };
    }



private static class PainelLinhasPremio extends javax.swing.JPanel {

    private final java.util.List<JLabel[]> riscasVencedoras = new java.util.ArrayList<>();
    private JLabel[][] celulasRef;

    public PainelLinhasPremio() {
        setOpaque(false);
    }

    public void setCelulas(JLabel[][] celulas) {
        this.celulasRef = celulas;
    }

    public void limpar() {
        riscasVencedoras.clear();
        repaint();
    }

    public void adicionarRisca(JLabel inicio, JLabel fim) {
        riscasVencedoras.add(new JLabel[]{inicio, fim});
        repaint();
    }

    @Override
    protected void paintComponent(java.awt.Graphics g) {
        super.paintComponent(g);
        if (riscasVencedoras.isEmpty()) {
            return;
        }

        java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
        g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

        // Desenha APENAS as linhas vencedoras em verde neon quando ganhar
        for (JLabel[] par : riscasVencedoras) {
            // Aura externa brilhante
            g2.setColor(new Color(76, 217, 100, 95));
            g2.setStroke(new java.awt.BasicStroke(12, java.awt.BasicStroke.CAP_ROUND, java.awt.BasicStroke.JOIN_ROUND));
            desenharLinhaEntre(g2, par[0], par[1]);

            // Traço central vivo
            g2.setColor(new Color(120, 255, 140));
            g2.setStroke(new java.awt.BasicStroke(5, java.awt.BasicStroke.CAP_ROUND, java.awt.BasicStroke.JOIN_ROUND));
            desenharLinhaEntre(g2, par[0], par[1]);
        }

        g2.dispose();
    }

    private void desenharLinhaEntre(java.awt.Graphics2D g2, JLabel inicio, JLabel fim) {
        int x1 = inicio.getX() + inicio.getWidth() / 2;
        int y1 = inicio.getY() + inicio.getHeight() / 2;
        int x2 = fim.getX() + fim.getWidth() / 2;
        int y2 = fim.getY() + fim.getHeight() / 2;
        g2.drawLine(x1, y1, x2, y2);
    }
}

}
