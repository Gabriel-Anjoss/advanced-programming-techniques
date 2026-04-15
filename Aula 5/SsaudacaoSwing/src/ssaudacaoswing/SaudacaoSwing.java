/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ssaudacaoswing;

/**
 *
 * @author FATEC ZONA LESTE
 */
public class SaudacaoSwing {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaSaudacao().setVisible(true);
            }
        });
    }

}
