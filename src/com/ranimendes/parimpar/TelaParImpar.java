/** Programa para verificar se um número é par ou ímpar utilizando Java Swing.
 *
 */

package com.ranimendes.parimpar;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaParImpar {
    private JButton btnVerificar;
    private JTextField txtValor;
    private JPanel painelMenu;
    private JLabel lblResultado;

    public TelaParImpar() {
        // Adiciona um ActionListener ao botão btnVerificar para verificar se o número digitado é par ou ímpar quando o botão for clicado
        btnVerificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int valor = Integer.parseInt(txtValor.getText());
                if(valor % 2 == 0){
                    lblResultado.setText("O número " + valor + " é Par.");
                }else{
                    lblResultado.setText("O número " + valor + " é Ímpar.");
                }
            }
        });
    }

    public static void main(String[] args) {
        // Cria uma nova thread para a interface gráfica do usuário (GUI) utilizando SwingUtilities.invokeLater, garantindo que a GUI seja criada e atualizada de forma segura na thread de eventos do Swing
        SwingUtilities.invokeLater(new Runnable() {;
            @Override
            public void run() {
                JFrame frame = new JFrame("TelaParImpar");
                frame.setContentPane(new TelaParImpar().painelMenu);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            }
        });
    }
}
