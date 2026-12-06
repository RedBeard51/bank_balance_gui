package bank_balance_app;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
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
import javax.swing.UIManager;

/** Window for viewing a bank account balance and making deposits and withdrawals. */
public class BankBalanceGUI {

	private final JFrame frame;
	private final JLabel promptLabel;
	private final JTextField amountField;
	private final JLabel statusLabel;
	private final BankAccount account;

	private static final Color COBALT_BLUE = new Color(30, 105, 190);
	private static final Color MINT_LEAF = new Color(104, 182, 132);
	private static final Color COFFEE_BEAN = new Color(28, 16, 24);
	private static final NumberFormat CURRENCY = NumberFormat.getCurrencyInstance(Locale.US);

	private enum ButtonStyle {
		PRIMARY(COBALT_BLUE, Color.WHITE), SECONDARY(MINT_LEAF, COFFEE_BEAN);

		final Color background;
		final Color foreground;

		ButtonStyle(Color background, Color foreground) {
			this.background = background;
			this.foreground = foreground;
		}
	}

	/** Builds and shows the window for the given account. */
	public BankBalanceGUI(BankAccount account) {
		this.account = account;
		frame = new JFrame("Bank Balance & Options");
		frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				JOptionPane.showMessageDialog(frame, "Your remaining balance is " + CURRENCY.format(account.getBalance()) + ".", "Goodbye", JOptionPane.INFORMATION_MESSAGE);
				frame.dispose();
			}
		});

		JPanel panel = new JPanel(new GridBagLayout());
		panel.setBackground(COFFEE_BEAN);
		panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		GridBagConstraints c = new GridBagConstraints();
		c.gridx = 0;
		c.fill = GridBagConstraints.HORIZONTAL;
		c.weightx = 1.0;
		c.insets = new Insets(5, 0, 5, 0);

		promptLabel = new JLabel("Enter an amount to deposit or withdraw.");
		promptLabel.setFont(new Font("Serif", Font.BOLD, 18));
		promptLabel.setForeground(MINT_LEAF);
		c.gridy = 0;
		panel.add(promptLabel, c);

		amountField = new JTextField(15);
		amountField.setFont(new Font("Serif", Font.BOLD, 18));
		c.gridy = 1;
		panel.add(amountField, c);

		JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 0));
		buttonPanel.setBackground(COFFEE_BEAN);
		buttonPanel.add(makeButton("Deposit", ButtonStyle.PRIMARY, e -> deposit()));
		buttonPanel.add(makeButton("Withdraw", ButtonStyle.PRIMARY, e -> withdraw()));
		buttonPanel.add(makeButton("Balance", ButtonStyle.SECONDARY, e -> showBalance()));
		c.gridy = 2;
		panel.add(buttonPanel, c);

		statusLabel = new JLabel(statusText("Starting balance saved."));
		statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
		statusLabel.setForeground(Color.WHITE);
		c.gridy = 3;
		// Give the last row the extra height so content stays at the top when the window grows.
		c.weighty = 1.0;
		c.anchor = GridBagConstraints.NORTH;
		panel.add(statusLabel, c);

		frame.add(panel);
		frame.pack();
		frame.setMinimumSize(frame.getSize());
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}

	private BigDecimal readAmount() {
		return parseAmount(amountField.getText());
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			applyDialogTheme();
			BankAccount account = askStartingBalance();
			if (account != null) {
				new BankBalanceGUI(account);
			}
		});
	}

	/**
	 * Sets UIManager defaults so every JOptionPane matches the main window's colors.
	 * Must run before the first dialog is shown.
	 */
	private static void applyDialogTheme() {
		UIManager.put("OptionPane.background", COFFEE_BEAN);
		UIManager.put("Panel.background", COFFEE_BEAN);
		UIManager.put("OptionPane.messageForeground", MINT_LEAF);
		UIManager.put("OptionPane.messageFont", new Font("Serif", Font.BOLD, 16));
		UIManager.put("Button.background", COBALT_BLUE);
		UIManager.put("Button.foreground", Color.WHITE);
		UIManager.put("Button.font", new Font("Arial", Font.BOLD, 14));
		UIManager.put("Button.border", BorderFactory.createEmptyBorder(6, 16, 6, 16));
		UIManager.put("Button.focus", COBALT_BLUE);
		UIManager.put("TextField.font", new Font("Serif", Font.BOLD, 16));
	}

	/** Prompts until the user enters a valid starting balance. Returns null if the user cancels. */
	private static BankAccount askStartingBalance() {
		while (true) {
			String input = JOptionPane.showInputDialog(null, "Enter your starting bank account balance: ", "Bank Balance", JOptionPane.QUESTION_MESSAGE);
			if (input == null) {
				return null;
			}
			try {
				return new BankAccount(parseAmount(input));
			} catch (IllegalArgumentException ex) {
				JOptionPane.showMessageDialog(null, ex.getMessage(), "Invalid Amount", JOptionPane.ERROR_MESSAGE);
			}
		}
	}

	/** Accepts an optional dollar sign and commas, such as $1,250.00. */
	private static BigDecimal parseAmount(String text) {
		String cleanedAmount = text.trim().replace("$", "").replace(",", "");
		try {
			return new BigDecimal(cleanedAmount);
		} catch (NumberFormatException ex) {
			throw new IllegalArgumentException("Enter a valid dollar amount.");
		}
	}

	private void deposit() {
		try {
			BigDecimal amount = readAmount();
			account.deposit(amount);
			statusLabel.setText(statusText("Deposited " + CURRENCY.format(amount) + "."));
		} catch (IllegalArgumentException ex) {
			showError(ex.getMessage());
		}
	}

	private void withdraw() {
		try {
			BigDecimal amount = readAmount();
			account.withdraw(amount);
			statusLabel.setText(statusText("Withdrew " + CURRENCY.format(amount) + "."));
		} catch (IllegalArgumentException ex) {
			showError(ex.getMessage());
		}
	}

	private void showError(String message) {
		JOptionPane.showMessageDialog(frame, message, "Invalid Amount", JOptionPane.ERROR_MESSAGE);
	}

	private void showBalance() {
		statusLabel.setText(balanceText());
	}

	/** JLabel ignores \n, so HTML is used to put the balance on its own line. */
	private String statusText(String message) {
		return "<html>" + message + "<br>" + balanceText() + "</html>";
	}

	private String balanceText() {
		return "Current Balance: " + CURRENCY.format(account.getBalance());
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