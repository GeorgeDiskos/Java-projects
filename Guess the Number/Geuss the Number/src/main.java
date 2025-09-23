import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import javax.imageio.ImageIO;

public class main {
	public static void main(String[] args) {
		// Nimbus Look & Feel για πιο μοντέρνα εμφάνιση
		try {
			for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
				if ("Nimbus".equals(info.getName())) {
					UIManager.setLookAndFeel(info.getClassName());
					break;
				}
			}
		} catch (Exception ignore) {}
		SwingUtilities.invokeLater(() -> createAndShowUI());
	}

	private static void createAndShowUI() {
		// Κατάσταση παιχνιδιού (μυστικός αριθμός + σκορ)
		final GameState gameState = new GameState();

		JFrame frame = new JFrame("Παιχνίδι Μαντεψιάς - 2 Παίκτες");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(760, 420);
		frame.setLocationRelativeTo(null);
		frame.setLayout(new BorderLayout(8, 8));
		frame.getContentPane().setBackground(Theme.BG);
		// Εικονίδιο παραθύρου (πάνω αριστερά) με fallback αν δεν υπάρχει logo.png
		frame.setIconImages(loadAppIcons());

		JLabel title = new JLabel("Μάντεψε τον αριθμό 1 έως 100", SwingConstants.CENTER);
		title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
		title.setOpaque(true);
		title.setBackground(Theme.HEADER_BG);
		title.setForeground(Theme.HEADER_FG);
		title.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

		// Header panel με logo αριστερά και τίτλο στο κέντρο
		JPanel headerPanel = new JPanel(new BorderLayout());
		headerPanel.setBackground(Theme.HEADER_BG);
		headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
		JLabel logoLabel = new JLabel(new ImageIcon(loadHeaderIconImage(24)));
		logoLabel.setBorder(BorderFactory.createEmptyBorder(8, 4, 8, 8));
		headerPanel.add(logoLabel, BorderLayout.WEST);
		headerPanel.add(title, BorderLayout.CENTER);
		frame.add(headerPanel, BorderLayout.NORTH);

		// Δημιουργία των δύο πάνελ (αριστερά/δεξιά)
		JPanel leftPanel = buildPlayerPanel("Παίκτης 1");
		JPanel rightPanel = buildPlayerPanel("Παίκτης 2");

		// Χρησιμοποιούμε JSplitPane για να χωρίσουμε στη μέση
		JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
		splitPane.setResizeWeight(0.5);
		splitPane.setDividerLocation(0.5);
		splitPane.setContinuousLayout(true);
		splitPane.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
		splitPane.setBackground(Theme.BG);
		splitPane.setOpaque(true);
		frame.add(splitPane, BorderLayout.CENTER);

		// Πάρτε τα στοιχεία από κάθε panel
		JTextField leftInput = (JTextField) leftPanel.getClientProperty("input");
		JLabel leftResult = (JLabel) leftPanel.getClientProperty("result");
		JButton leftCheck = (JButton) leftPanel.getClientProperty("button");

		JTextField rightInput = (JTextField) rightPanel.getClientProperty("input");
		JLabel rightResult = (JLabel) rightPanel.getClientProperty("result");
		JButton rightCheck = (JButton) rightPanel.getClientProperty("button");

		JLabel leftScoreLabel = (JLabel) leftPanel.getClientProperty("scoreLabel");
		JLabel rightScoreLabel = (JLabel) rightPanel.getClientProperty("scoreLabel");

		// Δέσιμο UI με την κατάσταση
		gameState.bindUI(leftInput, rightInput, leftResult, rightResult, leftCheck, rightCheck, leftScoreLabel, rightScoreLabel, title, leftPanel, rightPanel);
		// Εφαρμογή αρχικής σειράς (Παίκτης 1 ξεκινά)
		gameState.applyTurnUI();

		ActionListener checkHandler = e -> {
			Object src = e.getSource();
		if (src == leftCheck) {
			if (!gameState.isLeftTurn) return; // όχι σειρά του
			evaluateGuess(leftInput, leftResult, leftCheck, gameState, true);
		} else if (src == rightCheck) {
			if (!gameState.isRightTurn()) return; // όχι σειρά του
			evaluateGuess(rightInput, rightResult, rightCheck, gameState, false);
		}
		};

		leftCheck.addActionListener(checkHandler);
		rightCheck.addActionListener(checkHandler);

		// Enter στο πεδίο να λειτουργεί σαν πάτημα του κουμπιού
	leftInput.addActionListener(e -> { if (gameState.isLeftTurn) leftCheck.doClick(); });
	rightInput.addActionListener(e -> { if (gameState.isRightTurn()) rightCheck.doClick(); });

		frame.setVisible(true);
	}

	// Φόρτωση εικονιδίων παραθύρου από logo.png (αν υπάρχει) αλλιώς fallback
	private static java.util.List<Image> loadAppIcons() {
		try {
			java.net.URL url = main.class.getResource("/logo.png");
			if (url != null) {
				Image img = ImageIO.read(url);
				java.util.List<Image> icons = new java.util.ArrayList<>();
				int[] sizes = {16, 24, 32, 48, 64, 128, 256};
				for (int s : sizes) {
					icons.add(img.getScaledInstance(s, s, Image.SCALE_SMOOTH));
				}
				return icons;
			}
		} catch (IOException ignore) {}
		return IconsHelper.buildFallbackIconSet();
	}

	// Φόρτωση εικόνας για το header (logo) με δεδομένο μέγεθος ή fallback
	private static Image loadHeaderIconImage(int size) {
		try {
			java.net.URL url = main.class.getResource("/logo.png");
			if (url != null) {
				Image img = ImageIO.read(url);
				return img.getScaledInstance(size, size, Image.SCALE_SMOOTH);
			}
		} catch (IOException ignore) {}
		return IconsHelper.drawCircleIcon(size, size);
	}

	private static JPanel buildPlayerPanel(String playerTitle) {
		JPanel panel = new JPanel(new GridBagLayout());
		panel.setBorder(BorderFactory.createCompoundBorder(
				new javax.swing.border.LineBorder(Theme.CARD_BORDER, 1, true),
				BorderFactory.createEmptyBorder(16, 16, 16, 16)));
		panel.setBackground(Theme.CARD_BG);
		GridBagConstraints c = new GridBagConstraints();
		c.gridx = 0;
		c.gridy = 0;
		c.insets = new Insets(6, 6, 6, 6);
		c.fill = GridBagConstraints.HORIZONTAL;
		c.weightx = 1.0;

		JLabel header = new JLabel(playerTitle, SwingConstants.CENTER);
		header.setFont(header.getFont().deriveFont(Font.BOLD, 18f));
		header.setForeground(Theme.TEXT_PRIMARY);
		c.gridwidth = 2;
		panel.add(header, c);

		c.gridy++;
		c.gridwidth = 1;
		JLabel prompt = new JLabel("Δώσε μαντεψιά:");
		prompt.setForeground(Theme.TEXT_SECONDARY);
		panel.add(prompt, c);

		c.gridx = 1;
		JTextField input = new JTextField();
		input.setFont(input.getFont().deriveFont(Font.PLAIN, 16f));
		input.setBackground(Theme.INPUT_BG);
		input.setForeground(Theme.TEXT_PRIMARY);
		input.setCaretColor(Theme.ACCENT);
		panel.add(input, c);

		c.gridx = 0;
		c.gridy++;
		JButton check = new JButton("Έλεγχος");
		check.setBackground(Theme.ACCENT);
		check.setForeground(Color.WHITE);
		check.setFocusPainted(false);
		check.setFont(check.getFont().deriveFont(Font.BOLD, 14f));
		panel.add(check, c);

		c.gridx = 1;
		JLabel result = new JLabel(" ");
		result.setForeground(Theme.INFO);
		result.setFont(result.getFont().deriveFont(Font.BOLD, 14f));
		panel.add(result, c);

		c.gridx = 0;
		c.gridy++;
		c.gridwidth = 2;
		JLabel scoreLabel = new JLabel("Σκορ: 0", SwingConstants.CENTER);
		scoreLabel.setForeground(Theme.TEXT_PRIMARY);
		scoreLabel.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));
		panel.add(scoreLabel, c);

		// Αποθήκευση αναφορών στο panel
		panel.putClientProperty("input", input);
		panel.putClientProperty("result", result);
		panel.putClientProperty("button", check);
		panel.putClientProperty("scoreLabel", scoreLabel);

		return panel;
	}

private static void evaluateGuess(JTextField inputField, JLabel resultLabel, JButton checkButton, GameState gameState, boolean isLeftPlayer) {
		String text = inputField.getText().trim();
		if (gameState.roundOver) return; // ο γύρος έχει τελειώσει, αγνόησε
		int guess;
		try {
			guess = Integer.parseInt(text);
		} catch (NumberFormatException ex) {
			resultLabel.setForeground(Theme.WARNING);
			resultLabel.setText("Παρακαλώ δώσε έγκυρο ακέραιο");
			return;
		}

		if (guess < 1 || guess > 100) {
			resultLabel.setForeground(Theme.WARNING);
			resultLabel.setText("Εκτός ορίων (1-100)");
			return;
		}

	if (guess == gameState.secretNumber) {
			gameState.roundOver = true;
			resultLabel.setForeground(Theme.SUCCESS);
			resultLabel.setText("Σωστό! +1 πόντος");
			// Κλείδωμα και των δύο πάνελ μέχρι τον νέο γύρο
			gameState.leftCheck.setEnabled(false);
			gameState.rightCheck.setEnabled(false);
			gameState.leftInput.setEditable(false);
			gameState.rightInput.setEditable(false);
		if (isLeftPlayer) {
			gameState.leftScore++;
				gameState.leftScoreLabel.setText("Σκορ: " + gameState.leftScore);
				gameState.nextStarterIsLeft = true;
		} else {
			gameState.rightScore++;
				gameState.rightScoreLabel.setText("Σκορ: " + gameState.rightScore);
				gameState.nextStarterIsLeft = false;
		}
		new Timer(800, new ActionListener() {
			@Override public void actionPerformed(ActionEvent e) {
				((Timer) e.getSource()).stop();
				gameState.resetRound();
			}
		}).start();
		} else if (guess < gameState.secretNumber) {
			resultLabel.setForeground(Theme.INFO);
			resultLabel.setText("Μεγαλύτερο");
			gameState.switchTurn();
		} else {
			resultLabel.setForeground(Theme.INFO);
			resultLabel.setText("Μικρότερο");
			gameState.switchTurn();
		}
	}
 
	// Κατάσταση παιχνιδιού: μυστικός αριθμός και σκορ + δεσίματα UI
	private static class GameState {
		int secretNumber = ThreadLocalRandom.current().nextInt(1, 101);
		int leftScore = 0;
		int rightScore = 0;
		boolean isLeftTurn = true; // ο Παίκτης 1 ξεκινά
		boolean roundOver = false;
		boolean nextStarterIsLeft = true; // ο νικητής θα ξεκινά στον επόμενο γύρο

		JTextField leftInput;
		JTextField rightInput;
		JLabel leftResult;
		JLabel rightResult;
		JButton leftCheck;
		JButton rightCheck;
		JLabel leftScoreLabel;
		JLabel rightScoreLabel;
		JLabel titleLabel;
		JPanel leftPanel;
		JPanel rightPanel;

		void bindUI(JTextField leftInput, JTextField rightInput,
				JLabel leftResult, JLabel rightResult,
				JButton leftCheck, JButton rightCheck,
				JLabel leftScoreLabel, JLabel rightScoreLabel,
				JLabel titleLabel,
				JPanel leftPanel, JPanel rightPanel) {
			this.leftInput = leftInput;
			this.rightInput = rightInput;
			this.leftResult = leftResult;
			this.rightResult = rightResult;
			this.leftCheck = leftCheck;
			this.rightCheck = rightCheck;
			this.leftScoreLabel = leftScoreLabel;
			this.rightScoreLabel = rightScoreLabel;
			this.titleLabel = titleLabel;
			this.leftPanel = leftPanel;
			this.rightPanel = rightPanel;
		}

		void resetRound() {
			this.secretNumber = ThreadLocalRandom.current().nextInt(1, 101);
			this.leftInput.setText("");
			this.rightInput.setText("");
			this.leftResult.setText(" ");
			this.rightResult.setText(" ");
			this.leftResult.setForeground(Theme.INFO);
			this.rightResult.setForeground(Theme.INFO);
			this.leftInput.setEnabled(true);
			this.rightInput.setEnabled(true);
			this.leftCheck.setEnabled(true);
			this.rightCheck.setEnabled(true);
			// ξεκινά ο νικητής του προηγούμενου γύρου
			this.isLeftTurn = this.nextStarterIsLeft;
			this.roundOver = false;
			applyTurnUI();
		}

		boolean isRightTurn() { return !isLeftTurn; }

		void applyTurnUI() {
			this.leftInput.setEditable(isLeftTurn);
			this.rightInput.setEditable(!isLeftTurn);
			this.leftCheck.setEnabled(isLeftTurn);
			this.rightCheck.setEnabled(!isLeftTurn);
			this.titleLabel.setText((isLeftTurn ? "Σειρά: Παίκτης 1" : "Σειρά: Παίκτης 2") + " — Μάντεψε 1 έως 100");
			this.leftPanel.setBorder(BorderFactory.createCompoundBorder(
				new javax.swing.border.LineBorder(isLeftTurn ? Theme.ACCENT : Theme.CARD_BORDER, 2, true),
				BorderFactory.createEmptyBorder(16, 16, 16, 16)));
			this.rightPanel.setBorder(BorderFactory.createCompoundBorder(
				new javax.swing.border.LineBorder(!isLeftTurn ? Theme.ACCENT : Theme.CARD_BORDER, 2, true),
				BorderFactory.createEmptyBorder(16, 16, 16, 16)));
			if (isLeftTurn) {
				this.leftInput.requestFocusInWindow();
			} else {
				this.rightInput.requestFocusInWindow();
			}
		}

		void switchTurn() {
			this.isLeftTurn = !this.isLeftTurn;
			applyTurnUI();
		}
	}
}

// Θέμα/χρώματα εφαρμογής
class Theme {
	static final Color BG = new Color(245, 247, 250);
	static final Color HEADER_BG = new Color(30, 41, 59);
	static final Color HEADER_FG = new Color(236, 239, 244);
	static final Color CARD_BG = new Color(255, 255, 255);
	static final Color CARD_BORDER = new Color(221, 225, 230);
	static final Color TEXT_PRIMARY = new Color(30, 41, 59);
	static final Color TEXT_SECONDARY = new Color(100, 116, 139);
	static final Color INPUT_BG = new Color(250, 250, 250);
	static final Color ACCENT = new Color(76, 110, 245);
	static final Color SUCCESS = new Color(16, 185, 129);
	static final Color INFO = new Color(59, 130, 246);
	static final Color WARNING = new Color(234, 179, 8);
}

// Βοηθητικά για εικονίδια εφαρμογής
class IconsHelper {
	static List<Image> buildFallbackIconSet() {
		List<Image> icons = new ArrayList<>();
		int[] sizes = {16, 24, 32, 48, 64, 128, 256};
		for (int s : sizes) {
			icons.add(drawCircleIcon(s, s));
		}
		return icons;
	}

	static Image drawCircleIcon(int w, int h) {
		BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = img.createGraphics();
		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g.setColor(Theme.ACCENT);
		g.fillOval(0, 0, w - 1, h - 1);
		g.setColor(Color.WHITE);
		int pad = Math.max(2, w / 6);
		g.fillOval(pad, pad, w - 1 - 2 * pad, h - 1 - 2 * pad);
		g.dispose();
		return img;
	}
}

