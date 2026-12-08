/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import UTS.Dashboard;

/**
 *
 * @author aan
 */
public class MainGUI {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Menggunakan tampilan Java default.");
        }
        SwingUtilities.invokeLater(() -> new Dashboard().setVisible(true));
    }
}