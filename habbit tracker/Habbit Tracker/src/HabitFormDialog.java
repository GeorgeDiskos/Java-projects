import javax.swing.*;
import java.awt.*;

public class HabitFormDialog extends JDialog {
    private Habit result;
    private final JTextField titleField = new JTextField(20);
    private final JTextField dayField = new JTextField(20);
    private final JTextField timeField = new JTextField(20);
    private final JTextArea notesArea = new JTextArea(5, 20);

    public HabitFormDialog(Window owner, Habit existing) {
        super(owner, existing == null ? "Νέα συνήθεια" : "Επεξεργασία συνήθειας", ModalityType.APPLICATION_MODAL);
        setMinimumSize(new Dimension(400, 350));
        setLocationRelativeTo(owner);

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 8, 6, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0; c.weightx = 0;

        // Title
        c.gridy = 0;
        panel.add(new JLabel("Τίτλος"), c);
        c.gridx = 1; c.weightx = 1;
        panel.add(titleField, c);
        c.gridx = 0; c.weightx = 0;

        // Time
        c.gridy = 1; c.gridx = 0;
        panel.add(new JLabel("Ώρα"), c);
        c.gridx = 1; c.weightx = 1;
        panel.add(timeField, c);
        c.gridx = 0; c.weightx = 0;

        // Day
        c.gridy = 2; c.gridx = 0;
        panel.add(new JLabel("Μέρα"), c);
        c.gridx = 1; c.weightx = 1;
        panel.add(dayField, c);

        // Notes
        c.gridy = 3; c.gridx = 0; c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel("Σημειώσεις"), c);
        c.gridx = 1; c.fill = GridBagConstraints.BOTH; c.weightx = 1; c.weighty = 1;
        JScrollPane notesScroll = new JScrollPane(notesArea);
        panel.add(notesScroll, c);

        // Buttons
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancel = new JButton("Ακύρωση");
        JButton save = new JButton("Αποθήκευση");
        buttons.add(cancel);
        buttons.add(save);

        cancel.addActionListener(e -> { result = null; dispose(); });
        save.addActionListener(e -> onSave(existing));

        if (existing != null) {
            titleField.setText(existing.getTitle());
            timeField.setText(existing.getTimeText());
            dayField.setText(existing.getDayText());
            notesArea.setText(existing.getNotes());
        }

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(panel, BorderLayout.CENTER);
        getContentPane().add(buttons, BorderLayout.SOUTH);
        pack();
    }

    private void onSave(Habit existing) {
        try {
            String title = titleField.getText();
            String time = timeField.getText();
            String day = dayField.getText();
            String notes = notesArea.getText();
            Habit h = new Habit(title, day, time, notes);
            result = h;
            dispose();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Σφάλμα", JOptionPane.ERROR_MESSAGE);
        }
    }

    public Habit showDialog() {
        setVisible(true);
        return result;
    }
}

