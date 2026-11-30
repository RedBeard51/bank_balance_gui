package bank_balance_app;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class BankBalanceGUI {

	private static final Color STEEL_AZURE = new Color(9, 77, 146);
	private static final Color MINT_LEAF = new Color(104, 182, 132);
	private static final Color COFFEE_BEAN = new Color(28, 16, 24);

	private enum ButtonStyle {
		PRIMARY(STEEL_AZURE, Color.WHITE), SECONDARY(MINT_LEAF, COFFEE_BEAN);

		final Color background;
		final Color foreground;

		ButtonStyle(Color background, Color foreground) {
			this.background = background;
			this.foreground = foreground;
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new BankBalanceGUI());
		JFrame frame = new JFrame("Bank Balance & Options");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);

		JPanel panel = new JPanel();
		panel.setBackground(COFFEE_BEAN);

		JLabel label = new JLabel("Enter your bank account balance.");
		label.setFont(new Font("Serif", Font.BOLD, 18));
		label.setForeground(MINT_LEAF);

		panel.add(makeButton("Save Balance", ButtonStyle.PRIMARY, e -> saveBalance()));
		panel.add(makeButton("Deposit", ButtonStyle.PRIMARY, e -> deposit()));
		panel.add(makeButton("Withdraw", ButtonStyle.PRIMARY, e -> withdraw()));
		panel.add(makeButton("Balance", ButtonStyle.SECONDARY, e -> showBalance()));

		frame.add(panel);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}

	private static JButton makeButton(String text, ButtonStyle style, ActionListener action) {
		JButton button = new JButton(text);
		button.setBackground(style.background);
		button.setForeground(style.foreground);
		button.setFont(new Font("Arial", Font.BOLD, 14));
		button.setFocusPainted(false);
		button.setOpaque(true);
		button.setBorderPainted(false);
		button.addActionListener(action);
		return button;
	}
}
