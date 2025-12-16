/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package br.edu.ifpr.bsi.prog3.view;

import br.edu.ifpr.bsi.prog3.controller.LivroController;
import br.edu.ifpr.bsi.prog3.model.Livro;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author anton
 */
public final class TelaPrincipal extends javax.swing.JFrame {

    private final LivroController livroController;
    private LivroTableModel tableModel;

    public TelaPrincipal() {
        initComponents();
        livroController = new LivroController();
        carregarTabelaLivros();
    }

    public void carregarTabelaLivros() {
        try {
            List<Livro> listaLivros = livroController.buscarTodos();
            tableModel = new LivroTableModel(listaLivros);
            // Nome da sua JTable: Ex: jTableLivros
            jTableLivros.setModel(tableModel);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar livros: " + ex.getMessage(), "Erro de BD", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ... Aqui virão os ActionListeners dos botões Cadastrar, Editar, Excluir, etc.
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableLivros = new javax.swing.JTable();
        CadastrarJB = new javax.swing.JButton();
        ExcluirJB_TelaPrincipal = new javax.swing.JButton();
        EditarJB = new javax.swing.JButton();
        EmpDevJB_TelaPrincipal = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTableLivros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTableLivros);

        CadastrarJB.setText("Cadastrar");
        CadastrarJB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CadastrarJBActionPerformed(evt);
            }
        });

        ExcluirJB_TelaPrincipal.setText("Excluir");
        ExcluirJB_TelaPrincipal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExcluirJB_TelaPrincipalActionPerformed(evt);
            }
        });

        EditarJB.setText("Editar");
        EditarJB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EditarJBActionPerformed(evt);
            }
        });

        EmpDevJB_TelaPrincipal.setText("Empretimo/Devolver");
        EmpDevJB_TelaPrincipal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EmpDevJB_TelaPrincipalActionPerformed(evt);
            }
        });

        jLabel1.setText("Gerenciamento de Livros");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 716, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(CadastrarJB, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(EditarJB, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(ExcluirJB_TelaPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(EmpDevJB_TelaPrincipal)))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(28, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addGap(31, 31, 31)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 301, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CadastrarJB, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ExcluirJB_TelaPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EditarJB, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EmpDevJB_TelaPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 770, 450));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CadastrarJBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CadastrarJBActionPerformed
        TelaCadastroLivro tela = new TelaCadastroLivro(this);
        tela.setLocationRelativeTo(null);
        tela.setVisible(true);
    }//GEN-LAST:event_CadastrarJBActionPerformed

    private void ExcluirJB_TelaPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExcluirJB_TelaPrincipalActionPerformed
        // 1. Verificar se alguma linha está selecionada
        int linhaSelecionada = jTableLivros.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um livro na tabela para excluir.",
                    "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. Obter o objeto Livro da linha selecionada usando o TableModel
        // NOTA: Certifique-se que você tem o método getLivro(linha) no seu LivroTableModel!
        Livro livroParaExcluir = tableModel.getLivro(linhaSelecionada);

        // 3. Solicitar Confirmação
        int confirmacao = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir o livro: " + livroParaExcluir.getTitulo() + "?\nEsta ação é irreversível.",
                "Confirmar Exclusão", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                // 4. Chamar o Controller para executar o DELETE no banco de dados
                livroController.excluir(livroParaExcluir.getId());

                JOptionPane.showMessageDialog(this, "Livro excluído com sucesso!",
                        "Sucesso", JOptionPane.INFORMATION_MESSAGE);

                // 5. Recarregar a JTable para refletir a exclusão
                carregarTabelaLivros();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir livro: " + e.getMessage(),
                        "Erro de BD", JOptionPane.ERROR_MESSAGE);
            }
        }

    }//GEN-LAST:event_ExcluirJB_TelaPrincipalActionPerformed

    private void EditarJBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EditarJBActionPerformed
        int linhaSelecionada = jTableLivros.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um livro para editar.", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Lógica para EDIÇÃO (UPDATE)
        try {
            // 1. Obter o objeto Livro da linha selecionada
            Livro livroSelecionado = tableModel.getLivro(linhaSelecionada);

            // 2. Abrir a TelaCadastroLivro, passando o livro para edição
            // NOTA: A TelaCadastroLivro precisa ser criada como JDialog com este construtor!
            TelaCadastroLivro tela = new TelaCadastroLivro(this, livroSelecionado);
            tela.setLocationRelativeTo(null);
            tela.setVisible(true);

            // O carregamento da tabela será feito dentro da TelaCadastroLivro após o SAVE.
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao preparar edição: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_EditarJBActionPerformed

    private void EmpDevJB_TelaPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EmpDevJB_TelaPrincipalActionPerformed
        int linhaSelecionada = jTableLivros.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um livro para alterar o status.",
                    "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Livro livro = tableModel.getLivro(linhaSelecionada);

        // Monta a mensagem para o usuário
        String acao = livro.isDisponivel() ? "EMPRESTAR" : "DEVOLVER";
        String statusAtual = livro.isDisponivel() ? "Disponível (Sim)" : "Emprestado (Não)";

        int confirmacao = JOptionPane.showConfirmDialog(this,
                "Confirma a ação de " + acao + " o livro '" + livro.getTitulo() + "'?\n"
                + "Status Atual: " + statusAtual,
                "Alterar Disponibilidade", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                // Chama o Controller para alternar o status no banco de dados
                livroController.alternarDisponibilidade(livro);

                JOptionPane.showMessageDialog(this, "Status alterado para: " + (livro.isDisponivel() ? "DISPONÍVEL" : "EMPRESTADO"),
                        "Sucesso", JOptionPane.INFORMATION_MESSAGE);

                // Recarrega a JTable
                carregarTabelaLivros();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro ao alterar o status: " + e.getMessage(),
                        "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }

    }//GEN-LAST:event_EmpDevJB_TelaPrincipalActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CadastrarJB;
    private javax.swing.JButton EditarJB;
    private javax.swing.JButton EmpDevJB_TelaPrincipal;
    private javax.swing.JButton ExcluirJB_TelaPrincipal;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableLivros;
    // End of variables declaration//GEN-END:variables
}
