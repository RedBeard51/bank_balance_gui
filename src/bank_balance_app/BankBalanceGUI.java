package bank_balance_app;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class BankBalanceGUI {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new BankBalanceGUI());
		JFrame frame = new JFrame("Bank Balance & Options");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);

		// Shared background color for all three rows
		Color steelAzure = new Color(9, 77, 146);
		Color mintLeaf = new Color(104, 182, 132);
		Color coffeeBean = new Color(28, 16, 24);
		
		JPanel panel = new JPanel();
		panel.setBackground(steelAzure);
		
		JLabel label = new JLabel("Enter your bank account balance.");
		label.setFont(new Font("Serif", Font.BOLD, 18));
		label.setForeground(mintLeaf);
	}

}
