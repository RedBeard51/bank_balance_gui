package bank_balance_app;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class BankBalanceGUI {

	/** Fields */
	private final JFrame frame;
	private final JLabel promptLabel;
	private final JTextField amountField;
	private final JLabel statusLabel;
	private BankAccount account;

	/** Constants */
	private static final Color STEEL_AZURE = new Color(9, 77, 146);
	private static final Color MINT_LEAF = new Color(104, 182, 132);
	private static final Color COFFEE_BEAN = new Color(28, 16, 24);
	private static final NumberFormat CURRENCY = NumberFormat.getCurrencyInstance(Locale.US);

	private enum ButtonStyle {
		PRIMARY(STEEL_AZURE, Color.WHITE), SECONDARY(MINT_LEAF, COFFEE_BEAN);

		final Color background;
		final Color foreground;

		ButtonStyle(Color background, Color foreground) {
			this.background = background;
			this.foreground = foreground;
		}
	}

	public BankBalanceGUI() {
		frame = new JFrame("Bank Balance & Options");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);

		JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
		panel.setBackground(COFFEE_BEAN);
		panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		promptLabel = new JLabel("Enter your bank account balance.");
		promptLabel.setFont(new Font("Serif", Font.BOLD, 18));
		promptLabel.setForeground(MINT_LEAF);
		panel.add(promptLabel);

		amountField = new JTextField(15);
		amountField.setFont(new Font("Serif", Font.BOLD, 18));
		panel.add(amountField);

		JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 0));
		buttonPanel.setBackground(COFFEE_BEAN);
		buttonPanel.add(makeButton("Save Balance", ButtonStyle.PRIMARY, e -> saveBalance()));
		buttonPanel.add(makeButton("Deposit", ButtonStyle.PRIMARY, e -> deposit()));
		buttonPanel.add(makeButton("Withdraw", ButtonStyle.PRIMARY, e -> withdraw()));
		buttonPanel.add(makeButton("Balance", ButtonStyle.SECONDARY, e -> showBalance()));
		buttonPanel.add(buttonPanel);

		statusLabel = new JLabel("No balance saved yet.");
		statusLabel.setFont(new Font("Arial", font.BOLD, 14));
		statusLabel.setForeground(Color.WHITE);
		panel.add(statusLabel);
		
		frame.add(panel);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}

	private void saveBalance() {
		BigDecimal amount = readAmount();
		if (amount == null) {
			return;
		}
		try {
			account = new BankAccount(amount);
		} catch (IllegalArgumentException ex) {
			showError(ex.getMessage());
			return;
		}

	}

	private void showBalance() {

	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new BankBalanceGUI());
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
